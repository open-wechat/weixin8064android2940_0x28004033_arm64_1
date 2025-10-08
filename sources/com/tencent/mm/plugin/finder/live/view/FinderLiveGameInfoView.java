package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer;
import kotlin.Metadata;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\b\u0016\u0010\u0017J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0007\u001a\u00020\u0006R$\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e\u00a8\u0006\u0018"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveGameInfoView;", "Lcom/tencent/mm/magicbrush/plugin/scl/view/MagicSclViewContainer;", "Lzd2/v0;", "data", "Loh5/f0;", "setup", "", "getFrameSetName", "Lvb2/e;", "w", "Lvb2/e;", "getSurfaceMgr", "()Lvb2/e;", "setSurfaceMgr", "(Lvb2/e;)V", "surfaceMgr", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveGameInfoView extends MagicSclViewContainer {

    /* renamed from: x, reason: collision with root package name */
    public static long f109550x = System.currentTimeMillis();

    /* renamed from: u, reason: collision with root package name */
    public String f109551u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f109552v;

    /* renamed from: w, reason: collision with root package name and from kotlin metadata */
    public vb2.e surfaceMgr;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveGameInfoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public final void f(String str) {
        pk0.f0 f0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveGameInfoView", "notifyGameData:" + str, null);
        vb2.e eVar = this.surfaceMgr;
        if (eVar == null || (f0Var = eVar.f380834c) == null) {
            return;
        }
        f0Var.a(str, null);
    }

    public final String getFrameSetName() {
        return "portrait_game_outfits";
    }

    public final vb2.e getSurfaceMgr() {
        return this.surfaceMgr;
    }

    @Override // com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveGameInfoView", "onAttachedToWindow", null);
        super.onAttachedToWindow();
    }

    @Override // com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveGameInfoView", "onDetachedFromWindow", null);
        super.onDetachedFromWindow();
        this.f109552v = false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getActionMasked() == 1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1740, 3);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        getMeasuredHeight();
        getMeasuredWidth();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
    }

    public final void setSurfaceMgr(vb2.e eVar) {
        this.surfaceMgr = eVar;
    }

    public final void setup(zd2.v0 data) {
        oh5.f0 f0Var;
        pk0.f0 f0Var2;
        kotlin.jvm.internal.o.g(data, "data");
        if (this.f109552v) {
            return;
        }
        d(getFrameSetName());
        nk0.x xVar = this.frameSet;
        if (xVar != null) {
            xVar.f312503j = false;
            ah0.v.V(new nk0.s(xVar, false));
        }
        vb2.e eVar = this.surfaceMgr;
        if (eVar != null) {
            Context context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            eVar.a(context, data.f444185n, ((zd2.x0) data.business(zd2.x0.class)).f444313m);
        }
        vb2.e eVar2 = this.surfaceMgr;
        if (eVar2 == null || (f0Var2 = eVar2.f380834c) == null) {
            f0Var = null;
        } else {
            a(f0Var2);
            this.f109552v = true;
            f109550x = System.currentTimeMillis();
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.c(23423, "wx9e221f7828fa7482", 1, Long.valueOf(System.currentTimeMillis()), Long.valueOf(f109550x));
            String str = this.f109551u;
            if (str != null) {
                f(str);
            }
            g0Var.y(1740, 1);
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FinderLiveGameInfoView", "root is null", null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveGameInfoView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
    }
}
