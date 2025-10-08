package vw4;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import ck1.c0;
import ck1.n2;
import ck1.y1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.bo;
import wq4.un;

/* loaded from: classes12.dex */
public abstract class e extends BaseAdapter implements AbsListView.OnScrollListener, AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final SparseArray f387035d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f387036e;

    /* renamed from: f, reason: collision with root package name */
    public final Runnable f387037f;

    public e(Context context) {
        if (context == null) {
            throw new NullPointerException("context is null.");
        }
        this.f387036e = context;
        this.f387035d = new SparseArray();
        this.f387037f = new d(this);
    }

    public abstract Object[] a(int i16);

    @Override // android.widget.Adapter
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public c getItem(int i16) {
        c n2Var = null;
        if (i16 < 0 || i16 > getCount()) {
            m2.e("MicroMsg.BaseMutilDataItemAdapter", "The given position(%d) is illegal.", Integer.valueOf(i16));
            return null;
        }
        SparseArray sparseArray = this.f387035d;
        c n2Var2 = (c) sparseArray.get(i16);
        if (n2Var2 == null) {
            ck1.m mVar = (ck1.m) this;
            int i17 = 0;
            int i18 = 0;
            while (true) {
                ArrayList arrayList = (ArrayList) mVar.f24503g;
                if (i17 >= arrayList.size()) {
                    n2Var2 = new n2(null);
                    break;
                }
                ck1.k kVar = (ck1.k) arrayList.get(i17);
                int iM = mVar.m(kVar);
                i18 += iM;
                if (!kVar.f24495f || i16 != i18 - iM) {
                    boolean z16 = kVar.f24496g;
                    if (z16 && i16 == i18 - 1) {
                        n2Var2 = new y1(null, kVar.f24490a, kVar.f24491b, mVar.f24506m);
                        break;
                    }
                    if (i16 < i18) {
                        int i19 = (i16 - i18) + kVar.f24491b + (z16 ? 1 : 0);
                        bo boVar = (bo) ((LinkedList) kVar.f24494e).get(i19);
                        long j16 = kVar.f24490a;
                        ck1.l lVar = mVar.f24512s;
                        if (boVar == null) {
                            m2.e("MicroMsg.BrandService.BizSearchResultAdapter", "data is null.", null);
                        } else {
                            n2Var = j16 == 1 ? new ck1.c(boVar) : (j16 != 4 && j16 == 1073741824) ? new n2(boVar) : new n2(boVar);
                            if (n2Var instanceof dk1.a) {
                                dk1.a aVar = (dk1.a) n2Var;
                                aVar.f212075f = i19;
                                aVar.f212074e = i16;
                                aVar.f212076g = lVar;
                            }
                        }
                        n2Var2 = n2Var;
                    } else {
                        i17++;
                    }
                } else {
                    un unVar = ((LinkedList) kVar.f24497h).size() == 0 ? null : (un) ((LinkedList) kVar.f24497h).get(0);
                    if (unVar != null) {
                        n2Var2 = new c0(unVar.f411787f);
                        break;
                    }
                    i17++;
                }
            }
            sparseArray.put(i16, n2Var2);
        }
        return n2Var2;
    }

    @Override // android.widget.Adapter
    public abstract int getCount();

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        if (getItem(i16) == null) {
            getCount();
            return 0;
        }
        if (getItem(i16) == null) {
            return 0;
        }
        return getItem(i16).f387031a;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        a aVarB;
        System.currentTimeMillis();
        c item = getItem(i16);
        if (item == null) {
            m2.e("MicroMsg.BaseMutilDataItemAdapter", "DataItem is null.", null);
            return view;
        }
        System.currentTimeMillis();
        b bVarC = item.c();
        if (bVarC == null) {
            m2.e("MicroMsg.BaseMutilDataItemAdapter", "ViewItem is null.", null);
            return view;
        }
        Context context = this.f387036e;
        if (view == null) {
            view = bVarC.c(context, viewGroup, view);
            aVarB = item.b();
            bVarC.a(view, aVarB);
            view.setTag(aVarB);
        } else {
            aVarB = (a) view.getTag();
        }
        Object[] objArrA = a(i16);
        nh5.a.d(null, aVarB);
        if (!item.f387033c) {
            item.a(context, aVarB, objArrA);
        }
        System.currentTimeMillis();
        bVarC.b(context, aVarB, item, objArrA);
        System.currentTimeMillis();
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 7;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/sortview/BaseMultiDataItemAdapter", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        c item = getItem(i16);
        if (item == null) {
            ie0.a.h(this, "com/tencent/mm/ui/base/sortview/BaseMultiDataItemAdapter", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        b bVarC = item.c();
        if (bVarC == null) {
            ie0.a.h(this, "com/tencent/mm/ui/base/sortview/BaseMultiDataItemAdapter", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
        } else if (bVarC.d(this.f387036e, view, item, a(i16))) {
            ie0.a.h(this, "com/tencent/mm/ui/base/sortview/BaseMultiDataItemAdapter", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
        } else {
            ie0.a.h(this, "com/tencent/mm/ui/base/sortview/BaseMultiDataItemAdapter", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
        }
    }
}
