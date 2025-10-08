package com.tencent.mm.plugin.finder.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import org.json.JSONException;
import wq4.k92;
import wq4.ns0;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderBlackListUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Lpp2/xa;", "Lwq4/k92;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderBlackListUI extends MMFinderUI implements pp2.xa {
    public static final /* synthetic */ int A = 0;

    /* renamed from: q, reason: collision with root package name */
    public ListView f120817q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f120818r;

    /* renamed from: u, reason: collision with root package name */
    public boolean f120821u;

    /* renamed from: v, reason: collision with root package name */
    public o55.r f120822v;

    /* renamed from: w, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f120823w;

    /* renamed from: x, reason: collision with root package name */
    public View f120824x;

    /* renamed from: y, reason: collision with root package name */
    public View f120825y;

    /* renamed from: s, reason: collision with root package name */
    public final e f120819s = new e(this);

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList f120820t = new ArrayList();

    /* renamed from: z, reason: collision with root package name */
    public final Runnable f120826z = new c1(this);

    public final void T6() {
        View view = this.f120824x;
        if (view != null) {
            view.removeCallbacks(this.f120826z);
        }
        View view2 = this.f120824x;
        if (view2 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderBlackListUI", "dismissLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/ui/FinderBlackListUI", "dismissLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void U6() {
        bv4.m mVarC = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        com.tencent.mm.protobuf.g gVar = this.f120823w;
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        new zo.s(gVar, np2.c.d(context)).j().i(new ap.t(new e1(this), new g1(this)));
    }

    public final void V6() {
        T6();
        View view = this.f120825y;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderBlackListUI", "update", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/ui/FinderBlackListUI", "update", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (this.f120820t.isEmpty()) {
            TextView textView = this.f120818r;
            if (textView == null) {
                kotlin.jvm.internal.o.o("emptyTip");
                throw null;
            }
            textView.setVisibility(0);
            TextView textView2 = this.f120818r;
            if (textView2 != null) {
                textView2.setText(getString(R.string.cmk));
                return;
            } else {
                kotlin.jvm.internal.o.o("emptyTip");
                throw null;
            }
        }
        ListView listView = this.f120817q;
        if (listView == null) {
            kotlin.jvm.internal.o.o("listView");
            throw null;
        }
        listView.setVisibility(0);
        TextView textView3 = this.f120818r;
        if (textView3 != null) {
            textView3.setVisibility(8);
        } else {
            kotlin.jvm.internal.o.o("emptyTip");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.afn;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        k92 req = (k92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        ah0.v.V(new l1(ret, this, req));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(getString(R.string.eqn));
        View viewFindViewById = findViewById(R.id.ceg);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f120817q = (ListView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.dft);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f120818r = (TextView) viewFindViewById2;
        setBackBtn(new h1(this));
        this.f120822v = new o55.r(this);
        ListView listView = this.f120817q;
        if (listView == null) {
            kotlin.jvm.internal.o.o("listView");
            throw null;
        }
        e eVar = this.f120819s;
        listView.setAdapter((ListAdapter) eVar);
        ListView listView2 = this.f120817q;
        if (listView2 == null) {
            kotlin.jvm.internal.o.o("listView");
            throw null;
        }
        listView2.setOnScrollListener(new i1(this));
        eVar.f121400g = new j1(this);
        View viewFindViewById3 = findViewById(R.id.oai);
        this.f120824x = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.postDelayed(this.f120826z, 400L);
        }
        View viewFindViewById4 = findViewById(R.id.oav);
        this.f120825y = viewFindViewById4;
        if (viewFindViewById4 != null) {
            viewFindViewById4.setOnClickListener(new k1(this));
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        U6();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
    }
}
