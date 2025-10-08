package com.tencent.mm.ui.contact;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.HeaderViewListAdapter;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.masssend.ui.MassSendSelectContactUI;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.pluginsdk.ui.MultiSelectContactView;
import com.tencent.mm.ui.base.AlphabetScrollBar;
import com.tencent.mm.ui.base.MMTagPanel;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

@rg0.a2
@Deprecated
/* loaded from: classes7.dex */
public abstract class MMBaseSelectContactUI extends MMSecDataActivity implements com.tencent.mm.pluginsdk.ui.h2, AdapterView.OnItemClickListener, tw4.o9, com.tencent.mm.ui.tools.j7, com.tencent.mm.pluginsdk.ui.i2, k4, com.tencent.mm.pluginsdk.ui.g2 {
    public static final /* synthetic */ int C = 0;
    public int B;

    /* renamed from: e */
    public ListView f193522e;

    /* renamed from: f */
    public AlphabetScrollBar f193523f;

    /* renamed from: g */
    public z4 f193524g;

    /* renamed from: h */
    public n4 f193525h;

    /* renamed from: i */
    public MultiSelectContactView f193526i;

    /* renamed from: m */
    public com.tencent.mm.ui.tools.k7 f193527m;

    /* renamed from: n */
    public View f193528n;

    /* renamed from: o */
    public View f193529o;

    /* renamed from: p */
    public tw4.d5 f193530p;

    /* renamed from: q */
    public View f193531q;

    /* renamed from: r */
    public View f193532r;

    /* renamed from: s */
    public View f193533s;

    /* renamed from: t */
    public View f193534t;

    /* renamed from: u */
    public TextView f193535u;

    /* renamed from: v */
    public TextView f193536v;

    /* renamed from: w */
    public LabelContainerView f193537w;

    /* renamed from: x */
    public MMTagPanel f193538x;

    /* renamed from: y */
    public boolean f193539y = true;

    /* renamed from: z */
    public List f193540z = new ArrayList();
    public final HashSet A = new HashSet();

