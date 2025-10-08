package m22;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.poi.filter.FinderPoiFilterView$buildItemCoverts$1;
import com.tencent.mm.plugin.finder.profile.FlowLayoutManager;
import com.tencent.mm.plugin.finder.profile.filter.q;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import ph5.d0;

/* loaded from: classes2.dex */
public final class a implements q {

    /* renamed from: a */
    public final Activity f302043a;

    /* renamed from: b */
    public final ArrayList f302044b;

    /* renamed from: c */
    public final ArrayList f302045c;

    /* renamed from: d */
    public h f302046d;

    public a(Activity context, ArrayList outerDataList) {
        o.g(context, "context");
        o.g(outerDataList, "outerDataList");
        this.f302043a = context;
        this.f302044b = outerDataList;
        this.f302045c = new ArrayList();
    }

    @Override // com.tencent.mm.plugin.finder.profile.filter.q
    public View getView() {
        return this.f302046d;
    }

    @Override // com.tencent.mm.plugin.finder.profile.filter.q
    public void h(boolean z16) {
        c2 adapter;
        ArrayList arrayList;
        h hVar = this.f302046d;
        if (hVar != null) {
            a aVar = hVar.f302056e;
            if (aVar != null && (arrayList = aVar.f302045c) != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((l22.f) it.next()).getClass();
                }
            }
            WxRecyclerView wxRecyclerView = hVar.f302057f;
            if (wxRecyclerView != null && (adapter = wxRecyclerView.getAdapter()) != null) {
                adapter.notifyDataSetChanged();
            }
            Activity activity = hVar.f302055d;
            int color = z16 ? activity.getResources().getColor(R.color.ql) : activity.getResources().getColor(R.color.FG_1);
            TextView textView = (TextView) hVar.findViewById(R.id.e4c);
            if (textView != null) {
                textView.setTextColor(color);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.profile.filter.q
    public boolean hasData() {
        return !this.f302044b.isEmpty();
    }

    @Override // com.tencent.mm.plugin.finder.profile.filter.q
    public void i() {
        ArrayList arrayList = this.f302045c;
        boolean zIsEmpty = arrayList.isEmpty();
        arrayList.clear();
        ArrayList arrayList2 = this.f302044b;
        ArrayList arrayList3 = new ArrayList(d0.q(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(new l22.f(((l22.f) it.next()).f295311d));
        }
        arrayList.addAll(arrayList3);
        if (arrayList.isEmpty()) {
            h hVar = this.f302046d;
            if (hVar != null) {
                hVar.setVisibility(8);
            }
        } else {
            h hVar2 = this.f302046d;
            if (hVar2 != null) {
                hVar2.setVisibility(0);
            }
        }
        h hVar3 = this.f302046d;
        if (hVar3 != null) {
            hVar3.b();
        }
        m2.j("Finder.FinderPoiFilterContract", "refresh, dataList size:" + arrayList.size(), null);
        if (zIsEmpty && (!arrayList.isEmpty())) {
            g0.INSTANCE.c(21570, new Object[0]);
        }
    }

    @Override // com.tencent.mm.plugin.finder.profile.filter.q
    public View k(int i16) {
        h hVar;
        ArrayList arrayList = this.f302045c;
        arrayList.clear();
        ArrayList arrayList2 = this.f302044b;
        ArrayList arrayList3 = new ArrayList(d0.q(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(new l22.f(((l22.f) it.next()).f295311d));
        }
        arrayList.addAll(arrayList3);
        h hVar2 = new h(this.f302043a);
        hVar2.f302056e = this;
        LayoutInflater.from(hVar2.f302055d).inflate(R.layout.djd, (ViewGroup) hVar2, true);
        WxRecyclerView wxRecyclerView = (WxRecyclerView) hVar2.findViewById(R.id.e4q);
        hVar2.f302057f = wxRecyclerView;
        if (wxRecyclerView != null) {
            wxRecyclerView.N(hVar2.getItemDecoration());
        }
        FlowLayoutManager flowLayoutManager = new FlowLayoutManager();
        hVar2.f302060i = flowLayoutManager;
        WxRecyclerView wxRecyclerView2 = hVar2.f302057f;
        if (wxRecyclerView2 != null) {
            wxRecyclerView2.setLayoutManager(flowLayoutManager);
        }
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new FinderPoiFilterView$buildItemCoverts$1(), arrayList, false);
        hVar2.f302058g = wxRecyclerAdapter;
        WxRecyclerView wxRecyclerView3 = hVar2.f302057f;
        if (wxRecyclerView3 != null) {
            wxRecyclerView3.setAdapter(wxRecyclerAdapter);
        }
        hVar2.b();
        if (arrayList.isEmpty() && (hVar = this.f302046d) != null) {
            hVar.setVisibility(8);
        }
        this.f302046d = hVar2;
        return hVar2;
    }
}
