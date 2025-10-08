package xj2;

import com.tencent.mm.sdk.platformtools.x8;
import wq4.g21;
import wq4.jp1;

/* loaded from: classes3.dex */
public final class a0 implements r62.v {

    /* renamed from: a, reason: collision with root package name */
    public final String f424089a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b0 f424090b;

    public a0(b0 b0Var, tb2.e liveContext) {
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f424090b = b0Var;
        this.f424089a = "ReplayMsgRespLegalInterceptor";
    }

    @Override // r62.v
    public boolean a(r62.c cgiResp) {
        g21 g21Var;
        kotlin.jvm.internal.o.g(cgiResp, "cgiResp");
        int i16 = cgiResp.f342817a;
        int i17 = cgiResp.f342818b;
        r62.b bVar = cgiResp.f342819c;
        jp1 jp1Var = (bVar == null || (g21Var = bVar.f342815a) == null) ? null : (jp1) g21Var.getCustom(3);
        String str = cgiResp.f342820d;
        b0 b0Var = this.f424090b;
        boolean z16 = jp1Var != null && jp1Var.getLong(0) == ((dk2.j) b0Var.f443727d.a(dk2.j.class)).B3();
        String str2 = this.f424089a;
        if (z16 && x8.D0(str, ((zd2.x0) b0Var.f443727d.a(zd2.x0.class)).f444324x)) {
            if (i17 == 0 && i16 == 0) {
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.e(str2, "handleReplayLiveMsgResp errCode:" + i16 + ",errType:" + i17, null);
            return false;
        }
        StringBuilder sb6 = new StringBuilder("handleReplayLiveMsgResp localUniqId:");
        sb6.append(((zd2.x0) b0Var.f443727d.a(zd2.x0.class)).f444324x);
        sb6.append(", respUniqId:");
        sb6.append(str);
        sb6.append(", local liveId:");
        sb6.append(((dk2.j) b0Var.f443727d.a(dk2.j.class)).B3());
        sb6.append(", resp.liveId:");
        sb6.append(jp1Var != null ? Long.valueOf(jp1Var.getLong(0)) : null);
        com.tencent.mm.sdk.platformtools.m2.e(str2, sb6.toString(), null);
        return false;
    }
}
