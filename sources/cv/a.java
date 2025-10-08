package cv;

import android.content.res.Resources;
import com.tencent.mm.autogen.events.BizCreationCenterInfoUpdateEvent;

/* loaded from: classes9.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f206165d;

    public a(int i16) {
        this.f206165d = i16;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        f0.f206210a.a();
        int i16 = this.f206165d;
        if (i16 != 6) {
            if (i16 == 8) {
                new BizCreationCenterInfoUpdateEvent().e();
            }
        } else {
            qo4.o oVar = qo4.o.f338546a;
            if (oVar.d() && oVar.e()) {
                oVar.f();
            }
        }
    }
}
