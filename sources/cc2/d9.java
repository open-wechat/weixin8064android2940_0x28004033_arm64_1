package cc2;

import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes.dex */
public final class d9 implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p8 f22165a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e9 f22166b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MMSwitchBtn f22167c;

    public d9(p8 p8Var, e9 e9Var, MMSwitchBtn mMSwitchBtn) {
        this.f22165a = p8Var;
        this.f22166b = e9Var;
        this.f22167c = mMSwitchBtn;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        p8 p8Var = this.f22165a;
        long j16 = ((zd2.x0) p8Var.c(zd2.x0.class)).f444317q.getLong(0);
        if (z16) {
            com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("FINDER_LIVE_MMKV");
            if (r4VarH != null) {
                r4VarH.putLong("VISITOR_GIFT_EFFECT_OFF_LIVE_ID", 0L);
            }
        } else {
            com.tencent.mm.sdk.platformtools.r4 r4VarH2 = com.tencent.mm.sdk.platformtools.r4.H("FINDER_LIVE_MMKV");
            if (r4VarH2 != null) {
                r4VarH2.putLong("VISITOR_GIFT_EFFECT_OFF_LIVE_ID", j16);
            }
            p8Var.j(aj0.b.R1, null);
        }
        e9.t(p8Var, this.f22167c, z16);
        ((zd2.v0) p8Var.c(zd2.v0.class)).f444170j5 = !z16;
        dc2.e.e(this.f22166b, false, 1, null);
    }
}
