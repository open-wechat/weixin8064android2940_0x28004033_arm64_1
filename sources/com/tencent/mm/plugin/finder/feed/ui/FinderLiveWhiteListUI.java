package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import org.chromium.base.BaseSwitches;
import wq4.df1;

@tw4.a(32)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016\u00a8\u0006\t"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLiveWhiteListUI;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", BaseSwitches.V, "Loh5/f0;", "onClick", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderLiveWhiteListUI extends MMLiveFinderUI implements View.OnClickListener {
    public static final /* synthetic */ int B = 0;

    /* renamed from: s, reason: collision with root package name */
    public View f103661s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f103662t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f103663u;

    /* renamed from: v, reason: collision with root package name */
    public RecyclerView f103664v;

    /* renamed from: w, reason: collision with root package name */
    public od2.d9 f103665w;

    /* renamed from: x, reason: collision with root package name */
    public final LinkedList f103666x = new LinkedList();

    /* renamed from: y, reason: collision with root package name */
    public final LinkedList f103667y = new LinkedList();

    /* renamed from: z, reason: collision with root package name */
    public final LinkedList f103668z = new LinkedList();
    public final LinkedList A = new LinkedList();

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: O6 */
    public String getF103633s() {
        return "Finder.FinderLiveWhiteListUI";
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45082b22;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderLiveWhiteListUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.g6h) {
            Intent intent = new Intent();
            LinkedList linkedList = this.f103667y;
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(linkedList, 10));
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((df1) it.next()).toByteArray());
            }
            intent.putExtra("KEY_PARAMS_CHOOSE_WHITE_LIST", arrayList2);
            setResult(-1, intent);
            finish();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.b5w) {
            setResult(0);
            finish();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveWhiteListUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Object next;
        Object next2;
        View view;
        supportRequestWindowFeature(1);
        super.onCreate(bundle);
        getContext().getWindow().addFlags(2097280);
        getContext().getWindow().addFlags(67108864);
        getContext().getWindow().clearFlags(67108864);
        getContext().getWindow().getDecorView().setSystemUiVisibility(1792);
        getContext().getWindow().addFlags(Integer.MIN_VALUE);
        getContext().getWindow().setStatusBarColor(0);
        getContext().getWindow().setNavigationBarColor(0);
        getContext().getWindow().setFormat(-3);
        getContext().getWindow().setSoftInputMode(51);
        getController().O0(com.tencent.mm.ui.oj.C());
        this.f103661s = findViewById(R.id.oca);
        if (!j45.t.b(this) && (view = this.f103661s) != null) {
            view.post(new ld(this));
        }
        this.f103662t = (TextView) findViewById(R.id.b5w);
        this.f103663u = (TextView) findViewById(R.id.g6h);
        this.f103664v = (RecyclerView) findViewById(R.id.plz);
        TextView textView = this.f103663u;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        TextView textView2 = this.f103662t;
        if (textView2 != null) {
            textView2.setOnClickListener(this);
        }
        od2.d9 d9Var = new od2.d9();
        d9Var.f318091d = new md(this);
        this.f103665w = d9Var;
        RecyclerView recyclerView = this.f103664v;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
            recyclerView.setAdapter(this.f103665w);
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = com.tencent.mm.ui.nk.c(recyclerView.getContext());
            }
        }
        Serializable serializableExtra = getIntent().getSerializableExtra("KEY_PARAMS_WHITE_LIST");
        List list = serializableExtra instanceof List ? (List) serializableExtra : null;
        LinkedList<df1> linkedList = this.f103666x;
        if (list != null) {
            md2.k4.f304092a.G2(list, linkedList);
        }
        Serializable serializableExtra2 = getIntent().getSerializableExtra("KEY_PARAMS_CHOOSE_WHITE_LIST");
        List list2 = serializableExtra2 instanceof List ? (List) serializableExtra2 : null;
        LinkedList linkedList2 = this.f103667y;
        if (list2 != null) {
            md2.k4.f304092a.G2(list2, linkedList2);
        }
        Serializable serializableExtra3 = getIntent().getSerializableExtra("KEY_PARAMS_IRREVOCABLE_WHITE_LIST");
        List list3 = serializableExtra3 instanceof List ? (List) serializableExtra3 : null;
        LinkedList linkedList3 = this.f103668z;
        if (list3 != null) {
            md2.k4.f304092a.G2(list3, linkedList3);
        }
        LinkedList linkedList4 = this.A;
        linkedList4.clear();
        for (df1 df1Var : linkedList) {
            Iterator it = linkedList2.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (kotlin.jvm.internal.o.b(((df1) next).getString(0), df1Var.getString(0))) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            boolean z16 = next != null;
            Iterator it5 = linkedList3.iterator();
            while (true) {
                if (it5.hasNext()) {
                    next2 = it5.next();
                    if (kotlin.jvm.internal.o.b(((df1) next2).getString(0), df1Var.getString(0))) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            linkedList4.add(new od2.a9(z16, df1Var, 0, next2 == null, 4, null));
        }
        od2.d9 d9Var2 = this.f103665w;
        if (d9Var2 != null) {
            StringBuilder sb6 = new StringBuilder("updateWhiteList,ori size:");
            LinkedList linkedList5 = d9Var2.f318092e;
            sb6.append(linkedList5.size());
            sb6.append(",new size:");
            sb6.append(Integer.valueOf(linkedList4.size()));
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveWhiteListAdapter", sb6.toString(), null);
            linkedList5.clear();
            linkedList5.addAll(linkedList4);
        }
        od2.d9 d9Var3 = this.f103665w;
        if (d9Var3 != null) {
            d9Var3.notifyDataSetChanged();
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveWhiteListUI", "initLogic visitorWhiteList size:" + linkedList.size() + ",chooseWhiteList size:" + linkedList2.size(), null);
    }
}
