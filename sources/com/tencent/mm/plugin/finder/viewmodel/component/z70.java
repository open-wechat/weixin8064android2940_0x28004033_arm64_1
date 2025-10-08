package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class z70 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ boolean f128465d;

    /* renamed from: e */
    public final /* synthetic */ f80 f128466e;

    /* renamed from: f */
    public final /* synthetic */ FrameLayout f128467f;

    /* renamed from: g */
    public final /* synthetic */ w70 f128468g;

    /* renamed from: h */
    public final /* synthetic */ View f128469h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z70(boolean z16, f80 f80Var, FrameLayout frameLayout, w70 w70Var, View view, Continuation continuation) {
        super(2, continuation);
        this.f128465d = z16;
        this.f128466e = f80Var;
        this.f128467f = frameLayout;
        this.f128468g = w70Var;
        this.f128469h = view;
    }

    public static final void a(w70 w70Var, f80 f80Var, FrameLayout frameLayout, View view) {
        Context context;
        if (w70Var != null) {
            BaseFinderFeed baseFinderFeed = w70Var.f128163a;
            String strC3 = f80Var.C3(baseFinderFeed.getItemId());
            if (w70Var.f128164b.compareTo(v70.f128075e) >= 0) {
                fk2.x1.j(fk2.x1.f230685a, view, "listen_page_thumbnail", "view_unexp", true, f80Var.D3(baseFinderFeed), null, 32, null);
            }
            if (baseFinderFeed.getEnhanceFromEventType() == 16 && !w70Var.f128165c && w70Var.f128164b != v70.f128074d && !w70Var.f128166d && (context = view.getContext()) != null) {
                j42.o0.c(context, qq1.c.FinderBreakReminder, "page_out", false, ph5.b1.d(new oh5.l("feed_id", strC3)), 4, null);
            }
            if (w70Var.f128164b != v70.f128076f) {
                f80Var.I3(baseFinderFeed, v70.f128074d);
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTingEntryUIC", "flutterContainerClose, feedId = " + strC3 + '}', null);
        }
        bd0.r1 r1Var = f80Var.f126323g;
        if (r1Var != null) {
            r1Var.a();
        }
        f80Var.f126323g = null;
        f80Var.f126327n = null;
        frameLayout.setVisibility(8);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z70(this.f128465d, this.f128466e, this.f128467f, this.f128468g, this.f128469h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z70 z70Var = (z70) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        z70Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean z16 = this.f128465d;
        View view = this.f128469h;
        w70 w70Var = this.f128468g;
        FrameLayout frameLayout = this.f128467f;
        f80 f80Var = this.f128466e;
        if (z16) {
            float f16 = com.tencent.mm.ui.qg.a(f80Var.getContext()).f196355b;
            bd bdVar = f80Var.f126324h;
            if (bdVar != null) {
                bdVar.a(true);
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate = frameLayout.animate();
            viewPropertyAnimatorAnimate.setUpdateListener(new x70(f80Var));
            viewPropertyAnimatorAnimate.setDuration(300L).translationY(f16).setListener(new y70(f80Var, w70Var, frameLayout, view)).start();
        } else {
            bd bdVar2 = f80Var.f126324h;
            if (bdVar2 != null) {
                bdVar2.a(true);
            }
            bd bdVar3 = f80Var.f126324h;
            if (bdVar3 != null) {
                bdVar3.c(1.0f);
            }
            bd bdVar4 = f80Var.f126324h;
            if (bdVar4 != null) {
                bdVar4.a(false);
            }
            a(w70Var, f80Var, frameLayout, view);
        }
        return oh5.f0.f319900a;
    }
}
