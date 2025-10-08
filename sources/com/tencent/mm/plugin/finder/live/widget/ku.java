package com.tencent.mm.plugin.finder.live.widget;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class ku extends f {
    public View A;
    public String B;
    public com.tencent.mm.plugin.finder.assist.y1 C;

    /* renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f112355h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f112356i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f112357m;

    /* renamed from: n, reason: collision with root package name */
    public String f112358n;

    /* renamed from: o, reason: collision with root package name */
    public di5.r f112359o;

    /* renamed from: p, reason: collision with root package name */
    public View f112360p;

    /* renamed from: q, reason: collision with root package name */
    public View f112361q;

    /* renamed from: r, reason: collision with root package name */
    public View f112362r;

    /* renamed from: s, reason: collision with root package name */
    public View f112363s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f112364t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f112365u;

    /* renamed from: v, reason: collision with root package name */
    public View f112366v;

    /* renamed from: w, reason: collision with root package name */
    public TextView f112367w;

    /* renamed from: x, reason: collision with root package name */
    public ViewGroup f112368x;

    /* renamed from: y, reason: collision with root package name */
    public ViewGroup f112369y;

    /* renamed from: z, reason: collision with root package name */
    public View f112370z;

    /* JADX WARN: Illegal instructions before constructor call */
    public ku(Context context, kotlinx.coroutines.x0 scope, boolean z16, md2.n4 n4Var, int i16, kotlin.jvm.internal.i iVar) {
        boolean z17 = (i16 & 4) != 0 ? true : z16;
        md2.n4 uiMode = (i16 & 8) != 0 ? md2.n4.f304134d : n4Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(uiMode, "uiMode");
        super(context, z17, uiMode, false, 8, null);
        this.f112355h = scope;
        this.f112358n = "";
        this.B = "";
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.alv;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int i() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) throws Exception {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.f112360p = rootView.findViewById(R.id.gqf);
        this.f112361q = rootView.findViewById(R.id.gqe);
        TextView textView = (TextView) rootView.findViewById(R.id.gqd);
        kotlin.jvm.internal.o.d(textView);
        s65.a1.h(textView, new cu());
        CheckBox checkBox = (CheckBox) rootView.findViewById(R.id.lya);
        this.f112367w = (TextView) rootView.findViewById(R.id.tsf);
        View viewFindViewById = rootView.findViewById(R.id.f40426bz2);
        this.f112365u = (TextView) rootView.findViewById(R.id.gqh);
        this.f112362r = rootView.findViewById(R.id.f42541kk3);
        this.f112363s = rootView.findViewById(R.id.cl8);
        this.f112364t = (ImageView) rootView.findViewById(R.id.cl7);
        this.f112368x = (ViewGroup) rootView.findViewById(R.id.kih);
        this.f112366v = rootView.findViewById(R.id.dgg);
        CheckBox checkBox2 = (CheckBox) rootView.findViewById(R.id.kii);
        MMNeat7extView mMNeat7extView = (MMNeat7extView) rootView.findViewById(R.id.gqi);
        kotlin.jvm.internal.o.d(mMNeat7extView);
        CharSequence charSequenceA = mMNeat7extView.a();
        if (charSequenceA == null) {
            charSequenceA = "";
        }
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
        com.tencent.mm.pluginsdk.ui.span.d0 d0Var = new com.tencent.mm.pluginsdk.ui.span.d0(com.tencent.mm.pluginsdk.ui.span.a0.i(this.f111732d, charSequenceA));
        d0Var.b(new iu(this), charSequenceA.length() - 4, charSequenceA.length(), 33);
        mMNeat7extView.b(d0Var);
        md2.k4 k4Var = md2.k4.f304092a;
        kotlin.jvm.internal.o.d(viewFindViewById);
        md2.k4.b3(k4Var, viewFindViewById, 0, 0, 6, null);
        kotlin.jvm.internal.o.d(textView);
        com.tencent.mm.ui.sj.a(textView);
        TextView textView2 = this.f112365u;
        if (textView2 != null) {
            com.tencent.mm.ui.sj.a(textView2);
        }
        checkBox.setChecked(true);
        this.A = rootView.findViewById(R.id.sqk);
        this.f112369y = (ViewGroup) rootView.findViewById(R.id.t7u);
        this.f112370z = rootView.findViewById(R.id.t8x);
        CheckBox checkBox3 = (CheckBox) rootView.findViewById(R.id.t8w);
        checkBox3.setChecked(true);
        ViewGroup viewGroup = this.f112369y;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new vt(checkBox3));
        }
        View view = this.f112361q;
        if (view != null) {
            view.setOnClickListener(new wt(checkBox));
        }
        viewFindViewById.setOnClickListener(new xt(this));
        textView.setOnClickListener(new yt(checkBox3, this, checkBox, checkBox2));
        ViewGroup viewGroup2 = this.f112368x;
        if (viewGroup2 != null) {
            viewGroup2.setOnClickListener(new zt(checkBox2));
        }
        View view2 = this.f112361q;
        if (view2 != null) {
            s65.a1.h(view2, new au());
        }
        ViewGroup viewGroup3 = this.f112369y;
        if (viewGroup3 != null) {
            s65.a1.h(viewGroup3, new bu());
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void u() {
        View view;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayGenWidget", "replayWording:" + this.f112358n, null);
        TextView textView = this.f112367w;
        if (textView != null) {
            String string = this.f112358n;
            if (string.length() == 0) {
                string = this.f111732d.getString(R.string.d3n);
                kotlin.jvm.internal.o.f(string, "getString(...)");
            }
            textView.setText(string);
        }
        View view2 = this.f112360p;
        if (view2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveReplayGenWidget", "refreshLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveReplayGenWidget", "refreshLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (this.f112356i) {
            ViewGroup viewGroup = this.f112369y;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
        } else {
            ViewGroup viewGroup2 = this.f112369y;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
            }
        }
        View view3 = this.f112370z;
        if (view3 != null) {
            ViewGroup viewGroup3 = this.f112369y;
            int visibility = viewGroup3 != null ? viewGroup3.getVisibility() : 8;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(visibility));
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveReplayGenWidget", "refreshLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/widget/FinderLiveReplayGenWidget", "refreshLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (this.f112357m) {
            View view4 = this.f112361q;
            if (view4 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveReplayGenWidget", "refreshLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/widget/FinderLiveReplayGenWidget", "refreshLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            View view5 = this.f112361q;
            if (view5 != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveReplayGenWidget", "refreshLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/widget/FinderLiveReplayGenWidget", "refreshLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        View view6 = this.A;
        if (view6 != null) {
            View view7 = this.f112361q;
            int visibility2 = view7 != null ? view7.getVisibility() : 8;
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList5.add(Integer.valueOf(visibility2));
            Collections.reverse(arrayList5);
            ie0.a.d(view6, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveReplayGenWidget", "refreshLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/finder/live/widget/FinderLiveReplayGenWidget", "refreshLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ViewGroup viewGroup4 = this.f112368x;
        if (viewGroup4 != null) {
            viewGroup4.setVisibility(8);
        }
        View view8 = this.f112366v;
        if (view8 != null) {
            ViewGroup viewGroup5 = this.f112368x;
            int visibility3 = viewGroup5 != null ? viewGroup5.getVisibility() : 8;
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal6 = je0.c.f279565a;
            arrayList6.add(Integer.valueOf(visibility3));
            Collections.reverse(arrayList6);
            ie0.a.d(view8, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveReplayGenWidget", "refreshLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/finder/live/widget/FinderLiveReplayGenWidget", "refreshLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view9 = this.f112361q;
        if (!(view9 != null && view9.getVisibility() == 0)) {
            ViewGroup viewGroup6 = this.f112369y;
            if (!(viewGroup6 != null && viewGroup6.getVisibility() == 0)) {
                ViewGroup viewGroup7 = this.f112368x;
                if (!(viewGroup7 != null && viewGroup7.getVisibility() == 0) && (view = this.f112362r) != null) {
                    ArrayList arrayList7 = new ArrayList();
                    ThreadLocal threadLocal7 = je0.c.f279565a;
                    arrayList7.add(8);
                    Collections.reverse(arrayList7);
                    ie0.a.d(view, arrayList7.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveReplayGenWidget", "refreshLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList7.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveReplayGenWidget", "refreshLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
        }
        StringBuilder sb6 = new StringBuilder("refreshLayout: highlightLayout.visibility = ");
        ViewGroup viewGroup8 = this.f112369y;
        sb6.append(viewGroup8 != null ? Integer.valueOf(viewGroup8.getVisibility()) : null);
        sb6.append(",genDanmuLayout.visibility = ");
        View view10 = this.f112361q;
        sb6.append(view10 != null ? Integer.valueOf(view10.getVisibility()) : null);
        sb6.append(",onlyMemberGroup.visibility = ");
        ViewGroup viewGroup9 = this.f112368x;
        sb6.append(viewGroup9 != null ? Integer.valueOf(viewGroup9.getVisibility()) : null);
        sb6.append(",optionLayout.visibility = ");
        View view11 = this.f112362r;
        sb6.append(view11 != null ? Integer.valueOf(view11.getVisibility()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayGenWidget", sb6.toString(), null);
        super.u();
    }

    public final void w(int i16, int i17, Intent intent) {
        Uri data;
        if (i16 != 10019 && i16 != 10020) {
            if (i16 != 100116) {
                return;
            }
            if (i17 == -1) {
                kotlinx.coroutines.l.d(this.f112355h, null, null, new eu(intent, this, null), 3, null);
                return;
            }
            com.tencent.mm.plugin.finder.assist.y1 y1Var = this.C;
            if (y1Var != null) {
                y1Var.b(i17);
                return;
            }
            return;
        }
        if (i17 != -1) {
            return;
        }
        String path = (intent == null || (data = intent.getData()) == null) ? null : data.getPath();
        if (com.tencent.mm.sdk.platformtools.x8.K0(path)) {
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            Context context = this.f111732d;
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).getClass();
            String str = com.tencent.mm.plugin.finder.assist.j9.f96809j;
            ((i70.e) oVar).getClass();
            path = com.tencent.mm.pluginsdk.ui.tools.g7.b((Activity) context, intent, str);
        }
        String str2 = path;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayGenWidget", "filePath[" + str2 + "] " + intent, null);
        if (str2 == null || str2.length() == 0) {
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ed(yc2.o1.f434185e);
            return;
        }
        Context context2 = this.f111732d;
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type android.app.Activity");
        com.tencent.mm.plugin.finder.assist.y1 y1Var2 = new com.tencent.mm.plugin.finder.assist.y1((Activity) context2, 100116);
        this.C = y1Var2;
        com.tencent.mm.plugin.finder.assist.y1.a(y1Var2, str2, com.tencent.mm.plugin.finder.assist.y1.f97190h.a(), 0.75f, this.f111732d.getResources().getColor(R.color.a3c), false, false, 32, null);
        if (this.f111732d instanceof i40.z) {
            rd5.u0 u0Var = rd5.t0.f344539d;
            ut utVar = new ut(this);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(utVar, 50L, false);
        }
    }

    public final void x(String path, String text) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(text, "text");
        ImageView imageView = this.f112364t;
        if (imageView != null) {
            oe2.p1 p1Var = oe2.p1.f319052a;
            p1Var.e().c(new oe2.z3(path, com.tencent.mm.plugin.finder.storage.f40.f119622f), imageView, p1Var.h(oe2.o1.f319025d));
        }
        this.B = path;
        TextView textView = this.f112365u;
        if (textView != null) {
            textView.setText(text);
        }
        View view = this.f112363s;
        if (view != null) {
            view.setOnClickListener(new ju(this));
        }
        u();
    }
}
