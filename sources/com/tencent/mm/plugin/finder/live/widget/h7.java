package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.j47;

/* loaded from: classes3.dex */
public final class h7 extends d0 implements View.OnClickListener {
    public final MMActivity H;
    public final k72.m I;

    /* renamed from: J, reason: collision with root package name */
    public View f111964J;
    public EditText K;
    public WeImageView L;
    public MMProcessBar M;
    public WxRecyclerView N;
    public c6 P;
    public TabLayout Q;
    public ViewPager R;
    public View S;
    public TextView T;
    public int U;
    public kotlinx.coroutines.q2 V;
    public boolean W;
    public List X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h7(Context context, MMActivity activity, k72.m controller) {
        super(context, false, null, 0.75f, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.H = activity;
        this.I = controller;
        this.X = ph5.p0.f327427d;
    }

    public static final void Q(h7 h7Var) {
        kotlinx.coroutines.q2 q2Var = h7Var.V;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        h7Var.T(h7Var.K);
        EditText editText = h7Var.K;
        if (editText != null) {
            editText.clearComposingText();
        }
        EditText editText2 = h7Var.K;
        if (editText2 != null) {
            editText2.clearFocus();
        }
        EditText editText3 = h7Var.K;
        if (editText3 != null) {
            editText3.setText("");
        }
        h7Var.I.N3();
        c6 c6Var = h7Var.P;
        WxRecyclerView wxRecyclerView = c6Var != null ? c6Var.f111411e : null;
        if (wxRecyclerView != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(wxRecyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "switchToTabMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            wxRecyclerView.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(wxRecyclerView, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "switchToTabMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        c6 c6Var2 = h7Var.P;
        TextView textView = c6Var2 != null ? c6Var2.f111412f : null;
        if (textView != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(textView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "switchToTabMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(textView, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "switchToTabMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        MMProcessBar mMProcessBar = h7Var.M;
        if (mMProcessBar != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(mMProcessBar, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "switchToTabMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            mMProcessBar.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(mMProcessBar, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "switchToTabMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TabLayout tabLayout = h7Var.Q;
        if (tabLayout == null) {
            kotlin.jvm.internal.o.o("tabLayout");
            throw null;
        }
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal4 = je0.c.f279565a;
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(tabLayout, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "switchToTabMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        tabLayout.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(tabLayout, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "switchToTabMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ViewPager viewPager = h7Var.R;
        if (viewPager == null) {
            kotlin.jvm.internal.o.o("viewPager");
            throw null;
        }
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(0);
        Collections.reverse(arrayList5);
        ie0.a.d(viewPager, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "switchToTabMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewPager.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(viewPager, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "switchToTabMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view = h7Var.S;
        if (view == null) {
            kotlin.jvm.internal.o.o("divider");
            throw null;
        }
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(0);
        Collections.reverse(arrayList6);
        ie0.a.d(view, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "switchToTabMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "switchToTabMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView2 = h7Var.T;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("tvCancel");
            throw null;
        }
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(8);
        Collections.reverse(arrayList7);
        ie0.a.d(textView2, arrayList7.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "switchToTabMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textView2.setVisibility(((Integer) arrayList7.get(0)).intValue());
        ie0.a.f(textView2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "switchToTabMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        h7Var.R();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) throws Resources.NotFoundException {
        c6 c6Var;
        ViewGroup viewGroup;
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.f111964J = rootView;
        View viewFindViewById = rootView.findViewById(R.id.qgt);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.Q = (TabLayout) viewFindViewById;
        View view = this.f111964J;
        if (view == null) {
            kotlin.jvm.internal.o.o("myRoot");
            throw null;
        }
        View viewFindViewById2 = view.findViewById(R.id.f43764qh2);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.R = (ViewPager) viewFindViewById2;
        View view2 = this.f111964J;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("myRoot");
            throw null;
        }
        View viewFindViewById3 = view2.findViewById(R.id.qf6);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.S = viewFindViewById3;
        View view3 = this.f111964J;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("myRoot");
            throw null;
        }
        View viewFindViewById4 = view3.findViewById(R.id.ole);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.T = (TextView) viewFindViewById4;
        View view4 = this.f111964J;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("myRoot");
            throw null;
        }
        RelativeLayout relativeLayout = (RelativeLayout) view4.findViewById(R.id.f43030mf2);
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new y6(this));
        }
        View view5 = this.f111964J;
        if (view5 == null) {
            kotlin.jvm.internal.o.o("myRoot");
            throw null;
        }
        this.K = (EditText) view5.findViewById(R.id.f43031mf3);
        View view6 = this.f111964J;
        if (view6 == null) {
            kotlin.jvm.internal.o.o("myRoot");
            throw null;
        }
        WeImageView weImageView = (WeImageView) view6.findViewById(R.id.f43029mf0);
        this.L = weImageView;
        if (weImageView != null) {
            weImageView.setOnClickListener(this);
        }
        View view7 = this.f111964J;
        if (view7 == null) {
            kotlin.jvm.internal.o.o("myRoot");
            throw null;
        }
        this.M = (MMProcessBar) view7.findViewById(R.id.m6l);
        TextView textView = this.T;
        if (textView == null) {
            kotlin.jvm.internal.o.o("tvCancel");
            throw null;
        }
        textView.setOnClickListener(new z6(this));
        md2.k4 k4Var = md2.k4.f304092a;
        k4Var.Y2(this.K, null, 200, 100, (48 & 16) != 0, (48 & 32) != 0 ? com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2 : null, new b7(this));
        EditText editText = this.K;
        if (editText != null) {
            editText.setOnEditorActionListener(new c7(this));
        }
        EditText editText2 = this.K;
        if (editText2 != null) {
            editText2.setOnFocusChangeListener(new d7(this));
        }
        View view8 = this.f111964J;
        if (view8 == null) {
            kotlin.jvm.internal.o.o("myRoot");
            throw null;
        }
        View viewFindViewById5 = view8.findViewById(R.id.fd8);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        e7 e7Var = new e7(this);
        k72.m mVar = this.I;
        c6 c6Var2 = new c6((ViewGroup) viewFindViewById5, mVar, null, e7Var);
        this.P = c6Var2;
        WxRecyclerView wxRecyclerView = c6Var2.f111411e;
        this.N = wxRecyclerView;
        od2.y yVar = mVar.f286822n;
        if (wxRecyclerView != null) {
            wxRecyclerView.setAdapter(yVar);
            wxRecyclerView.setLayoutManager(new LinearLayoutManager(wxRecyclerView.getContext()));
        }
        if (!k4Var.Z1(this.f111497e) && (c6Var = this.P) != null && (viewGroup = c6Var.f111407a) != null) {
            View view9 = this.f111964J;
            if (view9 == null) {
                kotlin.jvm.internal.o.o("myRoot");
                throw null;
            }
            viewGroup.setPadding(0, 0, 0, com.tencent.mm.ui.nk.c(view9.getContext()));
        }
        Context context = this.f111497e;
        k72.m mVar2 = this.I;
        j47 j47Var = j47.emFinderLiveGetMusicTabListType_FinderMusic;
        p62.u1 u1Var = new p62.u1(context, null, 0, mVar2, j47Var, 6, null);
        Context context2 = this.f111497e;
        k72.m mVar3 = this.I;
        j47 j47Var2 = j47.emFinderLiveGetMusicTabListType_Like;
        p62.u1 u1Var2 = new p62.u1(context2, null, 0, mVar3, j47Var2, 6, null);
        Context context3 = this.f111497e;
        k72.m mVar4 = this.I;
        j47 j47Var3 = j47.emFinderLiveGetMusicTabListType_Recommend;
        this.X = ph5.c0.i(u1Var, u1Var2, new p62.u1(context3, null, 0, mVar4, j47Var3, 6, null));
        mVar.O3(j47Var, null);
        mVar.O3(j47Var3, null);
        mVar.O3(j47Var2, null);
        ViewPager viewPager = this.R;
        if (viewPager == null) {
            kotlin.jvm.internal.o.o("viewPager");
            throw null;
        }
        viewPager.setAdapter(new p62.r1(this.X));
        ViewPager viewPager2 = this.R;
        if (viewPager2 == null) {
            kotlin.jvm.internal.o.o("viewPager");
            throw null;
        }
        viewPager2.setOffscreenPageLimit(this.X.size() - 1);
        TabLayout tabLayout = this.Q;
        if (tabLayout == null) {
            kotlin.jvm.internal.o.o("tabLayout");
            throw null;
        }
        ViewPager viewPager3 = this.R;
        if (viewPager3 == null) {
            kotlin.jvm.internal.o.o("viewPager");
            throw null;
        }
        tabLayout.setupWithViewPager(viewPager3);
        ViewPager viewPager4 = this.R;
        if (viewPager4 == null) {
            kotlin.jvm.internal.o.o("viewPager");
            throw null;
        }
        viewPager4.addOnPageChangeListener(new g7(this));
        View view10 = this.f111964J;
        if (view10 == null) {
            kotlin.jvm.internal.o.o("myRoot");
            throw null;
        }
        WeakHashMap weakHashMap = g4.o1.f235921a;
        if (!g4.a1.c(view10) || view10.isLayoutRequested()) {
            view10.addOnLayoutChangeListener(new f7(this));
        } else {
            Q(this);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public boolean D() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void E() {
        super.E();
        S();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void F() {
        super.F();
        S();
    }

    public final void R() {
        int i16 = 0;
        for (Object obj : this.X) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            WxRecyclerView musicRv = ((p62.u1) obj).getMusicRv();
            boolean z16 = true;
            int i18 = i16 == this.U ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i18));
            Collections.reverse(arrayList);
            ie0.a.d(musicRv, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "enableScrollForSelectedPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            musicRv.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(musicRv, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "enableScrollForSelectedPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (i16 != this.U) {
                z16 = false;
            }
            musicRv.setNestedScrollingEnabled(z16);
            i16 = i17;
        }
    }

    public final void S() {
        T(this.K);
        EditText editText = this.K;
        if (editText != null) {
            editText.setText("");
        }
        c6 c6Var = this.P;
        TextView textView = c6Var != null ? c6Var.f111412f : null;
        if (textView != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(textView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(textView, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        k72.m mVar = this.I;
        mVar.getClass();
        d72.b.M3(mVar, aj0.b.E2, null, 2, null);
        mVar.N3();
        kotlinx.coroutines.q2 q2Var = this.V;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
    }

    public final void T(EditText editText) {
        Context context;
        InputMethodManager inputMethodManager = (InputMethodManager) ((editText == null || (context = editText.getContext()) == null) ? null : context.getSystemService("input_method"));
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(editText != null ? editText.getWindowToken() : null, 0);
        }
    }

    public final void U(int i16) throws JSONException {
        boolean zX = qb2.nc.f334681a.x();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", 1);
        jSONObject.put("tab_type", ((p62.u1) this.X.get(i16)).getType().f402084d);
        if (zX) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.L6((pp2.qa) mVarC, yc2.i4.J1, jSONObject.toString(), null, 4, null);
        } else {
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            yc2.a1 a1Var = yc2.a1.f433727e;
            pp2.qa.wf((pp2.qa) mVarC2, 48L, jSONObject.toString(), null, 4, null);
        }
    }

    public final void V(boolean z16) {
        MMProcessBar mMProcessBar = this.M;
        if (mMProcessBar != null) {
            int i16 = z16 ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(mMProcessBar, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "toggleSearchLoading", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            mMProcessBar.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(mMProcessBar, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "toggleSearchLoading", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        WxRecyclerView wxRecyclerView = this.N;
        if (wxRecyclerView != null) {
            int i17 = z16 ^ true ? 0 : 8;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(i17));
            Collections.reverse(arrayList2);
            ie0.a.d(wxRecyclerView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "toggleSearchLoading", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            wxRecyclerView.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(wxRecyclerView, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "toggleSearchLoading", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        c6 c6Var = this.P;
        TextView textView = c6Var != null ? c6Var.f111412f : null;
        if (textView == null) {
            return;
        }
        int i18 = z16 ^ true ? 0 : 8;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(Integer.valueOf(i18));
        Collections.reverse(arrayList3);
        ie0.a.d(textView, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "toggleSearchLoading", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textView.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(textView, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "toggleSearchLoading", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01b8 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void W(java.util.List r12, wq4.j47 r13, boolean r14) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 441
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.h7.W(java.util.List, wq4.j47, boolean):void");
    }

    @Override // com.tencent.mm.ui.widget.dialog.d2
    public void b() {
        T(this.K);
        EditText editText = this.K;
        if (editText != null) {
            editText.setText("");
        }
        k72.m mVar = this.I;
        mVar.getClass();
        d72.b.M3(mVar, aj0.b.E2, null, 2, null);
        mVar.N3();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.dht;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        EditText editText;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.f43029mf0 && (editText = this.K) != null) {
            editText.setText("");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int w() {
        return 0;
    }
}
