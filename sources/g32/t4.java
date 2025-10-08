package g32;

import java.util.LinkedList;
import pp2.ab;
import wq4.al2;
import wq4.av0;
import wq4.cw1;
import wq4.rq0;
import wq4.rv1;
import wq4.zu0;

/* loaded from: classes.dex */
public final class t4 extends qp2.u implements ab {

    /* renamed from: g */
    public final int f235726g;

    /* renamed from: h */
    public final com.tencent.mm.modelbase.o f235727h;

    /* renamed from: i */
    public com.tencent.mm.modelbase.u0 f235728i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(String userName, rv1 noticeInfo, int i16, al2 al2Var, LinkedList linkedList, cw1 cw1Var, String str, Integer num, String str2, long j16, int i17, kotlin.jvm.internal.i iVar) {
        super(al2Var);
        LinkedList linkedList2 = (i17 & 16) != 0 ? null : linkedList;
        cw1 cw1Var2 = (i17 & 32) != 0 ? null : cw1Var;
        String str3 = (i17 & 64) != 0 ? null : str;
        Integer num2 = (i17 & 128) != 0 ? 0 : num;
        String str4 = (i17 & 256) != 0 ? null : str2;
        long j17 = (i17 & 512) != 0 ? 0L : j16;
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(noticeInfo, "noticeInfo");
        this.f235726g = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findercreatelivenotice";
        lVar.f66577d = 6653;
        zu0 zu0Var = new zu0();
        zu0Var.set(2, userName);
        zu0Var.set(3, noticeInfo);
        zu0Var.set(4, Integer.valueOf(i16));
        zu0Var.set(8, str3);
        zu0Var.set(11, str4);
        zu0Var.set(12, Long.valueOf(j17));
        zu0Var.set(9, Integer.valueOf(num2 != null ? num2.intValue() : 0));
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
        zu0Var.set(10, Integer.valueOf(yc2.h0.f433913i.f433948e0.f433984d));
        if (linkedList2 != null) {
            zu0Var.set(6, linkedList2);
        }
        if (cw1Var2 != null) {
            zu0Var.set(7, cw1Var2);
        }
        zu0Var.set(1, i4.f235504a.b(6653, al2Var));
        rq0 rq0Var = (rq0) zu0Var.getCustom(1);
        if (rq0Var != null) {
            rq0Var.set(1, Integer.valueOf(al2Var != null ? al2Var.getInteger(7) : 0));
        }
        av0 av0Var = new av0();
        lVar.f66574a = zu0Var;
        lVar.f66575b = av0Var;
        this.f235727h = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneCreateLiveNotice", "NetSceneCreateLiveNotice init: userName=" + userName + ", startTime=" + noticeInfo.getInteger(0) + " ,opType=" + i16 + ", notice_starttime_type=" + noticeInfo.getInteger(20) + ", sourceScene=" + zu0Var.getInteger(10), null);
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneCreateLiveNotice", "onCgiEnd: errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        com.tencent.mm.modelbase.u0 u0Var = this.f235728i;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235728i = u0Var;
        com.tencent.mm.modelbase.o oVar = this.f235727h;
        if (oVar != null) {
            return dispatch(sVar, oVar, this);
        }
        kotlin.jvm.internal.o.o("rr");
        throw null;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6653;
    }
}
