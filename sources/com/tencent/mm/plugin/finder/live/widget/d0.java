package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes.dex */
public abstract class d0 extends com.tencent.mm.ui.widget.dialog.d2 {
    public final oh5.g A;
    public com.tencent.mm.ui.widget.dialog.v1 B;
    public d0 C;
    public di5.a D;
    public kotlinx.coroutines.x0 E;
    public boolean F;
    public boolean G;

    /* renamed from: e */
    public final Context f111497e;

    /* renamed from: f */
    public final boolean f111498f;

    /* renamed from: g */
    public final md2.n4 f111499g;

    /* renamed from: h */
    public final float f111500h;

    /* renamed from: i */
    public final oh5.g f111501i;

    /* renamed from: m */
    public final oh5.g f111502m;

    /* renamed from: n */
    public final oh5.g f111503n;

    /* renamed from: o */
    public final oh5.g f111504o;

    /* renamed from: p */
    public final oh5.g f111505p;

    /* renamed from: q */
    public final oh5.g f111506q;

    /* renamed from: r */
    public final oh5.g f111507r;

    /* renamed from: s */
    public final oh5.g f111508s;

    /* renamed from: t */
    public final oh5.g f111509t;

    /* renamed from: u */
    public final oh5.g f111510u;

    /* renamed from: v */
    public final oh5.g f111511v;

    /* renamed from: w */
    public final oh5.g f111512w;

    /* renamed from: x */
    public final oh5.g f111513x;

    /* renamed from: y */
    public final oh5.g f111514y;

    /* renamed from: z */
    public final oh5.g f111515z;

