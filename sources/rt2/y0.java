package rt2;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.s2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes10.dex */
public final class y0 extends c {

    /* renamed from: f, reason: collision with root package name */
    public final String f349544f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f349545g;

    /* renamed from: h, reason: collision with root package name */
    public final List f349546h;

    /* renamed from: i, reason: collision with root package name */
    public int f349547i;

    /* renamed from: m, reason: collision with root package name */
    public int f349548m;

    /* renamed from: n, reason: collision with root package name */
    public int f349549n;

    /* renamed from: o, reason: collision with root package name */
    public final long f349550o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f349544f = "MicroMsg.AlbumWindowUIC";
        this.f349545g = oh5.h.a(new w0(this));
        this.f349546h = new ArrayList();
        this.f349548m = 1;
        this.f349549n = 1;
        this.f349550o = 300L;
    }

    @Override // rt2.c
    public void K3(s2 oldMode, s2 newMode) {
        MMActivity mMActivity;
        kotlin.jvm.internal.o.g(oldMode, "oldMode");
        kotlin.jvm.internal.o.g(newMode, "newMode");
        if (oldMode != newMode) {
            m2.j(this.f349544f, "updateStatusBarAndNavigationBar: toType:" + newMode, null);
            AppCompatActivity activity = getActivity();
            MMActivity mMActivity2 = activity instanceof MMActivity ? (MMActivity) activity : null;
            if (mMActivity2 != null) {
                int iOrdinal = newMode.ordinal();
                long j16 = this.f349550o;
                if (iOrdinal == 0) {
                    if (!mMActivity2.getIntent().getBooleanExtra("is_from_emoji_ALBUM", false)) {
                        AppCompatActivity activity2 = getActivity();
                        mMActivity = activity2 instanceof MMActivity ? (MMActivity) activity2 : null;
                        if (mMActivity != null) {
                            mMActivity.fullScreenNoTitleBar(false, j16);
                        }
                    }
                    L3(true);
                    p55.j bounceView = mMActivity2.getBounceView();
                    if (bounceView != null) {
                        ViewGroup.LayoutParams layoutParams = bounceView.getView().getLayoutParams();
                        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                        layoutParams2.bottomMargin = this.f349547i;
                        bounceView.getView().setLayoutParams(layoutParams2);
                        return;
                    }
                    return;
                }
                if (iOrdinal != 1) {
                    return;
                }
                AppCompatActivity activity3 = getActivity();
                mMActivity = activity3 instanceof MMActivity ? (MMActivity) activity3 : null;
                if (mMActivity != null) {
                    mMActivity.fullScreenNoTitleBar(true, j16);
                }
                L3(false);
                p55.j bounceView2 = mMActivity2.getBounceView();
                if (bounceView2 != null) {
                    ViewGroup.LayoutParams layoutParams3 = bounceView2.getView().getLayoutParams();
                    kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
                    this.f349547i = layoutParams4.bottomMargin;
                    layoutParams4.bottomMargin = 0;
                    bounceView2.getView().setLayoutParams(layoutParams4);
                }
                at2.m.f9124a.C = true;
            }
        }
    }

    public final void L3(boolean z16) {
        et2.x xVar;
        tt2.b bVar;
        et2.o oVar;
        Iterator it = ((ArrayList) this.f349546h).iterator();
        while (it.hasNext()) {
            ((et2.j) ((t0) it.next())).getClass();
            Set<Map.Entry> setEntrySet = et2.n.f223851e.entrySet();
            kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
            for (Map.Entry entry : setEntrySet) {
                et2.x xVar2 = (et2.x) entry.getValue();
                if (((xVar2 == null || (oVar = xVar2.f223884d) == null) ? false : oVar.d()) && (xVar = (et2.x) entry.getValue()) != null && (bVar = xVar.f223898u) != null) {
                    int i16 = tt2.b.f366969k;
                    if (bVar.isShowing()) {
                        int i17 = z16 ? 0 : 4;
                        View contentView = bVar.getContentView();
                        if (contentView != null) {
                            int visibility = contentView.getVisibility();
                            m2.j("MicroMsg.MaasAlbumTipPopup", "setPopupLayoutVisibility: old=" + visibility + ", new=" + i17, null);
                            if (visibility != i17) {
                                View contentView2 = bVar.getContentView();
                                if (contentView2 != null) {
                                    ArrayList arrayList = new ArrayList();
                                    ThreadLocal threadLocal = je0.c.f279565a;
                                    arrayList.add(Integer.valueOf(i17));
                                    Collections.reverse(arrayList);
                                    ie0.a.d(contentView2, arrayList.toArray(), "com/tencent/mm/plugin/gallery/view/AbsAutoDismissTipsPopup", "setPopupLayoutVisibility", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                    contentView2.setVisibility(((Integer) arrayList.get(0)).intValue());
                                    ie0.a.f(contentView2, "com/tencent/mm/plugin/gallery/view/AbsAutoDismissTipsPopup", "setPopupLayoutVisibility", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                }
                                if (i17 == 0) {
                                    bVar.b();
                                } else {
                                    bVar.a();
                                }
                            }
                        }
                    } else {
                        m2.j("MicroMsg.MaasAlbumTipPopup", "setPopupLayoutVisibility: had dismiss", null);
                    }
                }
            }
        }
        kw4.r rVar = kw4.r.f294432a;
        oh5.g gVar = this.f349545g;
        long j16 = this.f349550o;
        if (z16) {
            for (u0 u0Var : (List) ((oh5.n) gVar).getValue()) {
                View view = u0Var.f349533a;
                int visibility2 = view.getVisibility();
                int i18 = u0Var.f349534b;
                if (visibility2 != i18 && i18 == 0) {
                    view.getId();
                    kw4.a.a(view, new kw4.y(rVar), j16, x0.f349541d);
                }
            }
            return;
        }
        for (u0 u0Var2 : (List) ((oh5.n) gVar).getValue()) {
            View view2 = u0Var2.f349533a;
            u0Var2.f349534b = view2.getVisibility();
            if (view2.getVisibility() == 0) {
                v0 v0Var = new v0(this, view2);
                kw4.e0 e0Var = new kw4.e0(rVar);
                e0Var.f294420d = view2;
                if (e0Var.f()) {
                    v0Var.invoke();
                } else {
                    View view3 = e0Var.f294420d;
                    if (view3 != null) {
                        view3.post(new kw4.f(e0Var, j16, v0Var));
                    }
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        n0 n0Var = (n0) d05.z.f207384a.a(activity).e(n0.class);
        if (n0Var != null) {
            n0Var.M3(this, 1);
        }
        AppCompatActivity activity2 = getActivity();
        if ((activity2 instanceof MMActivity ? (MMActivity) activity2 : null) != null) {
            AppCompatActivity activity3 = getActivity();
            MMActivity mMActivity = activity3 instanceof MMActivity ? (MMActivity) activity3 : null;
            if (mMActivity != null) {
                androidx.appcompat.app.b supportActionBar = mMActivity.getSupportActionBar();
                if (supportActionBar != null) {
                    supportActionBar.o();
                }
                mMActivity.getWindow().clearFlags(1024);
                mMActivity.getWindow().addFlags(Integer.MIN_VALUE);
                View decorView = mMActivity.getWindow().getDecorView();
                kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
                if (decorView.getSystemUiVisibility() != 1280) {
                    decorView.setSystemUiVisibility(1280);
                }
                androidx.appcompat.app.b supportActionBar2 = mMActivity.getSupportActionBar();
                if (supportActionBar2 != null) {
                    supportActionBar2.L();
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        ((ArrayList) this.f349546h).clear();
    }
}
