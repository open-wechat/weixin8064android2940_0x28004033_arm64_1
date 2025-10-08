package ko1;

import android.os.CancellationSignal;
import android.os.OperationCanceledException;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheUI;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public final class a2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f291826d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CleanCacheUI f291827e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f291828f;

    public a2(CancellationSignal cancellationSignal, CleanCacheUI cleanCacheUI, long j16) {
        this.f291826d = cancellationSignal;
        this.f291827e = cleanCacheUI;
        this.f291828f = j16;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        long j16;
        long j17;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            CancellationSignal cancellationSignal = this.f291826d;
            if (cancellationSignal != null) {
                cancellationSignal.throwIfCanceled();
            }
            List<com.tencent.mm.plugin.appbrand.appstorage.l0> listJ9 = ((com.tencent.mm.plugin.appbrand.service.h4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.h4.class)).J9();
            kotlin.jvm.internal.o.f(listJ9, "calculateAppBrandFileStorageLogic(...)");
            CancellationSignal cancellationSignal2 = this.f291826d;
            if (cancellationSignal2 != null) {
                cancellationSignal2.throwIfCanceled();
            }
            ArrayList arrayList = new ArrayList(16);
            ArrayList arrayList2 = new ArrayList();
            if (listJ9.size() <= 15) {
                long j18 = 0;
                for (com.tencent.mm.plugin.appbrand.appstorage.l0 l0Var : listJ9) {
                    arrayList.add(new j(h2.a(l0Var), l0Var.f71856c, l0Var.f71857d, l0Var));
                    j18 += l0Var.f71857d;
                }
                j17 = j18;
                j16 = 0;
            } else {
                int i16 = 0;
                j16 = 0;
                j17 = 0;
                for (com.tencent.mm.plugin.appbrand.appstorage.l0 l0Var2 : listJ9) {
                    int i17 = i16 + 1;
                    if (i16 >= 8) {
                        arrayList2.add(l0Var2.f71854a);
                        j16 += l0Var2.f71857d;
                        i16 = i17;
                    } else {
                        arrayList.add(new j(h2.a(l0Var2), l0Var2.f71856c, l0Var2.f71857d, l0Var2));
                        j17 += l0Var2.f71857d;
                        i16 = i17;
                        j16 = j16;
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                String string = this.f291827e.getString(R.string.b7l, Integer.valueOf(arrayList2.size()));
                kotlin.jvm.internal.o.f(string, "getString(...)");
                arrayList.add(new j(-1L, string, j16, null));
            }
            long j19 = j17 + j16;
            if (this.f291828f > j19) {
                String string2 = this.f291827e.getString(R.string.b7m);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                arrayList.add(new j(-2L, string2, (this.f291828f - j17) - j16, null));
            }
            CancellationSignal cancellationSignal3 = this.f291826d;
            if (cancellationSignal3 != null) {
                cancellationSignal3.throwIfCanceled();
            }
            ho1.l0.g(0, null, 2, null);
            this.f291827e.f90302n = System.currentTimeMillis() - jCurrentTimeMillis;
            this.f291827e.f90303o = listJ9.size();
            this.f291827e.f90304p = j19;
            ((rd5.t0) rd5.t0.f344539d).B(new z1(this.f291827e, arrayList2, arrayList));
        } catch (OperationCanceledException unused) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanCacheUI", "Loading appbrand list cancelled.", null);
        }
    }
}
