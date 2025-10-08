package fd3;

import com.tencent.mm.booter.notification.h0;
import com.tencent.mm.booter.notification.l0;
import com.tencent.mm.booter.notification.x;
import nt0.n8;

/* loaded from: classes9.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f227929d;

    public e(f fVar) {
        this.f227929d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f227929d;
        if (fVar.f227930d >= 0) {
            ((x) n8.f()).getClass();
            l0.f60595a.b(fVar.f227930d, fVar.f227933g);
        }
        i iVar = fVar.f227934h.f227936e.f227937a;
        if (iVar.f227938d) {
            iVar.f227938d = false;
            ((x) n8.f()).getClass();
            h0.c(false);
        }
    }
}
