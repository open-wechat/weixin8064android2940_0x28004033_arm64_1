package cj2;

import ah0.v;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import cj2.d;
import cj2.f;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.LauncherUI;
import dz0.w6;
import j42.w;
import oe2.p4;
import vr.a2;

/* loaded from: classes2.dex */
public final class f {

    /* renamed from: a */
    public static final f f24069a = new f();

    /* renamed from: b */
    public static FinderThumbPlayerProxy f24070b;

    /* renamed from: c */
    public static p4 f24071c;

    /* renamed from: d */
    public static FeedData f24072d;

    /* renamed from: e */
    public static FrameLayout f24073e;

    /* renamed from: f */
    public static androidx.lifecycle.x f24074f;

    public final boolean a(String mediaId) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        p4 p4Var = f24071c;
        return kotlin.jvm.internal.o.b(mediaId, p4Var != null ? p4Var.m() : null);
    }

    public final void b(final AppCompatActivity appCompatActivity) {
        androidx.lifecycle.o lifecycle;
        androidx.lifecycle.x xVar = f24074f;
        if (xVar != null) {
            FrameLayout frameLayout = f24073e;
            Context context = frameLayout != null ? frameLayout.getContext() : null;
            AppCompatActivity appCompatActivity2 = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
            if (appCompatActivity2 != null && (lifecycle = appCompatActivity2.getLifecycle()) != null) {
                lifecycle.c(xVar);
            }
        }
        f24074f = null;
        FrameLayout frameLayout2 = new FrameLayout(appCompatActivity);
        frameLayout2.setAlpha(0.0f);
        f24073e = frameLayout2;
        androidx.lifecycle.x xVar2 = new androidx.lifecycle.x() { // from class: com.tencent.mm.plugin.finder.preload.tabPreload.FinderPlayerPreloadCore$newPlaceHolderView$3
            @l0(m.ON_DESTROY)
            public final void onDestroy() {
                m2.j("FinderPlayerPreloadCore", "onDestroy: placeHolderView=" + f.f24073e, null);
                StringBuilder sb6 = new StringBuilder("clearCache: source=");
                sb6.append("LauncherUIDestroy");
                sb6.append(", cacheMedia=");
                sb6.append(w.g(f.f24072d, 0, 1, null));
                sb6.append('.');
                p4 p4Var = f.f24071c;
                sb6.append(p4Var != null ? p4Var.m() : null);
                m2.j("FinderPlayerPreloadCore", sb6.toString(), null);
                v.V(d.f24045d);
                appCompatActivity.getLifecycle().c(this);
            }
        };
        f24074f = xVar2;
        appCompatActivity.getLifecycle().a(xVar2);
    }

    public final void c(p4 media, FeedData feedData) {
        FinderThumbPlayerProxy finderThumbPlayerProxy;
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(media, "media");
        kotlin.jvm.internal.o.g(feedData, "feedData");
        a20 a20Var = a20.f118939a;
        boolean zK1 = a20Var.k1();
        StringBuilder sb6 = new StringBuilder("preloadThumbPlayer: switchOn=");
        sb6.append(zK1);
        sb6.append(", newMedia=");
        sb6.append(j42.w.g(feedData, 0, 1, null));
        sb6.append('.');
        sb6.append(media.m());
        sb6.append(", oldCacheMedia=");
        sb6.append(j42.w.g(f24072d, 0, 1, null));
        sb6.append('.');
        p4 p4Var = f24071c;
        sb6.append(p4Var != null ? p4Var.m() : null);
        m2.j("FinderPlayerPreloadCore", sb6.toString(), null);
        if (zK1) {
            String mediaId = media.m();
            kotlin.jvm.internal.o.g(mediaId, "mediaId");
            kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
            ((FinderVideoRecycler) d05.u.f207372a.e(w6.class).a(FinderVideoRecycler.class)).B3(new e(c0Var, mediaId));
            if (c0Var.f292771d) {
                StringBuilder sb7 = new StringBuilder("preloadThumbPlayer:return for hasLoadInPool, newMedia=");
                sb7.append(j42.w.g(feedData, 0, 1, null));
                sb7.append('.');
                sb7.append(media.m());
                sb7.append(", oldCacheMedia=");
                sb7.append(j42.w.g(feedData, 0, 1, null));
                sb7.append('.');
                p4 p4Var2 = f24071c;
                sb7.append(p4Var2 != null ? p4Var2.m() : null);
                m2.j("FinderPlayerPreloadCore", sb7.toString(), null);
                return;
            }
            FinderThumbPlayerProxy finderThumbPlayerProxy2 = f24070b;
            if (finderThumbPlayerProxy2 != null) {
                finderThumbPlayerProxy2.stop();
                finderThumbPlayerProxy2.b();
            }
            f24071c = media;
            f24072d = feedData;
            if (((Number) ((o32.g) ((oh5.n) a20.f119082j8).getValue()).p()).intValue() > 0) {
                Context context = a3.f181960a;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                finderThumbPlayerProxy = new xm2.o(context);
            } else {
                Context context2 = a3.f181960a;
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                finderThumbPlayerProxy = new FinderThumbPlayerProxy(context2);
            }
            finderThumbPlayerProxy.setPreloadedView(true);
            feedData.setPositionType(8);
            finderThumbPlayerProxy.setFullScreenEnjoy(true);
            finderThumbPlayerProxy.v(media, false, feedData);
            f fVar = f24069a;
            boolean zL1 = a20Var.l1();
            m2.j("FinderPlayerPreloadCore", "attachSurface: switchOn=" + zL1, null);
            if (zL1) {
                ((ur.u0) ((a2) bv4.n0.c(a2.class))).getClass();
                LauncherUI launcherUI = LauncherUI.getInstance();
                m2.j("FinderPlayerPreloadCore", "attachSurface: LauncherUI=" + launcherUI, null);
                if (launcherUI != null) {
                    FrameLayout frameLayout = f24073e;
                    if (frameLayout != null) {
                        if (kotlin.jvm.internal.o.b(frameLayout.getContext(), launcherUI)) {
                            frameLayout.removeAllViews();
                        } else {
                            ViewParent parent = frameLayout.getParent();
                            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                            if (viewGroup != null) {
                                viewGroup.removeView(frameLayout);
                            }
                            fVar.b(launcherUI);
                        }
                        f0Var = oh5.f0.f319900a;
                    } else {
                        f0Var = null;
                    }
                    if (f0Var == null) {
                        fVar.b(launcherUI);
                    }
                    FrameLayout frameLayout2 = f24073e;
                    if (frameLayout2 != null && frameLayout2.getParent() == null) {
                        View decorView = launcherUI.getWindow().getDecorView();
                        kotlin.jvm.internal.o.e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
                        ((ViewGroup) decorView).addView(f24073e, 1, 1);
                    }
                    FrameLayout frameLayout3 = f24073e;
                    if (frameLayout3 != null) {
                        frameLayout3.addView(finderThumbPlayerProxy);
                    }
                }
            }
            int iIntValue = ((w6) bv4.n0.c(w6.class)).Qd().R * 1000;
            if (iIntValue > 0) {
                m2.j("FinderPlayerPreloadCore", "preloadThumbPlayer " + iIntValue, null);
            } else {
                iIntValue = ((Number) ((o32.g) ((oh5.n) a20.f119183q4).getValue()).p()).intValue();
            }
            m2.j(finderThumbPlayerProxy.getFTPPTag(), "prepareToPlay minBufferDuration:" + iIntValue, null);
            finderThumbPlayerProxy.f122896x1 = iIntValue;
            finderThumbPlayerProxy.D();
            finderThumbPlayerProxy.f122896x1 = 0;
            finderThumbPlayerProxy.setMute(true);
            f24070b = finderThumbPlayerProxy;
        }
    }
}
