package com.tencent.mm.plugin.finder.search;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedContactChangeEvent;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.plugin.finder.viewmodel.component.j70;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.search.FTSEditTextView;
import com.tencent.mm.ui.search.FTSSearchView;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.TouchableLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import org.json.JSONException;
import pp2.qa;
import wq4.dm2;
import wq4.ox0;
import wq4.wl2;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\r\u000eB\u0007\u00a2\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/plugin/finder/search/FinderContactSearchUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Lq35/v;", "Lq35/m;", "Landroid/view/View;", "view", "Loh5/f0;", "onClickBackBtn", "onClickCancelBtn", "onClickClearTextBtn", "onContactItemLongClick", "<init>", "()V", "com/tencent/mm/plugin/finder/search/q", "com/tencent/mm/plugin/finder/search/r", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderContactSearchUI extends MMFinderUI implements q35.v, q35.m {
    public boolean B;
    public boolean C;
    public RefreshLoadMoreLayout E;
    public RecyclerView F;
    public TextView G;
    public View H;

    /* renamed from: J, reason: collision with root package name */
    public j4 f118073J;
    public t4 K;
    public zo.p0 M;
    public final FinderContactSearchUI$contactChangelistener$1 N;
    public final z P;

    /* renamed from: r, reason: collision with root package name */
    public FTSSearchView f118075r;

    /* renamed from: t, reason: collision with root package name */
    public int f118077t;

    /* renamed from: u, reason: collision with root package name */
    public int f118078u;

    /* renamed from: v, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f118079v;

    /* renamed from: x, reason: collision with root package name */
    public int f118081x;

    /* renamed from: z, reason: collision with root package name */
    public int f118083z;

    /* renamed from: q, reason: collision with root package name */
    public final String f118074q = "Finder.FinderContactSearchUI";

    /* renamed from: s, reason: collision with root package name */
    public String f118076s = "";

    /* renamed from: w, reason: collision with root package name */
    public final ArrayList f118080w = new ArrayList();

    /* renamed from: y, reason: collision with root package name */
    public String f118082y = "";
    public boolean A = true;
    public final HashMap D = new HashMap();
    public int I = 1;
    public final h42.c L = new h42.c("EventDispatcher");

    /* JADX WARN: Type inference failed for: r1v3, types: [com.tencent.mm.plugin.finder.search.FinderContactSearchUI$contactChangelistener$1] */
    public FinderContactSearchUI() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.N = new IListener<FeedContactChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.search.FinderContactSearchUI$contactChangelistener$1
            {
                this.__eventId = 797560056;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedContactChangeEvent event = (FeedContactChangeEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                ah0.v.T(0L, new s(event, this.f118084d));
                return false;
            }
        };
        this.P = new z();
    }

    public static void T6(FinderContactSearchUI finderContactSearchUI, String str, int i16, int i17, int i18, Object obj) {
        int i19 = (i18 & 4) != 0 ? 1 : i17;
        int i26 = finderContactSearchUI.I;
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        fk2.f3 f3Var = (fk2.f3) mVarC;
        String str2 = finderContactSearchUI.f118082y;
        String str3 = finderContactSearchUI.f118076s;
        String str4 = ((fk2.f3) bv4.n0.c(fk2.f3.class)).f230313d;
        jz jzVar = (jz) d05.z.f207384a.a(finderContactSearchUI).a(jz.class);
        int i27 = i19;
        fk2.f3.mc(f3Var, str2, str3, 1, 1, str, i16, 2, 1, str4, 1, i26, jzVar != null ? jzVar.J3() : null, null, 0, 12288, null);
        if (str != null) {
            HashMap map = finderContactSearchUI.D;
            if (map.containsKey(str)) {
                return;
            }
            e0 e0Var = new e0();
            e0Var.f118228b = str;
            e0Var.f118227a = i16;
            e0Var.f118229c = i27;
            e0Var.f118230d = System.currentTimeMillis();
            map.put(str, e0Var);
            if (map.size() % 30 == 0 && !x8.K0(finderContactSearchUI.f118082y) && (!map.isEmpty())) {
                fk2.k3.f230412a.a(finderContactSearchUI.f118082y, finderContactSearchUI.f118076s, 0, map, 2);
            }
        }
    }

    @Override // q35.m
    public boolean G0() {
        String string;
        hideVKB();
        FTSSearchView fTSSearchView = this.f118075r;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        String totalQuery = fTSSearchView.getFtsEditText().getTotalQuery();
        if (totalQuery == null || (string = wk5.n0.q0(totalQuery).toString()) == null) {
            string = "";
        }
        if (x8.K0(string)) {
            return true;
        }
        this.I = 1;
        V6(string);
        j4 j4Var = this.f118073J;
        if (j4Var != null) {
            j4Var.c(string);
        }
        t4 t4Var = this.K;
        if (t4Var == null) {
            kotlin.jvm.internal.o.o("searchSuggestionManager");
            throw null;
        }
        t4Var.b();
        ql3.f.INSTANCE.idkeyStat(1265L, 9L, 1L, false);
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 6;
    }

    @Override // q35.m
    public void R1(boolean z16) {
        if (z16) {
            String str = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya() + ",1";
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSearchReportLogic", "report19184 " + str, null);
            ql3.f.INSTANCE.kvStat(19184, str);
        }
    }

    public final void U6(int i16, int i17, dm2 dm2Var) {
        ArrayList arrayList = this.f118080w;
        int size = arrayList.size();
        int size2 = arrayList.size();
        if (i16 == 0 && i17 == 0 && dm2Var != null) {
            ql3.f.INSTANCE.idkeyStat(1265L, 10L, 1L, false);
            LinkedList list = dm2Var.getList(1);
            kotlin.jvm.internal.o.f(list, "getInfoList(...)");
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(Boolean.valueOf(arrayList.add((wl2) it.next())));
            }
            this.f118077t = dm2Var.getInteger(2);
            this.f118078u = dm2Var.getInteger(3);
            this.f118079v = dm2Var.getByteString(5);
            int size3 = arrayList.size();
            com.tencent.mm.sdk.platformtools.m2.j(this.f118074q, "onSceneEnd " + dm2Var.getInteger(2) + ' ' + dm2Var.getInteger(3) + ' ' + arrayList.size(), null);
            String str = this.f118076s;
            boolean zIsEmpty = dm2Var.getList(1).isEmpty();
            int i18 = this.I;
            int i19 = zIsEmpty ? 1 : 2;
            fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
            String str2 = ((fk2.f3) bv4.n0.c(fk2.f3.class)).f230313d;
            String str3 = this.f118082y;
            AppCompatActivity context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
            f3Var.ic(1, str2, str3, str, 2, i18, 2, i19, 1, jzVar != null ? jzVar.J3() : null);
            size2 = size3;
        } else {
            ql3.f.INSTANCE.idkeyStat(1265L, 11L, 1L, false);
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.E;
        if (refreshLoadMoreLayout == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout.N(0);
        if (size2 == 0) {
            View view = this.H;
            if (view == null) {
                kotlin.jvm.internal.o.o("loadingView");
                throw null;
            }
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/finder/search/FinderContactSearchUI", "onCgiBack", "(IILcom/tencent/mm/protocal/protobuf/FinderSearchResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/search/FinderContactSearchUI", "onCgiBack", "(IILcom/tencent/mm/protocal/protobuf/FinderSearchResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = this.G;
            if (textView == null) {
                kotlin.jvm.internal.o.o("noResultView");
                throw null;
            }
            textView.setVisibility(0);
            RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.E;
            if (refreshLoadMoreLayout2 == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout2.setVisibility(8);
        } else {
            View view2 = this.H;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("loadingView");
                throw null;
            }
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/search/FinderContactSearchUI", "onCgiBack", "(IILcom/tencent/mm/protocal/protobuf/FinderSearchResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/search/FinderContactSearchUI", "onCgiBack", "(IILcom/tencent/mm/protocal/protobuf/FinderSearchResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView2 = this.G;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("noResultView");
                throw null;
            }
            textView2.setVisibility(8);
            RefreshLoadMoreLayout refreshLoadMoreLayout3 = this.E;
            if (refreshLoadMoreLayout3 == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout3.setVisibility(0);
        }
        if (size == 0) {
            RecyclerView recyclerView = this.F;
            if (recyclerView == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (size < size2) {
            RecyclerView recyclerView2 = this.F;
            if (recyclerView2 == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            androidx.recyclerview.widget.c2 adapter2 = recyclerView2.getAdapter();
            if (adapter2 != null) {
                adapter2.notifyItemRangeInserted(size, size2 - size);
            }
        }
    }

    public final void V6(String str) {
        this.f118076s = str;
        this.f118077t = 0;
        this.f118078u = 0;
        this.f118079v = null;
        this.f118080w.clear();
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        this.f118082y = string;
        zo.p0 p0Var = this.M;
        if (p0Var != null) {
            p0Var.e();
        }
        zo.p0 p0Var2 = new zo.p0(str, this.f118077t, this.f118082y, this.f118079v, this.f118083z, null, null, null, null, null, false, 0, 4064, null);
        this.M = p0Var2;
        ah0.v.S(p0Var2.j(), new d0(this)).m(this);
        View view = this.H;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/FinderContactSearchUI", "startSearch", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/search/FinderContactSearchUI", "startSearch", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = this.G;
        if (textView == null) {
            kotlin.jvm.internal.o.o("noResultView");
            throw null;
        }
        textView.setVisibility(8);
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.E;
        if (refreshLoadMoreLayout == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout.setVisibility(8);
        RecyclerView recyclerView = this.F;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(recyclerView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/search/FinderContactSearchUI", "startSearch", "(Ljava/lang/String;)V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView.Z0(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/search/FinderContactSearchUI", "startSearch", "(Ljava/lang/String;)V", "Undefined", "scrollToPosition", "(I)V");
    }

    @Override // q35.m
    public void X4(int i16, q35.w wVar) {
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return this.C ? R.layout.afl : R.layout.afk;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.o1.a(j70.class);
    }

    @Override // q35.v
    public void onClickBackBtn(View view) {
        hideVKB();
        finish();
    }

    public void onClickCancelBtn(View view) {
        hideVKB();
        finish();
    }

    @Override // q35.m
    public void onClickClearTextBtn(View view) {
        FTSSearchView fTSSearchView = this.f118075r;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView.getFtsEditText().m();
        showVKB();
    }

    public final void onContactItemLongClick(View view) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(view, "view");
        if (this.f118083z == 8) {
            o55.r rVar = new o55.r(getContext());
            RecyclerView recyclerView = this.F;
            if (recyclerView == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            int iT0 = recyclerView.t0(view);
            kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
            f0Var.f292775d = 1;
            a0 a0Var = new a0(f0Var);
            c0 c0Var = new c0(iT0, this);
            int i16 = TouchableLayout.f200170d;
            rVar.g(view, iT0, 0L, a0Var, c0Var, TouchableLayout.f200170d, TouchableLayout.f200171e);
            rVar.m();
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        boolean booleanExtra = getIntent().getBooleanExtra("is_force_night_mode", false);
        this.C = booleanExtra;
        if (booleanExtra) {
            getController().q0(getContext().getResources().getColor(R.color.f35353u));
            setBackGroundColorResource(R.color.f35353u);
        }
        FTSSearchView fTSSearchView = new FTSSearchView((Context) this, false, this.C);
        this.f118075r = fTSSearchView;
        fTSSearchView.setSearchViewListener(this);
        FTSSearchView fTSSearchView2 = this.f118075r;
        if (fTSSearchView2 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView2.getFtsEditText().setHint(getString(R.string.f46521y8));
        FTSSearchView fTSSearchView3 = this.f118075r;
        if (fTSSearchView3 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView3.getFtsEditText().setFtsEditTextListener(this);
        FTSSearchView fTSSearchView4 = this.f118075r;
        if (fTSSearchView4 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView4.getFtsEditText().setCanDeleteTag(false);
        FTSSearchView fTSSearchView5 = this.f118075r;
        if (fTSSearchView5 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView5.getFtsEditText().g();
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        kotlin.jvm.internal.o.d(supportActionBar);
        FTSSearchView fTSSearchView6 = this.f118075r;
        if (fTSSearchView6 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        supportActionBar.y(fTSSearchView6);
        this.f118083z = getIntent().getIntExtra("request_type", 2);
        this.B = getIntent().getBooleanExtra("from_at_contact", false);
        this.A = getIntent().getBooleanExtra("need_history", true);
        ox0 ox0Var = k4.f118309c;
        if (ox0Var != null) {
            k4.f118309c = null;
            String string = ox0Var.getString(6);
            if (string == null) {
                string = "";
            }
            this.f118082y = string;
            String string2 = ox0Var.getString(0);
            this.f118076s = string2 != null ? string2 : "";
            this.f118077t = ox0Var.getInteger(1);
            this.f118078u = ox0Var.getInteger(2);
            this.f118079v = ox0Var.getByteString(4);
            this.f118081x = ox0Var.getInteger(5);
            LinkedList list = ox0Var.getList(7);
            kotlin.jvm.internal.o.f(list, "getContactList(...)");
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Boolean.valueOf(this.f118080w.add((wl2) it.next())));
            }
        } else {
            String string3 = UUID.randomUUID().toString();
            kotlin.jvm.internal.o.f(string3, "toString(...)");
            this.f118082y = string3;
            this.f118076s = "";
            FTSSearchView fTSSearchView7 = this.f118075r;
            if (fTSSearchView7 == null) {
                kotlin.jvm.internal.o.o("searchView");
                throw null;
            }
            fTSSearchView7.getFtsEditText().m();
            FTSSearchView fTSSearchView8 = this.f118075r;
            if (fTSSearchView8 == null) {
                kotlin.jvm.internal.o.o("searchView");
                throw null;
            }
            fTSSearchView8.getFtsEditText().s();
        }
        if (this.A) {
            this.f118073J = new j4(this, false, this.C, new w(this), new x());
        } else {
            View viewFindViewById = findViewById(R.id.h0r);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/search/FinderContactSearchUI", "initData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/search/FinderContactSearchUI", "initData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (this.B) {
            setResult(0, getIntent());
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f118074q, "fromAtContact:%s", Boolean.valueOf(this.B));
        FTSSearchView fTSSearchView9 = this.f118075r;
        if (fTSSearchView9 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        FTSEditTextView ftsEditText = fTSSearchView9.getFtsEditText();
        kotlin.jvm.internal.o.f(ftsEditText, "getFtsEditText(...)");
        this.K = new t4(this, ftsEditText, 0, 2, false, this.C, new y(this));
        View viewFindViewById2 = getContext().findViewById(R.id.m6e);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) viewFindViewById2;
        this.E = refreshLoadMoreLayout;
        this.F = refreshLoadMoreLayout.getRecyclerView();
        View viewFindViewById3 = getContext().findViewById(R.id.kcj);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.G = (TextView) viewFindViewById3;
        View viewFindViewById4 = getContext().findViewById(R.id.im7);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.H = viewFindViewById4;
        if (this.C) {
            View viewFindViewById5 = getContext().findViewById(R.id.j8y);
            kotlin.jvm.internal.o.e(viewFindViewById5, "null cannot be cast to non-null type android.view.View");
            RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.E;
            if (refreshLoadMoreLayout2 == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout2.setBackgroundColor(getContext().getResources().getColor(R.color.f35353u));
            viewFindViewById5.setBackgroundColor(getContext().getResources().getColor(R.color.f35353u));
        }
        FinderLinearLayoutManager finderLinearLayoutManager = new FinderLinearLayoutManager(this);
        RecyclerView recyclerView = this.F;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView.setLayoutManager(finderLinearLayoutManager);
        RecyclerView recyclerView2 = this.F;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView2.setAdapter(new q(this, this.C));
        RecyclerView recyclerView3 = this.F;
        if (recyclerView3 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView3.setHasFixedSize(true);
        RecyclerView recyclerView4 = this.F;
        if (recyclerView4 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView4.setItemViewCacheSize(5);
        RecyclerView recyclerView5 = this.F;
        if (recyclerView5 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView5.setOnTouchListener(new t(this));
        RefreshLoadMoreLayout refreshLoadMoreLayout3 = this.E;
        if (refreshLoadMoreLayout3 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout3.setEnablePullDownHeader(false);
        RefreshLoadMoreLayout refreshLoadMoreLayout4 = this.E;
        if (refreshLoadMoreLayout4 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        View viewInflate = ad.b(getContext()).inflate(this.C ? R.layout.bsc : R.layout.bs5, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        refreshLoadMoreLayout4.setLoadMoreFooter(viewInflate);
        RefreshLoadMoreLayout refreshLoadMoreLayout5 = this.E;
        if (refreshLoadMoreLayout5 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout5.setActionCallback(new v(this));
        String str = this.f118076s;
        if (str != null) {
            t4 t4Var = this.K;
            if (t4Var == null) {
                kotlin.jvm.internal.o.o("searchSuggestionManager");
                throw null;
            }
            t4Var.f118440l = str;
            FTSSearchView fTSSearchView10 = this.f118075r;
            if (fTSSearchView10 == null) {
                kotlin.jvm.internal.o.o("searchView");
                throw null;
            }
            fTSSearchView10.getFtsEditText().n(str, null);
        }
        RecyclerView recyclerView6 = this.F;
        if (recyclerView6 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        androidx.recyclerview.widget.c2 adapter = recyclerView6.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        RecyclerView recyclerView7 = this.F;
        if (recyclerView7 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        int i16 = this.f118081x;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(Integer.valueOf(i16));
        Collections.reverse(arrayList3);
        ie0.a.d(recyclerView7, arrayList3.toArray(), "com/tencent/mm/plugin/finder/search/FinderContactSearchUI", "initContentView", "()V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView7.Z0(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(recyclerView7, "com/tencent/mm/plugin/finder/search/FinderContactSearchUI", "initContentView", "()V", "Undefined", "scrollToPosition", "(I)V");
        this.L.a(new r(this));
        alive();
        RecyclerView recyclerView8 = this.F;
        if (recyclerView8 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView8.f(this.P);
        if (this.C) {
            ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderContactSearchUI_Live)).sd(this, qq1.a.FinderLive);
        } else {
            ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderContactSearchUI_Finder)).sd(this, qq1.a.Finder);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        dead();
        j4 j4Var = this.f118073J;
        if (j4Var != null) {
            j4Var.a();
        }
        this.L.c();
        RecyclerView recyclerView = this.F;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView.U0(this.P);
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() throws JSONException {
        super.onPause();
        bv4.m mVarC = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        RecyclerView recyclerView = this.F;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        yc2.u1 u1Var = yc2.u1.f434585e;
        yc2.m1 m1Var = yc2.m1.f434097d;
        qa.K3(qaVar, recyclerView, u1Var, "temp_3", yc2.w.f434644f, 0, 0L, 0, 112, null);
        if (this.K != null) {
            return;
        }
        kotlin.jvm.internal.o.o("searchSuggestionManager");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        bv4.m mVarC = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        RecyclerView recyclerView = this.F;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        yc2.u1 u1Var = yc2.u1.f434585e;
        yc2.m1 m1Var = yc2.m1.f434097d;
        qa.K3(qaVar, recyclerView, u1Var, "temp_3", yc2.w.f434643e, 0, 0L, 0, 112, null);
        if (this.K != null) {
            return;
        }
        kotlin.jvm.internal.o.o("searchSuggestionManager");
        throw null;
    }

    @Override // q35.l
    public void p2(String str, String str2, List list, q35.n nVar) {
        String string;
        if (str == null || (string = wk5.n0.q0(str).toString()) == null) {
            string = "";
        }
        if (x8.K0(string)) {
            View view = this.H;
            if (view == null) {
                kotlin.jvm.internal.o.o("loadingView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/FinderContactSearchUI", "onEditTextChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/tencent/mm/ui/search/FTSEditTextView$TextChangeStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/search/FinderContactSearchUI", "onEditTextChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/tencent/mm/ui/search/FTSEditTextView$TextChangeStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = this.G;
            if (textView == null) {
                kotlin.jvm.internal.o.o("noResultView");
                throw null;
            }
            textView.setVisibility(8);
            RefreshLoadMoreLayout refreshLoadMoreLayout = this.E;
            if (refreshLoadMoreLayout == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout.setVisibility(8);
        }
        j4 j4Var = this.f118073J;
        if (j4Var != null) {
            j4Var.b(string);
        }
    }
}
