package ko1;

import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheSubListUI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes8.dex */
public final class k1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f292115d;

    /* renamed from: e */
    public final /* synthetic */ boolean f292116e;

    /* renamed from: f */
    public final /* synthetic */ Set f292117f;

    /* renamed from: g */
    public final /* synthetic */ String f292118g;

    /* renamed from: h */
    public final /* synthetic */ CleanCacheSubListUI f292119h;

    public k1(long j16, boolean z16, Set set, String str, CleanCacheSubListUI cleanCacheSubListUI) {
        this.f292115d = j16;
        this.f292116e = z16;
        this.f292117f = set;
        this.f292118g = str;
        this.f292119h = cleanCacheSubListUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List listJ9 = ((com.tencent.mm.plugin.appbrand.service.h4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.h4.class)).J9();
        long j16 = this.f292115d;
        kotlin.jvm.internal.o.d(listJ9);
        Iterator it = listJ9.iterator();
        long j17 = 0;
        while (it.hasNext()) {
            j17 += ((com.tencent.mm.plugin.appbrand.appstorage.l0) it.next()).f71857d;
        }
        long j18 = j16 - j17;
        if (j18 > 0) {
            ArrayList arrayList = new ArrayList(listJ9);
            arrayList.add(new com.tencent.mm.plugin.appbrand.appstorage.l0("", "", this.f292118g, j18, Boolean.FALSE));
            listJ9 = arrayList;
        }
        if (listJ9.size() > 1) {
            ph5.g0.t(listJ9, new j1());
        }
        int size = listJ9.size();
        boolean[] zArr = new boolean[size];
        for (int i16 = 0; i16 < size; i16++) {
            zArr[i16] = this.f292116e || this.f292117f.contains(((com.tencent.mm.plugin.appbrand.appstorage.l0) listJ9.get(i16)).f71854a);
        }
        ((rd5.t0) rd5.t0.f344539d).B(new i1(this.f292119h, listJ9, zArr));
    }
}
