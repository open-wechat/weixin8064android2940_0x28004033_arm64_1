package rb2;

import g32.i4;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.a02;
import wq4.al2;
import wq4.kd;
import wq4.ku1;
import wq4.oh5;
import wq4.rq0;
import wq4.sh2;
import wq4.th2;
import wq4.uh2;

/* loaded from: classes3.dex */
public final class j0 extends y {

    /* renamed from: y */
    public static final i0 f343977y = new i0(null);

    /* renamed from: u */
    public final ku1 f343978u;

    /* renamed from: v */
    public final String f343979v;

    /* renamed from: w */
    public final JSONObject f343980w;

    /* renamed from: x */
    public final th2 f343981x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(long j16, byte[] bArr, long j17, String nonceId, String finderUsername, al2 contextObj, ku1 finderLiveMsg, String clientMsgId, String str, a02 a02Var) {
        super(contextObj);
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        kotlin.jvm.internal.o.g(finderLiveMsg, "finderLiveMsg");
        kotlin.jvm.internal.o.g(clientMsgId, "clientMsgId");
        this.f343978u = finderLiveMsg;
        this.f343979v = "Finder.CgiFinderLiveCommentPostNew";
        this.f343980w = new JSONObject();
        th2 th2Var = new th2();
        this.f343981x = th2Var;
        i4 i4Var = i4.f235504a;
        th2Var.set(1, i4Var.b(3896, contextObj));
        th2Var.set(4, Long.valueOf(j16));
        th2Var.set(6, Long.valueOf(j17));
        th2Var.set(5, clientMsgId);
        th2Var.set(2, com.tencent.mm.protobuf.g.b(bArr));
        th2Var.set(3, finderLiveMsg);
        th2Var.set(7, nonceId);
        th2Var.set(8, finderUsername);
        sh2 sh2Var = new sh2();
        sh2Var.set(0, str);
        th2Var.set(9, sh2Var);
        th2Var.set(10, a02Var);
        i4Var.h((rq0) th2Var.getCustom(1), ph5.b0.c(new oh5.l(Integer.valueOf(contextObj.getInteger(7)), Long.valueOf(j17))), null);
        yo3.l.INSTANCE.Zf(540999694, 6);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = th2Var;
        uh2 uh2Var = new uh2();
        uh2Var.set(0, new kd());
        kd kdVar = (kd) uh2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = uh2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderpostlivemsg";
        lVar.f66577d = 3896;
        k(lVar.a());
        StringBuilder sb6 = new StringBuilder("CgiFinderLiveCommentPost init ");
        sb6.append(th2Var.getLong(4));
        sb6.append(",msgId:");
        sb6.append(th2Var.getString(5));
        sb6.append(',');
        ku1 ku1Var = (ku1) th2Var.getCustom(3);
        sb6.append(ku1Var != null ? ku1Var.getString(2) : null);
        sb6.append(",type:");
        ku1 ku1Var2 = (ku1) th2Var.getCustom(3);
        sb6.append(ku1Var2 != null ? Integer.valueOf(ku1Var2.getInteger(3)) : null);
        sb6.append(",float_type:");
        ku1 ku1Var3 = (ku1) th2Var.getCustom(3);
        sb6.append(ku1Var3 != null ? Integer.valueOf(ku1Var3.getInteger(13)) : null);
        sb6.append("(is float:");
        ku1 ku1Var4 = (ku1) th2Var.getCustom(3);
        sb6.append(ku1Var4 != null ? Integer.valueOf(ku1Var4.getInteger(12)) : null);
        sb6.append(')');
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderLiveCommentPostNew", sb6.toString(), null);
    }

    @Override // qp2.j, sp2.j
    public JSONObject C() {
        return this.f343980w;
    }

    @Override // qp2.j
    public List p() {
        ku1 ku1Var = (ku1) this.f343981x.getCustom(3);
        return ph5.b0.c(new oh5.l("type", String.valueOf(ku1Var != null ? ku1Var.getInteger(3) : 0)));
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) throws JSONException {
        uh2 resp = (uh2) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f343979v, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
        if (i17 == -200024) {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        JSONObject jSONObject = this.f343980w;
        jSONObject.put("liveId", this.f343981x.getLong(4));
        jSONObject.put("msg", this.f343978u.getString(2));
    }
}
