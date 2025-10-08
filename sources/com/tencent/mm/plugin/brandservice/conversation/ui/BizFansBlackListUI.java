package com.tencent.mm.plugin.brandservice.conversation.ui;

import ah0.v;
import android.os.Bundle;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.platformtools.m2;
import ie0.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import o55.r;
import oh5.g;
import oh5.h;
import oh5.n;
import rg0.j1;
import wq4.r23;
import yj1.d;
import yj1.e;
import yj1.f;
import yj1.i;
import yj1.j;
import yj1.k;
import yj1.l;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/brandservice/conversation/ui/BizFansBlackListUI;", "Lcom/tencent/mm/plugin/mvvmbase/BaseMvvmActivity;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "plugin-brandservice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class BizFansBlackListUI extends BaseMvvmActivity implements u0 {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f88512t = 0;

    /* renamed from: e, reason: collision with root package name */
    public ListView f88513e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f88514f;

    /* renamed from: i, reason: collision with root package name */
    public boolean f88517i;

    /* renamed from: m, reason: collision with root package name */
    public r f88518m;

    /* renamed from: n, reason: collision with root package name */
    public String f88519n;

    /* renamed from: o, reason: collision with root package name */
    public View f88520o;

    /* renamed from: q, reason: collision with root package name */
    public View f88522q;

    /* renamed from: g, reason: collision with root package name */
    public final d f88515g = new d(this);

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f88516h = new ArrayList();

    /* renamed from: p, reason: collision with root package name */
    public final g f88521p = h.a(new j(this));

    /* renamed from: r, reason: collision with root package name */
    public final g f88523r = h.a(new l(this));

    /* renamed from: s, reason: collision with root package name */
    public final Runnable f88524s = new e(this);

    public final void L6() {
        g gVar = this.f88521p;
        View view = (View) ((WeakReference) ((n) gVar).getValue()).get();
        if (view != null) {
            view.removeCallbacks(this.f88524s);
        }
        View view2 = (View) ((WeakReference) ((n) gVar).getValue()).get();
        if (view2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(view2, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue = ((Integer) arrayList.get(0)).intValue();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(iIntValue));
            Collections.reverse(arrayList2);
            a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/brandservice/conversation/ui/BizFansBlackListUI", "dismissLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(view2, "com/tencent/mm/plugin/brandservice/conversation/ui/BizFansBlackListUI", "dismissLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            a.f(view2, "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void M6() {
        L6();
        View view = this.f88522q;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/brandservice/conversation/ui/BizFansBlackListUI", "update", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/brandservice/conversation/ui/BizFansBlackListUI", "update", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (this.f88516h.isEmpty()) {
            TextView textView = this.f88514f;
            if (textView == null) {
                o.o("emptyTip");
                throw null;
            }
            textView.setVisibility(0);
            TextView textView2 = this.f88514f;
            if (textView2 != null) {
                textView2.setText(getString(R.string.n3y));
                return;
            } else {
                o.o("emptyTip");
                throw null;
            }
        }
        ListView listView = this.f88513e;
        if (listView == null) {
            o.o("listView");
            throw null;
        }
        listView.setVisibility(0);
        TextView textView3 = this.f88514f;
        if (textView3 != null) {
            textView3.setVisibility(8);
        } else {
            o.o("emptyTip");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dyh;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(getString(R.string.n3v));
        View viewFindViewById = findViewById(R.id.ceg);
        o.f(viewFindViewById, "findViewById(...)");
        this.f88513e = (ListView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.dft);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f88514f = (TextView) viewFindViewById2;
        setBackBtn(new f(this));
        this.f88518m = new r(this);
        ListView listView = this.f88513e;
        if (listView == null) {
            o.o("listView");
            throw null;
        }
        d dVar = this.f88515g;
        listView.setAdapter((ListAdapter) dVar);
        ListView listView2 = this.f88513e;
        if (listView2 == null) {
            o.o("listView");
            throw null;
        }
        listView2.setOnScrollListener(new yj1.g(this));
        dVar.f437185f = new yj1.h(this);
        View viewFindViewById3 = findViewById(R.id.oai);
        this.f88520o = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.postDelayed(this.f88524s, 400L);
        }
        View viewFindViewById4 = findViewById(R.id.oav);
        this.f88522q = viewFindViewById4;
        if (viewFindViewById4 != null) {
            viewFindViewById4.setOnClickListener(new i(this));
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        j1.d().a(25742, this);
        initView();
        j1.d().g(new tj1.j(this.f88519n));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        j1.d().s(25742, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        View view;
        m2.j("BizFans.BizFansBlackListUI", "errType " + i16 + ", errCode " + i17 + ", errMsg " + str, null);
        if (i16 == 0 && i17 == 0) {
            o.e(n1Var, "null cannot be cast to non-null type com.tencent.mm.plugin.brandservice.conversation.NetSceneBizFansGetBlackList");
            com.tencent.mm.modelbase.o oVar = ((tj1.j) n1Var).f364965d;
            com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
            o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.GetBlackListResp");
            this.f88517i = ((r23) fVar).f408656f;
            com.tencent.mm.protobuf.f fVar2 = oVar.f66621b.f66604a;
            o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.GetBlackListResp");
            this.f88519n = ((r23) fVar2).f408655e;
            v.V(new k(this, n1Var));
            return;
        }
        L6();
        if (!this.f88516h.isEmpty() || (view = (View) ((WeakReference) ((n) this.f88523r).getValue()).get()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int iIntValue = ((Integer) arrayList.get(0)).intValue();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(iIntValue));
        Collections.reverse(arrayList2);
        a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/brandservice/conversation/ui/BizFansBlackListUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/brandservice/conversation/ui/BizFansBlackListUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        a.f(view, "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
