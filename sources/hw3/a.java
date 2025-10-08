package hw3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.h7;
import com.tencent.mm.storage.o3;
import nt0.b2;

/* loaded from: classes4.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f f265448d;

    public a(f fVar) {
        this.f265448d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f265448d;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController$1");
        try {
            if (((int) f.c(fVar).f61774x2) == 0) {
                SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
                h7 h7Var = fVar.f265467e;
                SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController");
                ((o3) h7Var).i0(f.c(fVar));
            }
        } catch (Throwable th6) {
            m2.e("HalfScreenAddBrandController", th6.toString(), null);
        }
        if (((int) f.c(fVar).f61774x2) <= 0) {
            m2.e("HalfScreenAddBrandController", "addContact : insert contact failed", null);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController$1");
        } else {
            b2.k0(f.c(fVar));
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController$1");
        }
    }
}
