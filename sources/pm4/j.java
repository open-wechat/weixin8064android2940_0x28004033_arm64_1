package pm4;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import nt0.kc;
import oh5.f0;
import oh5.l;
import ph5.c1;

/* loaded from: classes4.dex */
public final class j implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f328935d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f328936e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f328937f;

    public j(long j16, g gVar, String str) {
        this.f328935d = j16;
        this.f328936e = gVar;
        this.f328937f = str;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, o oVar, n1 n1Var) {
        long j16;
        f0 f0Var;
        f0 f0Var2;
        long jA = kc.a() - this.f328935d;
        Object[] objArr = new Object[5];
        objArr[0] = Integer.valueOf(n1Var.getType());
        objArr[1] = Integer.valueOf(i16);
        objArr[2] = Integer.valueOf(i17);
        boolean z16 = x8.f182599a;
        objArr[3] = str == null ? "" : str;
        objArr[4] = Long.valueOf(jA);
        m2.j("WxImeHelper", "verifyIdentityToken type:%d errType:%d errCode:%d errMsg:%s, diffTime:%s", objArr);
        HashMap mapH = c1.h(new l("command_time_consume", Long.valueOf(jA)));
        g gVar = this.f328936e;
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
            d dVar = fVar instanceof d ? (d) fVar : null;
            if (dVar != null) {
                g gVar2 = this.f328936e;
                f fVar2 = dVar.f328916d;
                f0Var = f0.f319900a;
                if (fVar2 != null) {
                    m2.j("WxImeHelper", "verifyIdentityToken KeyBoardVerifyWxTokenResponse, err_code:" + fVar2.f328920d + ", err_msg:" + fVar2.f328921e + ", ts:" + fVar2.f328922f + ", expire:" + fVar2.f328923g, null);
                    r4.H("mmkv_sns_wetype").putString("mmkv_sns_key_verify_token_success_str", this.f328937f);
                    r4.H("mmkv_sns_wetype").putLong("mmkv_sns_key_verify_token_valid_time", kc.b() + (fVar2.f328923g * 1000));
                    g.b(gVar2, 0L, null, mapH, 2, null);
                    f0Var2 = f0Var;
                } else {
                    f0Var2 = null;
                }
                if (f0Var2 == null) {
                    m2.e("WxImeHelper", "verifyIdentityToken responseProtoBuf kb_resp null", null);
                    j16 = -1;
                    gVar2.a(-1L, "responseProtoBuf responseProtoBuf kb_resp null", mapH);
                } else {
                    j16 = -1;
                }
            } else {
                j16 = -1;
                f0Var = null;
            }
            if (f0Var == null) {
                m2.e("WxImeHelper", "verifyIdentityToken responseProtoBuf as KeyBoardVerifyWxTokenResponse null", null);
                gVar.a(j16, "responseProtoBuf as KeyBoardVerifyWxTokenResponse null", mapH);
            }
        } else {
            gVar.a(-1L, "errType:" + i16 + ";errCode:" + i17 + ";errMsg:" + str, mapH);
        }
        return 0;
    }
}
