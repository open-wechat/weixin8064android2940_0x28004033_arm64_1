package nq4;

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
import wq4.iu3;
import wq4.ol6;

/* loaded from: classes4.dex */
public final class h implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f313370d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f313371e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f313372f;

    public h(long j16, d dVar, String str) {
        this.f313370d = j16;
        this.f313371e = dVar;
        this.f313372f = str;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, o oVar, n1 n1Var) {
        long j16;
        f0 f0Var;
        f0 f0Var2;
        long jA = kc.a() - this.f313370d;
        Object[] objArr = new Object[5];
        objArr[0] = Integer.valueOf(n1Var.getType());
        objArr[1] = Integer.valueOf(i16);
        objArr[2] = Integer.valueOf(i17);
        boolean z16 = x8.f182599a;
        objArr[3] = str == null ? "" : str;
        objArr[4] = Long.valueOf(jA);
        m2.j("MicroMsg.WxImeHelper", "verifyIdentityToken type:%d errType:%d errCode:%d errMsg:%s, diffTime:%s", objArr);
        HashMap mapH = c1.h(new l("command_time_consume", Long.valueOf(jA)));
        d dVar = this.f313371e;
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
            iu3 iu3Var = fVar instanceof iu3 ? (iu3) fVar : null;
            if (iu3Var != null) {
                d dVar2 = this.f313371e;
                ol6 ol6Var = iu3Var.f401877d;
                f0Var = f0.f319900a;
                if (ol6Var != null) {
                    m2.j("MicroMsg.WxImeHelper", "verifyIdentityToken KeyBoardVerifyWxTokenResponse, err_code:" + ol6Var.f406662d + ", err_msg:" + ol6Var.f406663e + ", ts:" + ol6Var.f406664f + ", expire:" + ol6Var.f406665g, null);
                    r4.H("mmkv_wetype").putString("mmkv_key_verify_token_success_str", this.f313372f);
                    r4.H("mmkv_wetype").putLong("mmkv_key_verify_token_valid_time", kc.b() + (ol6Var.f406665g * 1000));
                    d.b(dVar2, 0L, null, mapH, 2, null);
                    f0Var2 = f0Var;
                } else {
                    f0Var2 = null;
                }
                if (f0Var2 == null) {
                    m2.e("MicroMsg.WxImeHelper", "verifyIdentityToken responseProtoBuf kb_resp null", null);
                    j16 = -1;
                    dVar2.a(-1L, "responseProtoBuf responseProtoBuf kb_resp null", mapH);
                } else {
                    j16 = -1;
                }
            } else {
                j16 = -1;
                f0Var = null;
            }
            if (f0Var == null) {
                m2.e("MicroMsg.WxImeHelper", "verifyIdentityToken responseProtoBuf as KeyBoardVerifyWxTokenResponse null", null);
                dVar.a(j16, "responseProtoBuf as KeyBoardVerifyWxTokenResponse null", mapH);
            }
        } else {
            dVar.a(-1L, "errType:" + i16 + ";errCode:" + i17 + ";errMsg:" + str, mapH);
        }
        return 0;
    }
}
