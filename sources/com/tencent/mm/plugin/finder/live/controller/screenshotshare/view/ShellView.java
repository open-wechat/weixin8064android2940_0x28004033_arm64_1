package com.tencent.mm.plugin.finder.live.controller.screenshotshare.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import p72.q;
import p72.s;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00028&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/controller/screenshotshare/view/ShellView;", "Landroid/widget/RelativeLayout;", "", "getViewId", "()I", "viewId", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public abstract class ShellView extends RelativeLayout {

    /* renamed from: i */
    public static final /* synthetic */ int f105746i = 0;

    /* renamed from: d */
    public ScreenShotView f105747d;

    /* renamed from: e */
    public View f105748e;

    /* renamed from: f */
    public View f105749f;

    /* renamed from: g */
    public View f105750g;

    /* renamed from: h */
    public LiveRoomController f105751h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShellView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ShellView r8, kotlin.coroutines.Continuation r9) {
        /*
            r8.getClass()
            boolean r0 = r9 instanceof p72.t
            if (r0 == 0) goto L16
            r0 = r9
            p72.t r0 = (p72.t) r0
            int r1 = r0.f325638i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f325638i = r1
            goto L1b
        L16:
            p72.t r0 = new p72.t
            r0.<init>(r8, r9)
        L1b:
            java.lang.Object r9 = r0.f325636g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f325638i
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4a
            if (r2 == r5) goto L42
            if (r2 != r4) goto L3a
            java.lang.Object r8 = r0.f325635f
            kotlin.jvm.internal.c0 r8 = (kotlin.jvm.internal.c0) r8
            java.lang.Object r1 = r0.f325634e
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.f325633d
            com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ShellView r0 = (com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ShellView) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L8c
        L3a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L42:
            java.lang.Object r8 = r0.f325633d
            com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ShellView r8 = (com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ShellView) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5c
        L4a:
            kotlin.ResultKt.throwOnFailure(r9)
            com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ScreenShotView r9 = r8.f105747d
            if (r9 == 0) goto La9
            r0.f325633d = r8
            r0.f325638i = r5
            java.lang.Object r9 = r9.a(r0)
            if (r9 != r1) goto L5c
            goto La8
        L5c:
            android.graphics.Bitmap r9 = (android.graphics.Bitmap) r9
            if (r9 == 0) goto La6
            java.lang.Class<dz0.pa> r2 = dz0.pa.class
            bv4.m r2 = bv4.n0.c(r2)
            dz0.pa r2 = (dz0.pa) r2
            dz0.d2 r2 = (dz0.d2) r2
            java.lang.String r2 = r2.Ka()
            kotlin.jvm.internal.c0 r5 = new kotlin.jvm.internal.c0
            r5.<init>()
            kotlinx.coroutines.o0 r6 = kotlinx.coroutines.p1.f293216c
            p72.u r7 = new p72.u
            r7.<init>(r5, r9, r2, r3)
            r0.f325633d = r8
            r0.f325634e = r2
            r0.f325635f = r5
            r0.f325638i = r4
            java.lang.Object r9 = kotlinx.coroutines.l.g(r6, r7, r0)
            if (r9 != r1) goto L89
            goto La8
        L89:
            r0 = r8
            r1 = r2
            r8 = r5
        L8c:
            boolean r8 = r8.f292771d
            if (r8 == 0) goto La6
            java.lang.Class<n70.b0> r8 = n70.b0.class
            bv4.m r8 = bv4.n0.c(r8)
            n70.b0 r8 = (n70.b0) r8
            android.content.Context r9 = r0.getContext()
            p72.v r2 = new p72.v
            r2.<init>(r0)
            m70.g r8 = (m70.g) r8
            r8.aa(r9, r1, r2)
        La6:
            oh5.f0 r1 = oh5.f0.f319900a
        La8:
            return r1
        La9:
            java.lang.String r8 = "screenShotView"
            kotlin.jvm.internal.o.o(r8)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ShellView.a(com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ShellView, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ShellView r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ShellView.b(com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ShellView, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void c(LiveRoomController c16, boolean z16) {
        o.g(c16, "c");
        this.f105751h = c16;
        View viewInflate = View.inflate(getContext(), getViewId(), this);
        View viewFindViewById = viewInflate.findViewById(R.id.mbt);
        ScreenShotView screenShotView = (ScreenShotView) viewFindViewById;
        screenShotView.setLandscape(z16);
        screenShotView.setOnClickListener(p72.o.f325626d);
        o.f(viewFindViewById, "also(...)");
        this.f105747d = (ScreenShotView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.mtc);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f105748e = viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.mtd);
        viewFindViewById3.setOnClickListener(new q(this));
        this.f105749f = viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.mte);
        viewFindViewById4.setOnClickListener(new s(this));
        this.f105750g = viewFindViewById4;
    }

    public abstract int getViewId();
}
