package oc1;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.plugin.appbrand.appusage.w2;
import com.tencent.mm.plugin.appbrand.ui.collection.AppBrandCollectionDisplayVerticalList;
import com.tencent.mm.sdk.platformtools.q3;
import h21.s3;
import h21.w0;
import java.util.HashSet;
import java.util.Iterator;
import ph5.n0;

/* loaded from: classes8.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandCollectionDisplayVerticalList f317789d;

    public e(AppBrandCollectionDisplayVerticalList appBrandCollectionDisplayVerticalList) {
        this.f317789d = appBrandCollectionDisplayVerticalList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = AppBrandCollectionDisplayVerticalList.f84404t;
        AppBrandCollectionDisplayVerticalList appBrandCollectionDisplayVerticalList = this.f317789d;
        appBrandCollectionDisplayVerticalList.getClass();
        if (appBrandCollectionDisplayVerticalList.isAdded()) {
            appBrandCollectionDisplayVerticalList.getClass();
            w2 w2Var = (w2) h9.Ma(w2.class);
            q3 q3Var = appBrandCollectionDisplayVerticalList.f84408n;
            kotlin.jvm.internal.o.d(q3Var);
            w2Var.add(q3Var.getSerial(), appBrandCollectionDisplayVerticalList.f84412r);
            s3 s3VarPa = h9.Pa();
            q3 q3Var2 = appBrandCollectionDisplayVerticalList.f84408n;
            kotlin.jvm.internal.o.d(q3Var2);
            s3VarPa.add(q3Var2.getSerial(), appBrandCollectionDisplayVerticalList.f84413s);
        }
        HashSet hashSet = new HashSet();
        b0 b0Var = appBrandCollectionDisplayVerticalList.f84406i;
        kotlin.jvm.internal.o.d(b0Var);
        Iterator it = b0Var.f317785d.iterator();
        while (it.hasNext()) {
            hashSet.add(((LocalUsageInfo) it.next()).f71954d);
        }
        com.tencent.mm.plugin.appbrand.config.p.c(n0.Q0(hashSet), w0.STAR_LIST, null);
    }
}
