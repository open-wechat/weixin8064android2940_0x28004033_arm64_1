package com.tencent.mm.plugin.finder.live.widget;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class w3 {

    /* renamed from: a */
    public final Activity f113500a;

    /* renamed from: b */
    public final eg f113501b;

    /* renamed from: c */
    public final fe f113502c;

    public w3(Activity activity, ViewGroup container, tb2.e eVar) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(container, "container");
        this.f113500a = activity;
        eg egVar = new eg(activity);
        com.tencent.mm.plugin.finder.live.plugin.i basePlugin = egVar.getBasePlugin();
        if (basePlugin != null) {
            egVar.a(basePlugin);
        }
        this.f113501b = egVar;
        fe feVar = new fe(activity, eVar);
        feVar.f111805J = new v3(feVar, this);
        this.f113502c = feVar;
    }

    public final void a(int i16, boolean z16) {
        EditText editText;
        eg egVar = this.f113501b;
        hh hhVar = egVar.M;
        if (hhVar != null && !z16) {
            hhVar.f111982o.clearFocus();
        }
        uh uhVar = egVar.N;
        if (uhVar != null) {
            hh hhVar2 = uhVar.f113312o;
            if (hhVar2 != null && !z16) {
                hhVar2.f111982o.clearFocus();
            }
            ah ahVar = uhVar.f113313p;
            if (ahVar != null) {
                View view = ahVar.f111253p;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (i16 <= 0 || !z16) {
                    if (marginLayoutParams != null) {
                        marginLayoutParams.bottomMargin = 0;
                    }
                } else if (marginLayoutParams != null) {
                    marginLayoutParams.bottomMargin = i16;
                }
                view.setLayoutParams(marginLayoutParams);
            }
        }
        fe feVar = this.f113502c;
        View view2 = feVar.L;
        ViewGroup.LayoutParams layoutParams2 = view2 != null ? view2.getLayoutParams() : null;
        LinearLayout.LayoutParams layoutParams3 = layoutParams2 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams2 : null;
        if (i16 > com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.cz)) {
            if (layoutParams3 != null) {
                layoutParams3.bottomMargin = i16 - com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.cz);
            }
        } else if (layoutParams3 != null) {
            layoutParams3.bottomMargin = i16;
        }
        View view3 = feVar.L;
        ViewParent parent = view3 != null ? view3.getParent() : null;
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.updateViewLayout(feVar.L, layoutParams3);
        }
        if (z16 || (editText = feVar.Q) == null) {
            return;
        }
        editText.clearFocus();
    }

    public final void b() {
        Activity activity;
        eg egVar = this.f113501b;
        if (egVar != null) {
            WeakReference weakReferenceK = com.tencent.mm.app.x.k();
            if (weakReferenceK == null || (activity = (Activity) weakReferenceK.get()) == null) {
                WeakReference weakReferenceJ = com.tencent.mm.app.x.INSTANCE.j();
                activity = weakReferenceJ != null ? (Activity) weakReferenceJ.get() : null;
            }
            if (activity instanceof com.tencent.mm.plugin.webview.core.v0) {
                activity.finish();
            }
            tw4.u7.i(egVar.getContext(), egVar.getContext().getString(R.string.lv8), R.raw.icons_filled_done);
            if (egVar.S) {
                View view = egVar.B;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansListWidget", "onSuperFansUpgradeSuccess", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansListWidget", "onSuperFansUpgradeSuccess", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                egVar.f111683J.setVisibility(0);
            }
        }
    }

    public final void c(boolean z16) {
        this.f113501b.h(null, z16);
    }

    public /* synthetic */ w3(Activity activity, ViewGroup viewGroup, tb2.e eVar, int i16, kotlin.jvm.internal.i iVar) {
        this(activity, viewGroup, (i16 & 4) != 0 ? null : eVar);
    }
}
