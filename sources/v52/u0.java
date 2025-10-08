package v52;

import com.tencent.mm.ui.oj;
import dz0.w6;

@cv4.b
/* loaded from: classes7.dex */
public final class u0 extends bv4.w implements zb5.c0 {

    /* renamed from: e, reason: collision with root package name */
    public boolean f378668e;

    /* renamed from: d, reason: collision with root package name */
    public final String f378667d = "Finder.FinderChatroomLiveFeatureService";

    /* renamed from: f, reason: collision with root package name */
    public final String f378669f = "notifyChatroomWhenStorageReady";

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f378670g = oh5.h.a(t0.f378654d);

    public final dd2.v aa() {
        return (dd2.v) ((oh5.n) this.f378670g).getValue();
    }

    public boolean da() {
        md2.k4 k4Var = md2.k4.f304092a;
        boolean z16 = !md2.k4.f304096e && oj.A();
        String str = this.f378667d;
        com.tencent.mm.sdk.platformtools.m2.j(str, "hideChatroomLive is pad:" + z16, null);
        boolean zXg = ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg();
        boolean z17 = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode() && ((l44.a0) bv4.n0.c(l44.a0.class)).X7() == 2;
        com.tencent.mm.sdk.platformtools.m2.j(str, "[supportChatroomLive] show:" + zXg + " isTeenModeAndNothing:" + z17, null);
        return !(zXg && !z17) || z16;
    }
}