    public static void M6(MMBaseSelectContactUI mMBaseSelectContactUI) {
        TextView textView;
        mMBaseSelectContactUI.j7();
        View view = mMBaseSelectContactUI.f193534t;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/contact/MMBaseSelectContactUI", "setNoResultStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/contact/MMBaseSelectContactUI", "setNoResultStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (com.tencent.mm.sdk.platformtools.x8.K0(mMBaseSelectContactUI.T6())) {
            return;
        }
        TextView textView2 = mMBaseSelectContactUI.f193535u;
        if (textView2 != null) {
            ((d90.j1) bv4.n0.c(d90.j1.class)).getClass();
            String string = mMBaseSelectContactUI.getString(R.string.icq);
            String string2 = mMBaseSelectContactUI.getString(R.string.icp);
            String strT6 = mMBaseSelectContactUI.T6();
            textView2.setText(es2.q.e(string, string2, fs2.i.e(strT6, strT6, false, false)).f233078a);
            String stringExtra = mMBaseSelectContactUI.getIntent().getStringExtra("no_result_tip");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra) && (textView = mMBaseSelectContactUI.f193536v) != null) {
                textView.setVisibility(0);
                mMBaseSelectContactUI.f193536v.setText(stringExtra);
            }
        }
        TextView textView3 = mMBaseSelectContactUI.f193535u;
        textView3.announceForAccessibility(textView3.getText().toString());
        mMBaseSelectContactUI.f193522e.setVisibility(4);
    }

    public void j7() {
        AlphabetScrollBar alphabetScrollBar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMBaseSelectContactUI", "setInitStatus", null);
        i7(this.f193522e, 0);
        z4 z4Var = this.f193524g;
        if (z4Var != null) {
            this.f193522e.setAdapter((ListAdapter) z4Var);
            this.f193524g.notifyDataSetChanged();
        } else {
            if (z4Var == null) {
                this.f193524g = Q6();
            }
            this.f193522e.setAdapter((ListAdapter) this.f193524g);
        }
        if (d7() && (alphabetScrollBar = this.f193523f) != null) {
            alphabetScrollBar.setVisibility(0);
        }
        View view = this.f193534t;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/contact/MMBaseSelectContactUI", "setInitStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/contact/MMBaseSelectContactUI", "setInitStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f193522e.setVisibility(0);
    }

    @Override // com.tencent.mm.pluginsdk.ui.i2
    public void F3(boolean z16) {
        if (e7()) {
            m7();
        }
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void I0() {
    }

    public void I3(int i16, String str) {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void J1() {
        View view = this.f193529o;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/contact/MMBaseSelectContactUI", "onClickClearText", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/contact/MMBaseSelectContactUI", "onClickClearText", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // com.tencent.mm.ui.contact.k4
    public ListView M3() {
        return this.f193522e;
    }

    public void N6() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void O5() {
    }

    public void O6() {
        com.tencent.mm.ui.tools.k7 k7Var = this.f193527m;
        if (k7Var != null) {
            com.tencent.mm.ui.tools.v2 v2Var = k7Var.f197215h;
            if (v2Var != null ? v2Var.a() : false) {
                this.f193527m.a();
                return;
            }
            return;
        }
        MultiSelectContactView multiSelectContactView = this.f193526i;
        if (multiSelectContactView == null || !multiSelectContactView.hasFocus()) {
            return;
        }
        this.f193526i.clearFocus();
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void P4(String str) {
        com.tencent.mm.ui.tools.v2 v2Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMBaseSelectContactUI", "onSearchChange: searchText=%s", str);
        if (e7()) {
            com.tencent.mm.ui.tools.k7 k7Var = this.f193527m;
            if (k7Var != null && (v2Var = k7Var.f197215h) != null) {
                v2Var.c();
            }
            m7();
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            this.f193525h.s(str, U6(), f7());
            return;
        }
        this.f193525h.r();
        this.f193525h.notifyDataSetChanged();
        j7();
    }

    public String P5(com.tencent.mm.ui.contact.item.d dVar) {
        return null;
    }

    public void P6() {
        com.tencent.mm.ui.tools.v2 v2Var;
        com.tencent.mm.ui.tools.k7 k7Var = this.f193527m;
        if (k7Var != null && !com.tencent.mm.sdk.platformtools.x8.K0(k7Var.g()) && (v2Var = this.f193527m.f197215h) != null) {
            v2Var.f(true);
        }
        MultiSelectContactView multiSelectContactView = this.f193526i;
        if (multiSelectContactView == null || com.tencent.mm.sdk.platformtools.x8.K0(multiSelectContactView.getSearchContent())) {
            return;
        }
        this.f193526i.c();
    }

    @Override // tw4.o9
    public void Q0(String str) {
        int iT;
        ListAdapter adapter = this.f193522e.getAdapter();
        if (adapter instanceof HeaderViewListAdapter) {
            adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
        }
        z4 z4Var = this.f193524g;
        if (adapter != z4Var || z4Var == null) {
            n4 n4Var = this.f193525h;
            iT = adapter == n4Var ? n4Var.t(str) : 0;
        } else {
            iT = z4Var.r(str);
        }
        if (iT == 0) {
            this.f193522e.setSelection(0);
            return;
        }
        if (iT <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMBaseSelectContactUI", "Select unkown head selectPosition=%d | header=%s", Integer.valueOf(iT), str);
            return;
        }
        MultiSelectContactView multiSelectContactView = this.f193526i;
        if (multiSelectContactView == null) {
            this.f193522e.setSelection(iT);
        } else {
            this.f193522e.setSelectionFromTop(iT, multiSelectContactView.getMeasuredHeight());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMBaseSelectContactUI", "Select head selectPosition=%d | header=%s | y=%d", Integer.valueOf(iT), str, Integer.valueOf(this.f193526i.getMeasuredHeight()));
        }
    }

    public abstract z4 Q6();

    public abstract n4 R6();

    public o4 S6() {
        if (this.f193522e.getHeaderViewsCount() <= 0) {
            if (this.f193522e.getAdapter() instanceof o4) {
                return (o4) this.f193522e.getAdapter();
            }
            return null;
        }
        if (this.f193522e.getAdapter() instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) this.f193522e.getAdapter();
            if (headerViewListAdapter.getWrappedAdapter() instanceof o4) {
                return (o4) headerViewListAdapter.getWrappedAdapter();
            }
        }
        return null;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.ui.tools.j7
    public void T2() {
        j7();
        if (e7()) {
            m7();
        }
        if (c7()) {
            View view = this.f193528n;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/contact/MMBaseSelectContactUI", "onQuitSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/contact/MMBaseSelectContactUI", "onQuitSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f193532r.setBackgroundColor(getResources().getColor(R.color.BW_93));
            View view2 = this.f193529o;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/contact/MMBaseSelectContactUI", "onQuitSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/contact/MMBaseSelectContactUI", "onQuitSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = this.f193532r;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/contact/MMBaseSelectContactUI", "onQuitSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/ui/contact/MMBaseSelectContactUI", "onQuitSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f193522e.setVisibility(0);
        }
    }

    public final String T6() {
        com.tencent.mm.ui.tools.k7 k7Var = this.f193527m;
        if (k7Var != null) {
            return k7Var.g();
        }
        MultiSelectContactView multiSelectContactView = this.f193526i;
        return multiSelectContactView != null ? multiSelectContactView.getSearchContent() : "";
    }

    @Override // com.tencent.mm.pluginsdk.ui.h2
    public void U4(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMBaseSelectContactUI", "onSearchTextChange: text=%s", str);
        if (e7()) {
            m7();
        }
        if (this.f193525h != null) {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                this.f193525h.s(str, U6(), f7());
                return;
            }
            this.f193525h.r();
            this.f193525h.notifyDataSetChanged();
            j7();
        }
    }

    public int[] U6() {
        return new int[]{131072, 131075, 131081};
    }

    public String V6() {
        return "";
    }

    public float W6() {
        return -1.0f;
    }

    public abstract String X6();

    public void Y6(AdapterView adapterView, View view, int i16, long j16) {
    }

    public void Z6() {
        View view = this.f193528n;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/contact/MMBaseSelectContactUI", "hideTopSearchView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/contact/MMBaseSelectContactUI", "hideTopSearchView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f193532r.setBackgroundColor(getResources().getColor(R.color.aaw));
        }
    }

    public void a7() {
        this.B = getIntent().getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
    }

    public boolean b7() {
        return this.f193525h != null;
    }

    public abstract boolean c7();

    public abstract boolean d7();

    public boolean e7() {
        return this instanceof MassSendSelectContactUI;
    }

    public boolean f7() {
        return false;
    }

    public void g7() {
        hideVKB();
        finish();
        N6();
    }

    @Override // com.tencent.mm.ui.contact.k4
    public Activity getActivity() {
        return this;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c1d;
    }

    @Override // com.tencent.mm.ui.tools.j7
    public boolean h5(String str) {
        return false;
    }

    public void h7(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMBaseSelectContactUI", "select label=%s", str);
    }

    public void i7(ListView listView, int i16) {
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(X6());
        String strV6 = V6();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strV6)) {
            setMMSubTitle(strV6);
            if (W6() > 0.0f) {
                setMMSubTitleSize(W6());
            }
        }
        this.f193528n = findViewById(R.id.og6);
        this.f193529o = findViewById(R.id.og0);
        ListView listView = (ListView) findViewById(R.id.mil);
        this.f193522e = listView;
        listView.setVisibility(0);
        if (this.f193524g == null) {
            this.f193524g = Q6();
        }
        this.f193522e.setAdapter((ListAdapter) this.f193524g);
        this.f193525h = R6();
        this.f193531q = findViewById(R.id.mqg);
        if (b7()) {
            View viewFindViewById = findViewById(R.id.kcl);
            this.f193534t = viewFindViewById;
            viewFindViewById.setTag(R.id.nwy, Boolean.FALSE);
            this.f193535u = (TextView) findViewById(R.id.kcj);
            this.f193536v = (TextView) findViewById(R.id.kck);
            this.f193534t.setOnTouchListener(new p4(this));
            MultiSelectContactView multiSelectContactView = (MultiSelectContactView) findViewById(R.id.cek);
            this.f193526i = multiSelectContactView;
            multiSelectContactView.measure(View.MeasureSpec.makeMeasureSpec(getResources().getDisplayMetrics().widthPixels, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getResources().getDisplayMetrics().heightPixels, Integer.MIN_VALUE));
            this.f193526i.setOnSearchTextChangeListener(this);
            this.f193526i.setOnSearchTextFouceChangeListener(this);
            this.f193526i.setOnContactDeselectListener(this);
            View viewInflate = LayoutInflater.from(this).inflate(R.layout.a0c, (ViewGroup) null);
            this.f193533s = viewInflate;
            this.f193532r = viewInflate.findViewById(R.id.gxy);
            this.f193522e.addHeaderView(this.f193533s);
            if (c7()) {
                hideActionbarLine();
                MultiSelectContactView multiSelectContactView2 = this.f193526i;
                if (multiSelectContactView2 != null) {
                    multiSelectContactView2.setVisibility(8);
                }
                View view = this.f193528n;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/contact/MMBaseSelectContactUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/ui/contact/MMBaseSelectContactUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f193532r.setBackgroundColor(getResources().getColor(R.color.BW_93));
                View view2 = this.f193529o;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/contact/MMBaseSelectContactUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/ui/contact/MMBaseSelectContactUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                com.tencent.mm.ui.tools.k7 k7Var = new com.tencent.mm.ui.tools.k7(true, true);
                this.f193527m = k7Var;
                k7Var.f197216i = this;
                k7Var.f197221n = true;
                this.f193528n.setOnClickListener(new q4(this));
                this.f193529o.setOnTouchListener(new r4(this));
                addSearchMenu(true, this.f193527m);
            } else {
                View view3 = this.f193528n;
                if (view3 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/contact/MMBaseSelectContactUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/ui/contact/MMBaseSelectContactUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    this.f193532r.setBackgroundColor(getResources().getColor(R.color.aaw));
                }
                View view4 = this.f193529o;
                if (view4 != null) {
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList4.add(8);
                    Collections.reverse(arrayList4);
                    ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/ui/contact/MMBaseSelectContactUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(view4, "com/tencent/mm/ui/contact/MMBaseSelectContactUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                this.f193526i.setVisibility(0);
            }
        }
        i7(this.f193522e, 0);
        setBackBtn(new s4(this));
        n4 n4Var = this.f193525h;
        if (n4Var != null) {
            n4Var.u(new t4(this));
        }
        this.f193522e.setOnScrollListener(new u4(this));
        this.f193522e.setOnItemClickListener(this);
        if (d7()) {
            AlphabetScrollBar alphabetScrollBar = (AlphabetScrollBar) findViewById(R.id.mio);
            this.f193523f = alphabetScrollBar;
            alphabetScrollBar.setVisibility(0);
            this.f193523f.setOnScrollBarTouchListener(this);
        }
        if (e7()) {
            LabelContainerView labelContainerView = (LabelContainerView) findViewById(R.id.mik);
            this.f193537w = labelContainerView;
            ((TextView) labelContainerView.findViewById(android.R.id.title)).setText(R.string.ies);
            MMTagPanel mMTagPanel = (MMTagPanel) this.f193537w.findViewById(R.id.cee);
            this.f193538x = mMTagPanel;
            mMTagPanel.setTagSelectedBG(R.drawable.b51);
            this.f193538x.setTagSelectedTextColorRes(R.color.a0c);
            this.f193537w.setOnLabelContainerListener(new v4(this));
            this.f193538x.setCallBack(new w4(this));
        }
    }

    public void k7() {
        MMEditText mMEditText;
        MultiSelectContactView multiSelectContactView = this.f193526i;
        if (multiSelectContactView == null || (mMEditText = multiSelectContactView.f179505t) == null) {
            return;
        }
        mMEditText.setHintTextColor(multiSelectContactView.getResources().getColor(R.color.BW_100_Alpha_0_3));
        multiSelectContactView.f179505t.setTextColor(multiSelectContactView.getResources().getColor(R.color.BW_100_Alpha_0_3));
    }

    public void l7(int i16) {
        if (this.f193532r != null) {
            int iE = i16 == 0 ? lk.e(getContext(), R.dimen.dj) : lk.e(getContext(), R.dimen.dr);
            if (this.f193532r.getHeight() != iE) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f193532r.getLayoutParams();
                layoutParams.height = iE;
                this.f193532r.setLayoutParams(layoutParams);
            }
        }
    }

    public boolean m5(com.tencent.mm.ui.contact.item.d dVar) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m7() {
        /*
            r3 = this;
            com.tencent.mm.ui.tools.k7 r0 = r3.f193527m
            r1 = 0
            if (r0 == 0) goto Le
            com.tencent.mm.ui.tools.v2 r0 = r0.f197215h
            if (r0 == 0) goto L17
            boolean r0 = r0.a()
            goto L18
        Le:
            com.tencent.mm.pluginsdk.ui.MultiSelectContactView r0 = r3.f193526i
            if (r0 == 0) goto L17
            boolean r0 = r0.hasFocus()
            goto L18
        L17:
            r0 = r1
        L18:
            r2 = 8
            if (r0 == 0) goto L44
            java.lang.String r0 = r3.T6()
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 == 0) goto L44
            java.util.List r0 = r3.f193540z
            if (r0 == 0) goto L3e
            int r0 = r0.size()
            if (r0 <= 0) goto L3e
            com.tencent.mm.ui.contact.LabelContainerView r0 = r3.f193537w
            r0.setVisibility(r1)
            com.tencent.mm.ui.base.MMTagPanel r0 = r3.f193538x
            r1 = 0
            java.util.List r2 = r3.f193540z
            r0.r(r1, r2)
            goto L4b
        L3e:
            com.tencent.mm.ui.contact.LabelContainerView r0 = r3.f193537w
            r0.setVisibility(r2)
            goto L4b
        L44:
            com.tencent.mm.ui.contact.LabelContainerView r0 = r3.f193537w
            if (r0 == 0) goto L4b
            r0.setVisibility(r2)
        L4b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.contact.MMBaseSelectContactUI.m7():void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMBaseSelectContactUI", "onCreate!", null);
        a7();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMBaseSelectContactUI", "initData done!", null);
        initView();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMBaseSelectContactUI", "initView done!", null);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        AlphabetScrollBar alphabetScrollBar = this.f193523f;
        if (alphabetScrollBar != null) {
            alphabetScrollBar.f186118q = null;
        }
        z4 z4Var = this.f193524g;
        if (z4Var != null) {
            z4Var.k();
        }
        n4 n4Var = this.f193525h;
        if (n4Var != null) {
            n4Var.k();
        }
        tw4.d5 d5Var = this.f193530p;
        if (d5Var != null) {
            d5Var.dismiss();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x00fa  */
    @Override // android.widget.AdapterView.OnItemClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onItemClick(android.widget.AdapterView r17, android.view.View r18, int r19, long r20) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.contact.MMBaseSelectContactUI.onItemClick(android.widget.AdapterView, android.view.View, int, long):void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4) {
            g7();
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        tw4.d5 d5Var = this.f193530p;
        if (d5Var != null) {
            d5Var.dismiss();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (e7() && this.f193539y) {
            this.f193539y = false;
            ((rd5.t0) rd5.t0.f344539d).g(new y4(this));
        }
    }

    public boolean t4(com.tencent.mm.ui.contact.item.d dVar) {
        return false;
    }
}
