package com.tencent.mm.plugin.finder.highlight;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class j implements g, w65.d {

    /* renamed from: d */
    public final n f105603d;

    /* renamed from: e */
    public FinderLiveHighlightDrawer f105604e;

    /* renamed from: f */
    public TextView f105605f;

    /* renamed from: g */
    public View f105606g;

    /* renamed from: h */
    public View f105607h;

    /* renamed from: i */
    public View f105608i;

    /* renamed from: m */
    public RefreshLoadMoreLayout f105609m;

    /* renamed from: n */
    public t2 f105610n;

    /* renamed from: o */
    public Context f105611o;

    public j(n presenter) {
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f105603d = presenter;
    }

    @Override // w65.d
    public void a(float f16) {
        float f17 = f16 * 2.5f;
        float f18 = f17 < 0.0f ? 0.0f : f17;
        if (f18 > 1.0f) {
            f18 = 1.0f;
        }
        if (f17 > 1.0f) {
            f17 = 1.0f;
        }
        float f19 = 0.0f < f17 ? f17 : 0.0f;
        Context context = this.f105611o;
        if (context == null) {
            kotlin.jvm.internal.o.o("context");
            throw null;
        }
        int iB = is4.a.b(context, 16);
        Context context2 = this.f105611o;
        if (context2 == null) {
            kotlin.jvm.internal.o.o("context");
            throw null;
        }
        int iB2 = is4.a.b(context2, 4);
        View view = this.f105606g;
        if (view == null) {
            kotlin.jvm.internal.o.o("headerLine");
            throw null;
        }
        if (view == null) {
            kotlin.jvm.internal.o.o("headerLine");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = (int) (iB2 + (f19 * (iB - iB2)));
        view.setLayoutParams(layoutParams);
        View view2 = this.f105608i;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("headerArrow");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f18));
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/highlight/FinderLiveHighlightDrawerBuilder", "onDrawerTranslation", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/highlight/FinderLiveHighlightDrawerBuilder", "onDrawerTranslation", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    @Override // w65.d
    public void b() {
        this.f105603d.getClass();
        FinderLiveHighlightDrawer finderLiveHighlightDrawer = this.f105604e;
        if (finderLiveHighlightDrawer == null) {
            kotlin.jvm.internal.o.o("highlightDrawer");
            throw null;
        }
        finderLiveHighlightDrawer.t(this);
        RecyclerView recyclerView = g().getRecyclerView();
        t2 t2Var = this.f105610n;
        if (t2Var != null) {
            recyclerView.U0(t2Var);
        } else {
            kotlin.jvm.internal.o.o("scrollListener");
            throw null;
        }
    }

    @Override // w65.d
    public void c(boolean z16, boolean z17, int i16) {
        n nVar = this.f105603d;
        if (!z16 || !z17) {
            if (z16 || !z17) {
                return;
            }
            nVar.getClass();
            return;
        }
        if (this.f105604e == null) {
            kotlin.jvm.internal.o.o("highlightDrawer");
            throw null;
        }
        nVar.getClass();
        nVar.f105617d = this;
        g().H(null);
    }

    public final RefreshLoadMoreLayout g() {
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f105609m;
        if (refreshLoadMoreLayout != null) {
            return refreshLoadMoreLayout;
        }
        kotlin.jvm.internal.o.o("rlLayout");
        throw null;
    }
}
