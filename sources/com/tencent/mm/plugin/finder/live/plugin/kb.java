package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class kb extends e {

    /* renamed from: s */
    public static final int f107153s = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.bl);

    /* renamed from: t */
    public static final int f107154t = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.df);

    /* renamed from: p */
    public final oh5.g f107155p;

    /* renamed from: q */
    public final oh5.g f107156q;

    /* renamed from: r */
    public Runnable f107157r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f107155p = oh5.h.a(new hb(root));
        this.f107156q = oh5.h.a(new jb(root));
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0204  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean s1(com.tencent.mm.plugin.finder.live.plugin.kb r19, com.tencent.mm.plugin.finder.live.plugin.eb r20, int r21, java.lang.String r22, boolean r23, long r24, android.view.View r26, int r27, java.lang.Object r28) {
        /*
            Method dump skipped, instructions count: 535
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.kb.s1(com.tencent.mm.plugin.finder.live.plugin.kb, com.tencent.mm.plugin.finder.live.plugin.eb, int, java.lang.String, boolean, long, android.view.View, int, java.lang.Object):boolean");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        super.K0(i16);
        StringBuilder sb6 = new StringBuilder("setVisible visible:");
        sb6.append(i16);
        sb6.append(",root.alpha:");
        ViewGroup viewGroup = this.f3734d;
        sb6.append(viewGroup.getAlpha());
        sb6.append(",isShow:");
        sb6.append(viewGroup.isShown());
        sb6.append(",root.parent:");
        sb6.append(viewGroup.getParent());
        sb6.append('!');
        com.tencent.mm.sdk.platformtools.m2.e("FinderLiveBottomTipsLazyPlugin", sb6.toString(), null);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        com.tencent.mm.sdk.platformtools.m2.e("FinderLiveBottomTipsLazyPlugin", "unMount!", null);
        Runnable runnable = this.f107157r;
        ViewGroup viewGroup = this.f3734d;
        viewGroup.removeCallbacks(runnable);
        viewGroup.animate().setListener(new fb(this)).alpha(0.0f).start();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }
}
