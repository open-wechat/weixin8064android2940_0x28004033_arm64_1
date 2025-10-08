package ap4;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g f8619d;

    /* renamed from: e */
    public final /* synthetic */ e f8620e;

    public d(e eVar, g gVar) {
        this.f8620e = eVar;
        this.f8619d = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        g0 g0Var = g0.INSTANCE;
        g0Var.y(1431, 0);
        g gVar = this.f8619d;
        int i16 = gVar.f8636b;
        if (i16 == 1) {
            g0Var.y(1431, 3);
        } else if (i16 == 2) {
            g0Var.y(1431, 6);
        } else if (i16 == 3) {
            g0Var.y(1431, 9);
        }
        e eVar = this.f8620e;
        eVar.f8622b = gVar;
        boolean z16 = x8.f182599a;
        gVar.f8645k = System.currentTimeMillis();
        eVar.e(3);
    }

    public String toString() {
        return super.toString() + "|addUploadTask";
    }
}
