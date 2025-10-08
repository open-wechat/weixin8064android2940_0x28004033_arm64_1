package com.tencent.mm.plugin.finder.member.ui;

import ah0.v;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import cl2.a0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.protobuf.g;
import e65.u;
import ff2.b;
import ie0.a;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import mf2.m;
import mf2.n;
import mf2.p;
import o55.r;
import org.json.JSONException;
import ph5.o1;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/member/ui/FinderMemberFanListUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Landroid/widget/AbsListView$OnScrollListener;", "<init>", "()V", "mf2/g", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderMemberFanListUI extends MMFinderUI implements AbsListView.OnScrollListener {

    /* renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f114466y = 0;

    /* renamed from: s, reason: collision with root package name */
    public ListView f114469s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f114470t;

    /* renamed from: w, reason: collision with root package name */
    public boolean f114473w;

    /* renamed from: x, reason: collision with root package name */
    public g f114474x;

    /* renamed from: q, reason: collision with root package name */
    public final x0 f114467q = y0.b();

    /* renamed from: r, reason: collision with root package name */
    public final a0 f114468r = new a0("MemberFansList.fp");

    /* renamed from: u, reason: collision with root package name */
    public final mf2.g f114471u = new mf2.g(this);

    /* renamed from: v, reason: collision with root package name */
    public final ArrayList f114472v = new ArrayList();

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.afn;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return o1.a(b.class);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setBackBtn(new m(this));
        View viewFindViewById = findViewById(R.id.ceg);
        o.f(viewFindViewById, "findViewById(...)");
        this.f114469s = (ListView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.dft);
        o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.f114470t = textView;
        textView.setTextSize(0, getResources().getDimension(R.dimen.a9x));
        new r(this);
        ListView listView = this.f114469s;
        if (listView == null) {
            o.o("listView");
            throw null;
        }
        mf2.g gVar = this.f114471u;
        listView.setAdapter((ListAdapter) gVar);
        ListView listView2 = this.f114469s;
        if (listView2 == null) {
            o.o("listView");
            throw null;
        }
        listView2.setSelector(new ColorDrawable(0));
        ListView listView3 = this.f114469s;
        if (listView3 == null) {
            o.o("listView");
            throw null;
        }
        listView3.setOnScrollListener(this);
        gVar.f304780f = new n(this);
        v.S(v.I(u.d(), new mf2.o(this)), new p(this));
        l.d(getLifecycleAsyncScope(), null, null, new mf2.l(this, null), 3, null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
        y0.e(this.f114467q, null, 1, null);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/finder/member/ui/FinderMemberFanListUI", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        a.h(this, "com/tencent/mm/plugin/finder/member/ui/FinderMemberFanListUI", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/finder/member/ui/FinderMemberFanListUI", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        if (i16 != 0) {
            a.h(this, "com/tencent/mm/plugin/finder/member/ui/FinderMemberFanListUI", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
            return;
        }
        if (absListView == null) {
            a.h(this, "com/tencent/mm/plugin/finder/member/ui/FinderMemberFanListUI", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
            return;
        }
        if (!absListView.canScrollVertically(1)) {
            if (this.f114473w) {
                l.d(getLifecycleAsyncScope(), null, null, new mf2.l(this, null), 3, null);
            } else {
                ListView listView = this.f114469s;
                if (listView == null) {
                    o.o("listView");
                    throw null;
                }
                if (listView.getFooterViewsCount() == 0) {
                    ListView listView2 = this.f114469s;
                    if (listView2 == null) {
                        o.o("listView");
                        throw null;
                    }
                    listView2.addFooterView(View.inflate(this, R.layout.agu, null));
                }
            }
        }
        a.h(this, "com/tencent/mm/plugin/finder/member/ui/FinderMemberFanListUI", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
