package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class kg implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sg f107171d;

    public kg(sg sgVar) {
        this.f107171d = sgVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommonInfoPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.L6((pp2.qa) mVarC, yc2.i4.M, "2", null, 4, null);
        sg sgVar = this.f107171d;
        int iW1 = sgVar.w1();
        ViewGroup viewGroup = sgVar.f3734d;
        if (iW1 == 1) {
            com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(viewGroup.getContext(), 2, 0, true, false);
            o3Var.w(viewGroup.getContext().getResources().getString(R.string.f46425vi));
            o3Var.v(6);
            o3Var.F = new pg(o3Var);
            View viewInflate = com.tencent.mm.ui.ad.b(viewGroup.getContext()).inflate(R.layout.and, (ViewGroup) null);
            TextView textView = viewInflate != null ? (TextView) viewInflate.findViewById(R.id.l3j) : null;
            if (textView != null) {
                textView.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dth));
            }
            o3Var.j(viewInflate);
            o3Var.A();
        } else if (iW1 == 2) {
            com.tencent.mm.ui.widget.dialog.o3 o3Var2 = new com.tencent.mm.ui.widget.dialog.o3(viewGroup.getContext(), 2, 0, true, false);
            o3Var2.w(viewGroup.getContext().getResources().getString(R.string.f46425vi));
            o3Var2.v(6);
            o3Var2.F = new qg(o3Var2);
            View viewInflate2 = com.tencent.mm.ui.ad.b(viewGroup.getContext()).inflate(R.layout.ama, (ViewGroup) null);
            TextView textView2 = viewInflate2 != null ? (TextView) viewInflate2.findViewById(R.id.l3i) : null;
            if (textView2 != null) {
                textView2.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.eez));
            }
            TextView textView3 = viewInflate2 != null ? (TextView) viewInflate2.findViewById(R.id.l3e) : null;
            if (textView3 != null) {
                textView3.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.eex));
            }
            TextView textView4 = viewInflate2 != null ? (TextView) viewInflate2.findViewById(R.id.l3f) : null;
            if (textView4 != null) {
                textView4.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.eey));
            }
            TextView textView5 = viewInflate2 != null ? (TextView) viewInflate2.findViewById(R.id.l3c) : null;
            if (textView5 != null) {
                textView5.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.eev));
            }
            TextView textView6 = viewInflate2 != null ? (TextView) viewInflate2.findViewById(R.id.l3d) : null;
            if (textView6 != null) {
                textView6.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.eew));
            }
            View viewFindViewById = viewInflate2 != null ? viewInflate2.findViewById(R.id.l3b) : null;
            if (viewFindViewById != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                View view2 = viewFindViewById;
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommonInfoPlugin", "showExceptionTipPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommonInfoPlugin", "showExceptionTipPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById2 = viewInflate2 != null ? viewInflate2.findViewById(R.id.l3a) : null;
            if (viewFindViewById2 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                View view3 = viewFindViewById2;
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommonInfoPlugin", "showExceptionTipPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommonInfoPlugin", "showExceptionTipPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            o3Var2.j(viewInflate2);
            o3Var2.A();
        } else if (iW1 == 4) {
            com.tencent.mm.ui.widget.dialog.o3 o3Var3 = new com.tencent.mm.ui.widget.dialog.o3(viewGroup.getContext(), 2, 0, true, false);
            o3Var3.w(viewGroup.getContext().getResources().getString(R.string.f46425vi));
            o3Var3.v(6);
            o3Var3.F = new rg(o3Var3);
            View viewInflate3 = com.tencent.mm.ui.ad.b(viewGroup.getContext()).inflate(R.layout.and, (ViewGroup) null);
            TextView textView7 = viewInflate3 != null ? (TextView) viewInflate3.findViewById(R.id.l3j) : null;
            if (textView7 != null) {
                textView7.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.egd));
            }
            o3Var3.j(viewInflate3);
            o3Var3.A();
        } else if (iW1 == 8) {
            com.tencent.mm.ui.widget.dialog.o3 o3Var4 = new com.tencent.mm.ui.widget.dialog.o3(viewGroup.getContext(), 2, 0, true, false);
            o3Var4.w(viewGroup.getContext().getResources().getString(R.string.f46425vi));
            o3Var4.v(6);
            o3Var4.F = new og(o3Var4);
            View viewInflate4 = com.tencent.mm.ui.ad.b(viewGroup.getContext()).inflate(R.layout.ama, (ViewGroup) null);
            TextView textView8 = viewInflate4 != null ? (TextView) viewInflate4.findViewById(R.id.l3i) : null;
            if (textView8 != null) {
                textView8.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dzn));
            }
            TextView textView9 = viewInflate4 != null ? (TextView) viewInflate4.findViewById(R.id.l3e) : null;
            if (textView9 != null) {
                textView9.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dzl));
            }
            TextView textView10 = viewInflate4 != null ? (TextView) viewInflate4.findViewById(R.id.l3f) : null;
            if (textView10 != null) {
                textView10.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dzm));
            }
            TextView textView11 = viewInflate4 != null ? (TextView) viewInflate4.findViewById(R.id.l3c) : null;
            if (textView11 != null) {
                textView11.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dzj));
            }
            TextView textView12 = viewInflate4 != null ? (TextView) viewInflate4.findViewById(R.id.l3d) : null;
            if (textView12 != null) {
                textView12.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dzk));
            }
            View viewFindViewById3 = viewInflate4 != null ? viewInflate4.findViewById(R.id.l3b) : null;
            if (viewFindViewById3 != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                View view4 = viewFindViewById3;
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommonInfoPlugin", "showExceptionTipPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommonInfoPlugin", "showExceptionTipPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById4 = viewInflate4 != null ? viewInflate4.findViewById(R.id.l3a) : null;
            if (viewFindViewById4 != null) {
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                View view5 = viewFindViewById4;
                ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommonInfoPlugin", "showExceptionTipPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById4.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommonInfoPlugin", "showExceptionTipPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            o3Var4.j(viewInflate4);
            o3Var4.A();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommonInfoPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
