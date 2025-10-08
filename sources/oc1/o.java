package oc1;

import com.tencent.mm.plugin.appbrand.ui.collection.AppBrandCollectionDisplayVerticalList;
import java.util.List;

/* loaded from: classes8.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandCollectionDisplayVerticalList f317814d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f317815e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.c0 f317816f;

    public o(AppBrandCollectionDisplayVerticalList appBrandCollectionDisplayVerticalList, List list, androidx.recyclerview.widget.c0 c0Var) {
        this.f317814d = appBrandCollectionDisplayVerticalList;
        this.f317815e = list;
        this.f317816f = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b0 b0Var = this.f317814d.f84406i;
        if (b0Var != null) {
            List list = this.f317815e;
            kotlin.jvm.internal.o.g(list, "list");
            synchronized (b0Var.f317785d) {
                b0Var.f317785d.clear();
                b0Var.f317785d.addAll(list);
            }
            this.f317816f.b(b0Var);
        }
    }
}
