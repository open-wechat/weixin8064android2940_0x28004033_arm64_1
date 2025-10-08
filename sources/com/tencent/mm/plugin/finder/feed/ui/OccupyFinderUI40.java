package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import com.tencent.mm.ui.search.FTSSearchView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI40;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "Lq35/v;", "Lq35/m;", "Landroid/view/View;", "view", "Loh5/f0;", "onClickBackBtn", "onClickClearTextBtn", "onClickCancelBtn", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class OccupyFinderUI40 extends MMLiveFinderUI implements q35.v, q35.m {
    public static final /* synthetic */ int D = 0;
    public final od2.k8 A;
    public com.tencent.mm.ui.tools.z3 B;
    public boolean C;

    /* renamed from: s */
    public final String f103890s = "Finder_Sensitive_Word_Search_UI";

    /* renamed from: t */
    public final oh5.g f103891t = oh5.h.a(new ao(this));

    /* renamed from: u */
    public final oh5.g f103892u = oh5.h.a(new yn(this));

    /* renamed from: v */
    public final oh5.g f103893v = oh5.h.a(new vn(this));

    /* renamed from: w */
    public final oh5.g f103894w = oh5.h.a(new un(this));

    /* renamed from: x */
    public LinkedList f103895x = new LinkedList();

    /* renamed from: y */
    public String f103896y = "";

    /* renamed from: z */
    public FTSSearchView f103897z;

    public OccupyFinderUI40() {
        od2.k8 k8Var = new od2.k8(this);
        k8Var.f318341g = new qn(this);
        this.A = k8Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.LinkedList] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.ArrayList] */
    public static final void U6(OccupyFinderUI40 occupyFinderUI40, LinkedList linkedList) {
        ?? linkedList2;
        if (!wk5.n0.K(occupyFinderUI40.f103896y)) {
            linkedList2 = new ArrayList();
            for (Object obj : linkedList) {
                if (wk5.n0.A((String) obj, occupyFinderUI40.f103896y, false, 2, null)) {
                    linkedList2.add(obj);
                }
            }
        } else {
            linkedList2 = new LinkedList();
        }
        if (linkedList2.isEmpty()) {
            View viewW6 = occupyFinderUI40.W6();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewW6, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI40", "updateList", "(Ljava/util/LinkedList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewW6.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewW6, "com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI40", "updateList", "(Ljava/util/LinkedList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewW62 = occupyFinderUI40.W6();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewW62, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI40", "updateList", "(Ljava/util/LinkedList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewW62.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewW62, "com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI40", "updateList", "(Ljava/util/LinkedList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        od2.k8 k8Var = occupyFinderUI40.A;
        k8Var.getClass();
        ArrayList arrayList3 = (ArrayList) k8Var.f318339e;
        arrayList3.clear();
        arrayList3.addAll(linkedList2);
        k8Var.notifyDataSetChanged();
    }

    @Override // q35.m
    public boolean G0() {
        FTSSearchView fTSSearchView = this.f103897z;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        String string = fTSSearchView.getFtsEditText().getEditText().getText().toString();
        hideVKB();
        X6(string);
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).Nc("live_sensitive_word_search", "view_clk", ph5.b1.d(new oh5.l("sensitive_word", string)));
        return true;
    }

    @Override // q35.m
    public void R1(boolean z16) {
    }

    public final Object V6(int i16, LinkedList linkedList, Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        new g32.s1(i16, np2.c.e(this), linkedList).j().K(new sn(this, nVar, i16));
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public final View W6() {
        Object value = ((oh5.n) this.f103893v).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    @Override // q35.m
    public void X4(int i16, q35.w wVar) {
    }

    public final void X6(String str) {
        this.f103896y = str;
        Object value = ((oh5.n) this.f103892u).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        View view = (View) value;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI40", oa.a.SEARCH, "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI40", oa.a.SEARCH, "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewW6 = W6();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewW6, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI40", oa.a.SEARCH, "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewW6.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewW6, "com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI40", oa.a.SEARCH, "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Object value2 = ((oh5.n) this.f103894w).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        View view2 = (View) value2;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI40", oa.a.SEARCH, "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI40", oa.a.SEARCH, "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        kotlinx.coroutines.l.d(us4.m.b(this), null, null, new zn(this, null), 3, null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.az0;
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
        FTSSearchView fTSSearchView = this.f103897z;
        if (fTSSearchView != null) {
            fTSSearchView.getFtsEditText().e();
        } else {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Object value = ((oh5.n) this.f103892u).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((View) value).setOnClickListener(new tn(this));
        FTSSearchView fTSSearchView = new FTSSearchView((Context) this, false);
        this.f103897z = fTSSearchView;
        md2.k4.f304092a.Y2(fTSSearchView.getFtsEditText().getEditText(), null, 20, 10, (48 & 16) != 0 ? true : true, (48 & 32) != 0 ? com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2 : null, null);
        FTSSearchView fTSSearchView2 = this.f103897z;
        if (fTSSearchView2 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView2.setSearchViewListener(this);
        FTSSearchView fTSSearchView3 = this.f103897z;
        if (fTSSearchView3 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView3.getFtsEditText().setHint(getString(R.string.y8));
        FTSSearchView fTSSearchView4 = this.f103897z;
        if (fTSSearchView4 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView4.getFtsEditText().setFtsEditTextListener(this);
        FTSSearchView fTSSearchView5 = this.f103897z;
        if (fTSSearchView5 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView5.getFtsEditText().setCanDeleteTag(false);
        FTSSearchView fTSSearchView6 = this.f103897z;
        if (fTSSearchView6 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView6.getFtsEditText().g();
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        kotlin.jvm.internal.o.d(supportActionBar);
        FTSSearchView fTSSearchView7 = this.f103897z;
        if (fTSSearchView7 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        supportActionBar.y(fTSSearchView7);
        FTSSearchView fTSSearchView8 = this.f103897z;
        if (fTSSearchView8 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView8.getFtsEditText().m();
        FTSSearchView fTSSearchView9 = this.f103897z;
        if (fTSSearchView9 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView9.getFtsEditText().s();
        oh5.g gVar = this.f103891t;
        Object value2 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ((RecyclerView) value2).setAdapter(this.A);
        Object value3 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value3, "getValue(...)");
        ((RecyclerView) value3).setLayoutManager(new LinearLayoutManager(this));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        getWindow().getDecorView().post(new xn(this));
    }

    @Override // q35.l
    public void p2(String str, String str2, List list, q35.n nVar) {
    }
}
