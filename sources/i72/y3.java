package i72;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Space;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class y3 extends d72.b implements d72.d, h72.c {

    /* renamed from: m, reason: collision with root package name */
    public FrameLayout f268014m;

    /* renamed from: n, reason: collision with root package name */
    public FrameLayout f268015n;

    /* renamed from: o, reason: collision with root package name */
    public Space f268016o;

    /* renamed from: p, reason: collision with root package name */
    public ViewGroup f268017p;

    /* renamed from: q, reason: collision with root package name */
    public ViewGroup f268018q;

    /* renamed from: r, reason: collision with root package name */
    public int f268019r;

    /* renamed from: s, reason: collision with root package name */
    public int f268020s;

    /* renamed from: t, reason: collision with root package name */
    public l92.b f268021t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f268019r = -1;
        this.f268020s = 1;
    }

    public final void N3() {
        ViewGroup viewGroup = this.f268017p;
        if (viewGroup != null) {
            if (kotlin.jvm.internal.o.b(viewGroup != null ? viewGroup.getParent() : null, this.f268014m)) {
                return;
            }
            ViewGroup viewGroup2 = this.f268017p;
            Object parent = viewGroup2 != null ? viewGroup2.getParent() : null;
            ViewGroup viewGroup3 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup3 != null) {
                viewGroup3.removeView(this.f268017p);
            }
            FrameLayout frameLayout = this.f268014m;
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            FrameLayout frameLayout2 = this.f268014m;
            if (frameLayout2 != null) {
                frameLayout2.addView(this.f268017p);
            }
        }
    }

    @Override // h72.c
    public void O1(l92.b micInfoData) {
        kotlin.jvm.internal.o.g(micInfoData, "micInfoData");
        this.f268021t = micInfoData;
        O3(micInfoData, "onMicInfoChanged");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void O3(l92.b r10, java.lang.String r11) {
        /*
            r9 = this;
            java.util.LinkedHashMap r0 = r10.f296808a
            int r0 = r0.size()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "checkContentModeChange source: "
            r1.<init>(r2)
            r1.append(r11)
            java.lang.String r11 = " micCount: "
            r1.append(r11)
            r1.append(r0)
            java.lang.String r11 = r1.toString()
            java.lang.String r1 = "TopContentLayoutControl"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r11, r2)
            java.lang.Class<zd2.x0> r11 = zd2.x0.class
            androidx.lifecycle.c1 r11 = r9.business(r11)
            zd2.x0 r11 = (zd2.x0) r11
            boolean r11 = r11.S3()
            r1 = 0
            r3 = 1
            int r4 = r10.f296811d
            if (r11 == 0) goto L39
            r9.N3()
            goto La6
        L39:
            if (r0 <= r3) goto La3
            if (r4 != r3) goto L3f
            r11 = r3
            goto L40
        L3f:
            r11 = r1
        L40:
            if (r11 != 0) goto La3
            md2.k4 r11 = md2.k4.f304092a
            boolean r11 = r11.B1()
            if (r11 != 0) goto L69
            qb2.nc r11 = qb2.nc.f334681a
            ei0.v0 r11 = qb2.nc.f334685c
            if (r11 == 0) goto L58
            boolean r11 = r11.V()
            if (r11 != r3) goto L58
            r11 = r3
            goto L59
        L58:
            r11 = r1
        L59:
            if (r11 != 0) goto L69
            java.lang.Class<zd2.v0> r11 = zd2.v0.class
            androidx.lifecycle.c1 r11 = r9.business(r11)
            zd2.v0 r11 = (zd2.v0) r11
            boolean r11 = r11.N4()
            if (r11 == 0) goto La3
        L69:
            android.view.ViewGroup r11 = r9.f268017p
            if (r11 == 0) goto La6
            android.view.ViewParent r11 = r11.getParent()
            android.widget.FrameLayout r0 = r9.f268015n
            boolean r11 = kotlin.jvm.internal.o.b(r11, r0)
            if (r11 != 0) goto La6
            android.view.ViewGroup r11 = r9.f268017p
            if (r11 == 0) goto L82
            android.view.ViewParent r11 = r11.getParent()
            goto L83
        L82:
            r11 = r2
        L83:
            boolean r0 = r11 instanceof android.view.ViewGroup
            if (r0 == 0) goto L8a
            android.view.ViewGroup r11 = (android.view.ViewGroup) r11
            goto L8b
        L8a:
            r11 = r2
        L8b:
            if (r11 == 0) goto L92
            android.view.ViewGroup r0 = r9.f268017p
            r11.removeView(r0)
        L92:
            android.widget.FrameLayout r11 = r9.f268015n
            if (r11 == 0) goto L99
            r11.removeAllViews()
        L99:
            android.widget.FrameLayout r11 = r9.f268015n
            if (r11 == 0) goto La6
            android.view.ViewGroup r0 = r9.f268017p
            r11.addView(r0)
            goto La6
        La3:
            r9.N3()
        La6:
            int r11 = r9.f268019r
            java.util.LinkedHashMap r10 = r10.f296808a
            if (r11 != r4) goto Lb4
            int r11 = r10.size()
            int r0 = r9.f268020s
            if (r11 == r0) goto Lb5
        Lb4:
            r1 = r3
        Lb5:
            r9.f268019r = r4
            int r10 = r10.size()
            r9.f268020s = r10
            kotlinx.coroutines.o0 r10 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r4 = kotlinx.coroutines.internal.b0.f293133a
            r5 = 0
            i72.x3 r6 = new i72.x3
            r6.<init>(r9, r1, r2)
            r7 = 2
            r8 = 0
            r3 = r9
            ld2.u.p(r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i72.y3.O3(l92.b, java.lang.String):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        this.f268021t = null;
        com.tencent.mm.sdk.platformtools.m2.j("TopContentLayoutControl", "onLiveDeactivate", null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f268014m = (FrameLayout) pluginLayout.findViewById(R.id.fnx);
        this.f268015n = (FrameLayout) pluginLayout.findViewById(R.id.jji);
        this.f268016o = (Space) pluginLayout.findViewById(R.id.afi);
        this.f268017p = (ViewGroup) pluginLayout.findViewById(R.id.fnw);
        this.f268018q = (ViewGroup) pluginLayout.findViewById(R.id.c8f);
        l92.b bVar = this.f268021t;
        if (bVar != null) {
            O3(bVar, "onViewMount");
        }
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        this.f268018q = null;
        this.f268017p = null;
        this.f268016o = null;
        this.f268015n = null;
        this.f268014m = null;
    }
}
