package df4;

import android.text.TextUtils;
import com.tencent.mm.jni.utils.UtilsJni;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.charset.StandardCharsets;
import wq4.kd;
import wq4.tk6;
import wq4.uk6;

/* loaded from: classes8.dex */
public class c extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f210946d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f210947e = null;

    public c() {
        this.f210946d = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new tk6();
        lVar.f66575b = new uk6();
        lVar.f66577d = 5249;
        lVar.f66576c = "/cgi-bin/micromsg-bin/verifysignaturetest";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f210946d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f210947e = u0Var;
        com.tencent.mm.modelbase.o oVar = this.f210946d;
        tk6 tk6Var = (tk6) oVar.f66620a.f66594a;
        com.tencent.mm.network.j jVar = com.tencent.mm.network.j.f67910e;
        String strC = jVar.c("TestSignData");
        byte[] bytes = strC.getBytes(StandardCharsets.ISO_8859_1);
        if (TextUtils.isEmpty(strC)) {
            m2.e("MMVerifyCgiSignatureTest", "sign failed", null);
            return -1;
        }
        m2.j("MMVerifyCgiSignatureTest", "after sign data length " + strC.length() + " byte length " + bytes.length, null);
        tk6Var.f410832e = new com.tencent.mm.protobuf.g(bytes, 0, bytes.length);
        tk6Var.f410831d = new com.tencent.mm.protobuf.g("TestSignData".getBytes());
        jVar.getClass();
        try {
            UtilsJni.ecdsaVerifyWithOctKey(jVar.f67913c.getBytes(StandardCharsets.ISO_8859_1), "TestSignData".getBytes(StandardCharsets.ISO_8859_1), strC.getBytes(StandardCharsets.ISO_8859_1));
        } catch (Exception e16) {
            m2.e("CgiSignerPublicAndPrivateKey", "verify failed " + e16.getLocalizedMessage(), null);
        }
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5249;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        kd kdVar;
        m2.j("MMVerifyCgiSignatureTest", "receive response " + i17 + " code " + i18 + " message " + str + " code " + v0Var.getRespObj().getRetCode(), null);
        uk6 uk6Var = (uk6) this.f210946d.f66621b.f66604a;
        v0Var.getRespObj().getProfile();
        if (uk6Var == null || (kdVar = uk6Var.BaseResponse) == null) {
            StringBuilder sb6 = new StringBuilder("response or BaseResponse is null ");
            sb6.append(uk6Var == null);
            m2.e("MMVerifyCgiSignatureTest", sb6.toString(), null);
        } else {
            int i19 = kdVar.f403044d;
        }
        this.f210947e.onSceneEnd(i17, i18, str, this);
    }
}
