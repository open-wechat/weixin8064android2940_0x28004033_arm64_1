package jz3;

import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.storage.mvvm.MvvmStorage;
import wq4.a21;
import wq4.ay1;
import wq4.jp1;
import wq4.r50;
import wq4.s12;

/* loaded from: classes4.dex */
public final class h implements s00.u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s12 f284982a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0 f284983b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ nz3.p f284984c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f284985d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f284986e;

    public h(s12 s12Var, a0 a0Var, nz3.p pVar, long j16, int i16) {
        this.f284982a = s12Var;
        this.f284983b = a0Var;
        this.f284984c = pVar;
        this.f284985d = j16;
        this.f284986e = i16;
    }

    @Override // s00.u0
    public void onLiveStatusCallback(long j16, int i16, Object obj) {
        boolean z16;
        Integer numValueOf;
        androidx.lifecycle.c1 c1VarA;
        SnsMethodCalculate.markStartTimeMs("onLiveStatusCallback", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$checkLiveStatus$2$statusCallBack$1");
        String string = this.f284982a.getString(0);
        if (string == null) {
            string = "0";
        }
        long jU = x8.U(string, 0L);
        if (jU != j16) {
            this.f284983b.x("MicroMsg.Improve.FinderLiveTimelineItem", "#checkLiveStatus.onLiveStatusCallback not match, return");
            SnsMethodCalculate.markEndTimeMs("onLiveStatusCallback", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$checkLiveStatus$2$statusCallBack$1");
            return;
        }
        this.f284982a.set(13, Integer.valueOf(i16));
        s12 s12Var = this.f284982a;
        boolean z17 = obj instanceof a21;
        a21 a21Var = z17 ? (a21) obj : null;
        s12Var.set(24, a21Var != null ? (jp1) a21Var.getCustom(1) : null);
        r50 r50Var = this.f284984c.m1().ContentObj;
        s12 s12Var2 = r50Var != null ? r50Var.f408758s : null;
        if (s12Var2 != null) {
            a21 a21Var2 = z17 ? (a21) obj : null;
            s12Var2.set(24, a21Var2 != null ? (jp1) a21Var2.getCustom(1) : null);
        }
        jp1 jp1Var = (jp1) this.f284982a.getCustom(24);
        ay1 ay1Var = jp1Var != null ? (ay1) jp1Var.getCustom(28) : null;
        a0 a0Var = this.f284983b;
        StringBuilder sb6 = new StringBuilder("checkLiveStatus, thisLiveId:");
        sb6.append(this.f284985d);
        sb6.append(",liveID:");
        sb6.append(j16);
        sb6.append(",desc:");
        sb6.append(this.f284982a.getString(4));
        sb6.append(",share liveStatus:");
        sb6.append(this.f284982a.getInteger(13));
        sb6.append(", callback liveStatus:");
        sb6.append(i16);
        sb6.append(",purchaseInfo:[");
        sb6.append(ay1Var != null ? Boolean.valueOf(ay1Var.getBoolean(1)) : null);
        sb6.append(',');
        if (ay1Var != null) {
            z16 = false;
            numValueOf = Integer.valueOf(ay1Var.getInteger(0));
        } else {
            z16 = false;
            numValueOf = null;
        }
        sb6.append(numValueOf);
        sb6.append(']');
        a0Var.x("MicroMsg.Improve.FinderLiveTimelineItem", sb6.toString());
        String strJc = ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Jc(jU);
        if (strJc.length() > 0) {
            z16 = true;
        }
        if (!z16) {
            strJc = null;
        }
        if (strJc != null) {
            this.f284982a.set(5, strJc);
        }
        if (this.f284986e == 1 && i16 == 2) {
            r50 r50Var2 = this.f284984c.m1().ContentObj;
            s12 s12Var3 = r50Var2 != null ? r50Var2.f408758s : null;
            if (s12Var3 != null) {
                s12Var3.set(13, Integer.valueOf(i16));
            }
            nz3.p pVar = this.f284984c;
            pVar.I0(pVar.m1().toByteArray());
            synchronized (ug0.k.f372755i) {
                rg0.j1.b().c();
                if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                    throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                }
                c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(pz3.g.class);
            }
            int iK3 = MvvmStorage.K3(((pz3.g) c1VarA).C3(pz3.f.class), this.f284984c, false, false, 4, null);
            this.f284983b.x("MicroMsg.Improve.FinderLiveTimelineItem", "checkLiveStatus, update finder live status to end!result:" + iK3);
        }
        ah0.v.V(new g(this.f284983b, this.f284982a, obj, i16));
        a0 a0Var2 = this.f284983b;
        s12 s12Var4 = this.f284982a;
        jp1 jp1Var2 = (jp1) s12Var4.getCustom(24);
        SnsMethodCalculate.markStartTimeMs("access$isLiveReplay", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        boolean zY = a0Var2.Y(s12Var4, jp1Var2);
        SnsMethodCalculate.markEndTimeMs("access$isLiveReplay", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        if (zY) {
            ux1.i iVar = ux1.o.f376758a;
            String liveId = String.valueOf(j16);
            kotlin.jvm.internal.o.g(liveId, "liveId");
            ux1.o.Q.remove(liveId);
        } else {
            fy3.z.m(ux1.o.f376758a.a(String.valueOf(j16)), i16 != 1 ? 2 : 1);
        }
        SnsMethodCalculate.markEndTimeMs("onLiveStatusCallback", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$checkLiveStatus$2$statusCallBack$1");
    }
}
