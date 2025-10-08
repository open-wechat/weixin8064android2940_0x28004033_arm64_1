package oc1;

import com.tencent.mm.plugin.appbrand.ui.collection.AppBrandCollectionDisplayVerticalList;
import java.util.List;

/* loaded from: classes8.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f317795d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandCollectionDisplayVerticalList f317796e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f317797f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f317798g;

    public h(List list, AppBrandCollectionDisplayVerticalList appBrandCollectionDisplayVerticalList, boolean z16, di5.a aVar) {
        this.f317795d = list;
        this.f317796e = appBrandCollectionDisplayVerticalList;
        this.f317797f = z16;
        this.f317798g = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list = this.f317795d;
        boolean zIsEmpty = list.isEmpty();
        AppBrandCollectionDisplayVerticalList appBrandCollectionDisplayVerticalList = this.f317796e;
        if (zIsEmpty) {
            androidx.activity.j activity = appBrandCollectionDisplayVerticalList.getActivity();
            qc1.a aVar = activity instanceof qc1.a ? (qc1.a) activity : null;
            if (aVar != null) {
                aVar.D3(false);
            }
        } else {
            b0 b0Var = appBrandCollectionDisplayVerticalList.f84406i;
            kotlin.jvm.internal.o.d(b0Var);
            synchronized (b0Var.f317785d) {
                b0Var.f317785d.clear();
                b0Var.f317785d.addAll(list);
            }
            if (this.f317797f) {
                b0 b0Var2 = appBrandCollectionDisplayVerticalList.f84406i;
                kotlin.jvm.internal.o.d(b0Var2);
                b0Var2.notifyItemRangeChanged(0, list.size());
            } else {
                b0 b0Var3 = appBrandCollectionDisplayVerticalList.f84406i;
                kotlin.jvm.internal.o.d(b0Var3);
                b0Var3.notifyItemRangeInserted(0, list.size());
            }
        }
        Runnable runnable = (Runnable) this.f317798g.invoke();
        if (runnable != null) {
            runnable.run();
        }
    }
}