    public d0(Context context, boolean z16, md2.n4 uiMode, float f16, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 2) != 0 ? true : z16;
        uiMode = (i16 & 4) != 0 ? md2.n4.f304134d : uiMode;
        f16 = (i16 & 8) != 0 ? -1.0f : f16;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(uiMode, "uiMode");
        this.f111497e = context;
        this.f111498f = z16;
        this.f111499g = uiMode;
        this.f111500h = f16;
        this.f111501i = oh5.h.a(new s(this));
        this.f111502m = oh5.h.a(new v(this));
        this.f111503n = oh5.h.a(new h(this));
        this.f111504o = oh5.h.a(new w(this));
        this.f111505p = oh5.h.a(new l(this));
        this.f111506q = oh5.h.a(new g(this));
        this.f111507r = oh5.h.a(new i(this));
        oh5.h.a(new j(this));
        this.f111508s = oh5.h.a(new r(this));
        this.f111509t = oh5.h.a(new c0(this));
        this.f111510u = oh5.h.a(new a0(this));
        this.f111511v = oh5.h.a(new b0(this));
        this.f111512w = oh5.h.a(new t(this));
        this.f111513x = oh5.h.a(new u(this));
        this.f111514y = oh5.h.a(new y(this));
        this.f111515z = oh5.h.a(new z(this));
        this.A = oh5.h.a(new x(this));
    }

    public static /* synthetic */ void J(d0 d0Var, d0 d0Var2, boolean z16, int i16, int i17, Object obj) throws Resources.NotFoundException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openPanel");
        }
        if ((i17 & 1) != 0) {
            d0Var2 = null;
        }
        if ((i17 & 2) != 0) {
            z16 = false;
        }
        if ((i17 & 4) != 0) {
            i16 = 0;
        }
        d0Var.I(d0Var2, z16, i16);
    }

    public static /* synthetic */ void h(d0 d0Var, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: closePanel");
        }
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        d0Var.g(z16);
    }

    public final View v() {
        Object value = ((oh5.n) this.f111504o).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    private final TextView z() {
        Object value = ((oh5.n) this.f111509t).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public abstract void A(View view);

    public boolean B() {
        return this instanceof rc2.f0;
    }

    public boolean C() {
        com.tencent.mm.ui.widget.dialog.v1 v1Var;
        com.tencent.mm.ui.widget.dialog.v1 v1Var2 = this.B;
        if (v1Var2 != null && v1Var2.f()) {
            return true;
        }
        d0 d0Var = this.C;
        return d0Var != null && (v1Var = d0Var.B) != null && v1Var.f();
    }

    public boolean D() {
        return this instanceof rc2.f1;
    }

    public void E() {
        kotlinx.coroutines.x0 x0Var = this.E;
        if (x0Var != null) {
            kotlinx.coroutines.y0.d(x0Var, "onCancel", null, 2, null);
        }
    }

    public void F() {
        LinkedList<com.tencent.mm.ui.widget.dialog.d2> linkedList;
        if (B()) {
            this.F = false;
        }
        com.tencent.mm.ui.widget.dialog.v1 v1Var = this.B;
        if (v1Var != null && (linkedList = v1Var.D) != null) {
            for (com.tencent.mm.ui.widget.dialog.d2 d2Var : linkedList) {
                d0 d0Var = d2Var instanceof d0 ? (d0) d2Var : null;
                if (d0Var != null) {
                    d0Var.F();
                }
            }
        }
        di5.a aVar = this.D;
        if (aVar != null) {
            aVar.invoke();
        }
        kotlinx.coroutines.x0 x0Var = this.E;
        if (x0Var != null) {
            kotlinx.coroutines.y0.d(x0Var, "onDismiss", null, 2, null);
        }
    }

    public void G() {
        h(this, false, 1, null);
    }

    public void H() {
        h(this, false, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x01a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void I(com.tencent.mm.plugin.finder.live.widget.d0 r20, boolean r21, int r22) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 870
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.d0.I(com.tencent.mm.plugin.finder.live.widget.d0, boolean, int):void");
    }

    public final void K(int i16) {
        Drawable background = v().getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(this.f111497e.getResources().getColor(i16));
        }
    }

    public final void L(int i16) {
        View view;
        p().setVisibility(i16);
        if (i16 != 0 || (view = (View) ((oh5.n) this.f111514y).getValue()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/BaseBottomPanelSheetPage", "setHeaderVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/BaseBottomPanelSheetPage", "setHeaderVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void M(Drawable drawable) {
        v().setBackground(drawable);
    }

    public final void N(int i16) throws Resources.NotFoundException {
        BottomSheetBehavior bottomSheetBehavior;
        oh5.g gVar = this.f111514y;
        if (i16 != 0) {
            View view = (View) ((oh5.n) gVar).getValue();
            if (view == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/BaseBottomPanelSheetPage", "setScrollHeaderVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/BaseBottomPanelSheetPage", "setScrollHeaderVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        float dimension = v().getContext().getResources().getDimension(R.dimen.dj);
        float dimension2 = v().getContext().getResources().getDimension(R.dimen.cn);
        float dimension3 = v().getContext().getResources().getDimension(R.dimen.bl);
        com.tencent.mm.ui.widget.dialog.v1 v1Var = this.B;
        if (v1Var != null && (bottomSheetBehavior = v1Var.f198627r) != null) {
            bottomSheetBehavior.f26084z = new k(this, dimension, dimension3, dimension2);
        }
        View view2 = (View) ((oh5.n) gVar).getValue();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/BaseBottomPanelSheetPage", "setScrollHeaderVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/BaseBottomPanelSheetPage", "setScrollHeaderVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        p().setVisibility(8);
    }

    public final void O(String title) {
        kotlin.jvm.internal.o.g(title, "title");
        if (title.length() == 0) {
            z().setVisibility(8);
        } else {
            z().setText(title);
            z().setVisibility(0);
        }
    }

    public final void P() {
        com.tencent.mm.ui.sj.a(z());
    }

    @Override // com.tencent.mm.ui.widget.dialog.d2
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return v();
    }

    public void f() {
    }

    public void g(boolean z16) {
        com.tencent.mm.ui.widget.dialog.v1 v1Var;
        com.tencent.mm.ui.widget.dialog.v1 v1Var2;
        com.tencent.mm.ui.widget.dialog.v1 v1Var3;
        d0 d0Var = this.C;
        if (d0Var != null) {
            if (d0Var != null && d0Var.C()) {
                if (z16) {
                    d0 d0Var2 = this.C;
                    if (d0Var2 != null && (v1Var3 = d0Var2.B) != null) {
                        v1Var3.g(this);
                    }
                } else {
                    d0 d0Var3 = this.C;
                    if (d0Var3 != null && (v1Var2 = d0Var3.B) != null) {
                        v1Var2.c(this, false);
                    }
                }
                this.C = null;
                return;
            }
        }
        this.C = null;
        com.tencent.mm.ui.widget.dialog.v1 v1Var4 = this.B;
        if (!(v1Var4 != null && v1Var4.f()) || (v1Var = this.B) == null) {
            return;
        }
        v1Var.o();
    }

    public View i() {
        return null;
    }

    public View j() {
        return null;
    }

    public boolean k() {
        return this instanceof g72.w;
    }

    public TextView l() {
        TextView textView = new TextView(this.f111497e);
        textView.setTextSize(0, textView.getContext().getResources().getDimension(R.dimen.cn));
        textView.setBackground(textView.getContext().getResources().getDrawable(R.drawable.a0s));
        int iB = is4.a.b(textView.getContext(), 12);
        int iB2 = is4.a.b(textView.getContext(), 4);
        textView.setPadding(iB, iB2, iB, iB2);
        textView.setEnabled(false);
        textView.setTextColor(textView.getContext().getResources().getColor(R.color.f));
        textView.setText(textView.getContext().getResources().getString(R.string.v5));
        return textView;
    }

    public final FrameLayout m() {
        Object value = ((oh5.n) this.f111506q).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (FrameLayout) value;
    }

    public abstract int n();

    public oh5.l o() {
        return new oh5.l("", "");
    }

    public final RelativeLayout p() {
        Object value = ((oh5.n) this.f111505p).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (RelativeLayout) value;
    }

    public int q() {
        return 0;
    }

    public View r(md2.n4 uiMode) {
        kotlin.jvm.internal.o.g(uiMode, "uiMode");
        return null;
    }

    public final d0 s(d0 d0Var) {
        return (d0Var != null ? d0Var.C : null) == null ? d0Var : s(d0Var.C);
    }

    public final View t() {
        return (View) ((oh5.n) this.f111502m).getValue();
    }

    public final View u() {
        return v();
    }

    public int w() {
        return 8;
    }

    public int x() {
        return 48;
    }

    public String y() {
        return "";
    }
}
