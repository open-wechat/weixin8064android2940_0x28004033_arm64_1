package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.Intent;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.jt1;
import wq4.xo1;
import wq4.z61;

/* loaded from: classes.dex */
public final class z2 extends UIComponent implements pp2.v6 {

    /* renamed from: d */
    public final String f111084d;

    /* renamed from: e */
    public View f111085e;

    /* renamed from: f */
    public WxRecyclerView f111086f;

    /* renamed from: g */
    public final LinkedList f111087g;

    /* renamed from: h */
    public boolean f111088h;

    /* renamed from: i */
    public boolean f111089i;

    /* renamed from: m */
    public z61 f111090m;

    /* renamed from: n */
    public jt1 f111091n;

    /* renamed from: o */
    public final kotlinx.coroutines.x0 f111092o;

    /* renamed from: p */
    public boolean f111093p;

    /* renamed from: q */
    public final oh5.g f111094q;

    /* renamed from: r */
    public di5.a f111095r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f111084d = "Micro.FinderJoinLiveVisibleInfoUIC";
        this.f111087g = new LinkedList();
        this.f111092o = kotlinx.coroutines.y0.a(((kotlinx.coroutines.b3) kotlinx.coroutines.r3.a(null, 1, null)).plus(kotlinx.coroutines.p1.f293216c));
        this.f111094q = oh5.h.a(new y2(this));
    }

    public static final void B3(z2 z2Var) {
        z2Var.getClass();
        xo1 xo1Var = qb2.w6.f335078p;
        String str = "currentLevel = " + j52.v1.N;
        String str2 = z2Var.f111084d;
        com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
        StringBuilder sb6 = new StringBuilder("url: ");
        sb6.append(xo1Var != null ? xo1Var.getString(3) : null);
        com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
        String strW0 = md2.k4.f304092a.w0(xo1Var);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", strW0);
        intent.putExtra("convertActivityFromTranslucent", true);
        oq4.l.n(z2Var.getContext(), "webview", ".ui.tools.WebViewUI", intent, 1016);
        di5.a aVar = z2Var.f111095r;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x01e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object C3(kotlin.coroutines.Continuation r28) {
        /*
            Method dump skipped, instructions count: 530
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.viewmodel.z2.C3(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public View D3(z61 z61Var, jt1 modInfo, boolean z16, boolean z17, boolean z18) {
        Object objG;
        boolean z19;
        kotlin.jvm.internal.o.g(modInfo, "modInfo");
        this.f111093p = false;
        this.f111090m = z61Var;
        StringBuilder sb6 = new StringBuilder("[refresh] data = ");
        if (z61Var == null || (objG = ah0.b0.g(z61Var)) == null) {
            objG = "null";
        }
        sb6.append(objG);
        String string = sb6.toString();
        String str = this.f111084d;
        com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
        if (z61Var != null) {
            this.f111088h = z16;
            this.f111089i = z17;
            this.f111091n = modInfo;
            boolean zY = ah0.v.y(z61Var.getInteger(0), 1);
            boolean zY2 = ah0.v.y(z61Var.getInteger(0), 2);
            boolean zY3 = ah0.v.y(z61Var.getInteger(0), 4);
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_USER_INFO_FINDER_SETTING_LONG_SYNC;
            boolean z26 = (16 & r2VarD.t(y2Var, 0L)) != 0;
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            boolean z27 = (32 & rg0.j1.u().d().t(y2Var, 0L)) != 0;
            boolean z28 = (z26 || z27) ? false : true;
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            boolean z29 = !((512 & rg0.j1.u().d().t(y2Var, 0L)) != 0);
            com.tencent.mm.sdk.platformtools.m2.j(str, "[refresh] hasNormalOption:" + zY + ", hasInvisibleVipOption:" + zY2 + ", hasHideIdentityOption:" + zY3 + ", enableShowMysteriousAudienceInfo:" + z29 + ", chooseInvisibleVip:" + z26 + ", chooseHideIdentity:" + z27, null);
            if (zY2 || zY3) {
                LinkedList linkedList = this.f111087g;
                linkedList.clear();
                if (zY) {
                    String string2 = getActivity().getString(R.string.njf);
                    kotlin.jvm.internal.o.f(string2, "getString(...)");
                    String string3 = getActivity().getString(R.string.njg);
                    kotlin.jvm.internal.o.f(string3, "getString(...)");
                    linkedList.add(new m2(0, string2, string3, z28, null, 16, null));
                }
                if (zY2) {
                    String string4 = getActivity().getString(R.string.njb);
                    kotlin.jvm.internal.o.f(string4, "getString(...)");
                    String string5 = getActivity().getString(R.string.njc);
                    kotlin.jvm.internal.o.f(string5, "getString(...)");
                    z19 = z27;
                    linkedList.add(new m2(1, string4, string5, z26, null, 16, null));
                } else {
                    z19 = z27;
                }
                if (zY3) {
                    String string6 = getActivity().getString(R.string.njh);
                    kotlin.jvm.internal.o.f(string6, "getString(...)");
                    String string7 = getActivity().getString(R.string.nji);
                    kotlin.jvm.internal.o.f(string7, "getString(...)");
                    l2 l2Var = new l2(1, string6, string7, z29);
                    String string8 = getActivity().getString(R.string.njd);
                    kotlin.jvm.internal.o.f(string8, "getString(...)");
                    String string9 = getActivity().getString(R.string.nje);
                    kotlin.jvm.internal.o.f(string9, "getString(...)");
                    linkedList.add(new m2(2, string8, string9, z19, l2Var));
                }
                View viewInflate = ad.b(getActivity()).inflate(R.layout.e4l, (ViewGroup) null);
                this.f111085e = viewInflate;
                WxRecyclerView wxRecyclerView = viewInflate != null ? (WxRecyclerView) viewInflate.findViewById(R.id.szt) : null;
                this.f111086f = wxRecyclerView;
                oh5.g gVar = this.f111094q;
                if (wxRecyclerView != null) {
                    wxRecyclerView.setAdapter((x2) ((oh5.n) gVar).getValue());
                }
                WxRecyclerView wxRecyclerView2 = this.f111086f;
                if (wxRecyclerView2 != null) {
                    wxRecyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
                }
                ((x2) ((oh5.n) gVar).getValue()).notifyDataSetChanged();
                View view = this.f111085e;
                View viewFindViewById = view != null ? view.findViewById(R.id.szs) : null;
                View view2 = this.f111085e;
                TextView textView = view2 != null ? (TextView) view2.findViewById(R.id.szr) : null;
                if (this.f111089i) {
                    if (textView != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(8);
                        Collections.reverse(arrayList);
                        TextView textView2 = textView;
                        ie0.a.d(textView2, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        int iIntValue = ((Integer) arrayList.get(0)).intValue();
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(iIntValue));
                        Collections.reverse(arrayList2);
                        ie0.a.d(textView2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderJoinLiveVisibleInfoUIC", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        textView.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(textView2, "com/tencent/mm/plugin/finder/live/viewmodel/FinderJoinLiveVisibleInfoUIC", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        ie0.a.f(textView2, "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    if (viewFindViewById != null) {
                        ArrayList arrayList3 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList3.add(0);
                        Collections.reverse(arrayList3);
                        View view3 = viewFindViewById;
                        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        int iIntValue2 = ((Integer) arrayList3.get(0)).intValue();
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(Integer.valueOf(iIntValue2));
                        Collections.reverse(arrayList4);
                        ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderJoinLiveVisibleInfoUIC", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
                        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/viewmodel/FinderJoinLiveVisibleInfoUIC", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        ie0.a.f(view3, "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    if (viewFindViewById != null) {
                        viewFindViewById.setOnClickListener(new o2(this));
                    }
                } else {
                    String string10 = getContext().getString(R.string.nj_);
                    kotlin.jvm.internal.o.f(string10, "getString(...)");
                    String string11 = getContext().getString(R.string.nj9, string10);
                    kotlin.jvm.internal.o.f(string11, "getString(...)");
                    SpannableString spannableString = new SpannableString(string11);
                    int I = wk5.n0.I(string11, string10, 0, false, 6, null);
                    if (I >= 0 && string10.length() + I <= string11.length()) {
                        spannableString.setSpan(new p2(this), I, string10.length() + I, 33);
                    }
                    if (textView != null) {
                        textView.setText(spannableString);
                    }
                    if (textView != null) {
                        textView.setHighlightColor(getContext().getResources().getColor(android.R.color.transparent));
                    }
                    if (textView != null) {
                        textView.setMovementMethod(LinkMovementMethod.getInstance());
                    }
                    if (textView != null) {
                        ArrayList arrayList5 = new ArrayList();
                        ThreadLocal threadLocal3 = je0.c.f279565a;
                        arrayList5.add(0);
                        Collections.reverse(arrayList5);
                        TextView textView3 = textView;
                        ie0.a.d(textView3, arrayList5.toArray(), "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        int iIntValue3 = ((Integer) arrayList5.get(0)).intValue();
                        ArrayList arrayList6 = new ArrayList();
                        arrayList6.add(Integer.valueOf(iIntValue3));
                        Collections.reverse(arrayList6);
                        ie0.a.d(textView3, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderJoinLiveVisibleInfoUIC", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        textView.setVisibility(((Integer) arrayList6.get(0)).intValue());
                        ie0.a.f(textView3, "com/tencent/mm/plugin/finder/live/viewmodel/FinderJoinLiveVisibleInfoUIC", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        ie0.a.f(textView3, "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    if (viewFindViewById != null) {
                        ArrayList arrayList7 = new ArrayList();
                        ThreadLocal threadLocal4 = je0.c.f279565a;
                        arrayList7.add(8);
                        Collections.reverse(arrayList7);
                        View view4 = viewFindViewById;
                        ie0.a.d(view4, arrayList7.toArray(), "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        int iIntValue4 = ((Integer) arrayList7.get(0)).intValue();
                        ArrayList arrayList8 = new ArrayList();
                        arrayList8.add(Integer.valueOf(iIntValue4));
                        Collections.reverse(arrayList8);
                        ie0.a.d(view4, arrayList8.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderJoinLiveVisibleInfoUIC", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById.setVisibility(((Integer) arrayList8.get(0)).intValue());
                        ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/viewmodel/FinderJoinLiveVisibleInfoUIC", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        ie0.a.f(view4, "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                }
                if (!z18) {
                    View view5 = this.f111085e;
                    if (view5 != null) {
                        view5.setPadding(0, 0, 0, 0);
                    }
                    WxRecyclerView wxRecyclerView3 = this.f111086f;
                    if (wxRecyclerView3 != null) {
                        wxRecyclerView3.setBackgroundColor(getContext().getResources().getColor(R.color.c));
                    }
                }
                return this.f111085e;
            }
        }
        return null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        kotlinx.coroutines.y0.e(this.f111092o, null, 1, null);
    }
}
