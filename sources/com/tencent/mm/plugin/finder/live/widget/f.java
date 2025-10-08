package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: d */
    public final Context f111732d;

    /* renamed from: e */
    public final View f111733e;

    /* renamed from: f */
    public final View f111734f;

    /* renamed from: g */
    public final w52.g f111735g;

    public f(Context context, boolean z16, md2.n4 n4Var, boolean z17, int i16, kotlin.jvm.internal.i iVar) throws Resources.NotFoundException {
        boolean z18 = (i16 & 2) != 0 ? true : z16;
        md2.n4 uiMode = (i16 & 4) != 0 ? md2.n4.f304134d : n4Var;
        boolean z19 = (i16 & 8) != 0 ? false : z17;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(uiMode, "uiMode");
        this.f111732d = context;
        View viewB = b();
        this.f111733e = viewB;
        View viewC = c();
        this.f111734f = viewC;
        w52.g gVar = new w52.g(context, z18, uiMode, z19);
        if (viewB != null) {
            gVar.f389048i.addView(viewB);
            View view = gVar.f389046g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/actionsheet/FinderLiveBottomSheet", "setLeftView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/actionsheet/FinderLiveBottomSheet", "setLeftView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (viewC != null) {
            gVar.f389052m.addView(viewC);
            gVar.f389053n.setVisibility(8);
        }
        gVar.f389057r = new c(this);
        gVar.f389058s = new d(this);
        md2.n4 n4Var2 = gVar.f389041b;
        FrameLayout frameLayout = gVar.f389045f;
        View viewJ = j(frameLayout, n4Var2);
        viewJ = viewJ == null ? LayoutInflater.from(gVar.f389040a).inflate(h(), (ViewGroup) frameLayout, false) : viewJ;
        kotlin.jvm.internal.o.d(viewJ);
        m(viewJ);
        boolean zN = n();
        com.tencent.mm.ui.widget.dialog.v1 v1Var = gVar.f389042c;
        v1Var.f198624o = true ^ zN;
        gVar.b(i());
        if (k() == 0) {
            View view2 = gVar.f389043d;
            float dimension = view2.getContext().getResources().getDimension(R.dimen.dj);
            float dimension2 = view2.getContext().getResources().getDimension(R.dimen.cn);
            float dimension3 = view2.getContext().getResources().getDimension(R.dimen.bl);
            BottomSheetBehavior bottomSheetBehavior = v1Var.f198627r;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.f26084z = new w52.f(gVar, dimension, dimension3, dimension2);
            }
            View view3 = gVar.f389054o;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/actionsheet/FinderLiveBottomSheet", "setScrollHeaderVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/actionsheet/FinderLiveBottomSheet", "setScrollHeaderVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            gVar.f389044e.setVisibility(8);
        } else {
            View view4 = gVar.f389054o;
            if (view4 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/actionsheet/FinderLiveBottomSheet", "setScrollHeaderVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/actionsheet/FinderLiveBottomSheet", "setScrollHeaderVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        v1Var.f198635z = p();
        gVar.d(l());
        gVar.e("", "");
        frameLayout.addView(viewJ);
        this.f111735g = gVar;
        if (viewB != null) {
            viewB.setOnClickListener(new a(this));
        }
        if (viewC != null) {
            viewC.setOnClickListener(new b(this));
        }
    }

    public void a() {
        this.f111735g.f389042c.o();
    }

    public View b() {
        return null;
    }

    public View c() {
        return null;
    }

    public WeImageView d() {
        WeImageView weImageView = new WeImageView(this.f111732d);
        weImageView.setImageResource(R.raw.icons_outlined_arrow);
        weImageView.setRotation(180.0f);
        weImageView.setIconColor(weImageView.getContext().getResources().getColor(R.color.FG_0));
        weImageView.setLayoutParams(new ViewGroup.LayoutParams(is4.a.b(weImageView.getContext(), 12), is4.a.b(weImageView.getContext(), 24)));
        return weImageView;
    }

    public TextView e() {
        TextView textView = new TextView(this.f111732d);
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

    public TextView f() {
        TextView textView = new TextView(this.f111732d);
        textView.setTextSize(0, textView.getContext().getResources().getDimension(R.dimen.cb));
        textView.setTextColor(textView.getContext().getResources().getColor(R.color.FG_0));
        textView.setText(textView.getContext().getResources().getString(R.string.sg));
        return textView;
    }

    public WeImageView g() {
        WeImageView weImageView = new WeImageView(this.f111732d);
        weImageView.setImageResource(R.raw.icons_filled_close);
        weImageView.setIconColor(weImageView.getContext().getResources().getColor(R.color.FG_0));
        weImageView.setLayoutParams(new ViewGroup.LayoutParams(is4.a.b(weImageView.getContext(), 24), is4.a.b(weImageView.getContext(), 24)));
        return weImageView;
    }

    public abstract int h();

    public int i() {
        return 0;
    }

    public View j(ViewGroup root, md2.n4 uiMode) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(uiMode, "uiMode");
        return null;
    }

    public int k() {
        return 8;
    }

    public String l() {
        return "";
    }

    public abstract void m(View view);

    public boolean n() {
        return this instanceof u82.c;
    }

    public boolean o() {
        return this.f111735g.f389042c.f();
    }

    public boolean p() {
        return this instanceof y92.w;
    }

    public void q() {
    }

    public void r() {
        ((f12.a1) ((dz0.qa) bv4.n0.c(dz0.qa.class))).Ra(this);
    }

    public void s() {
        a();
    }

    public void t() {
        a();
    }

    public void u() {
        w52.g gVar = this.f111735g;
        gVar.f(0);
        com.tencent.mm.sdk.platformtools.m2.j("BaseBottomPanelSheet", "start openPanel", null);
        ((f12.a1) ((dz0.qa) bv4.n0.c(dz0.qa.class))).Ta(this);
        gVar.f389043d.getViewTreeObserver().addOnGlobalLayoutListener(new e(this));
    }

    public void v(String mainTitle, String secondTitle) {
        kotlin.jvm.internal.o.g(mainTitle, "mainTitle");
        kotlin.jvm.internal.o.g(secondTitle, "secondTitle");
        this.f111735g.e(mainTitle, secondTitle);
    }
}
