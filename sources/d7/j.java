package d7;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes15.dex */
public class j extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f208474a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar, Looper looper) {
        super(looper);
        this.f208474a = lVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i16;
        try {
            int i17 = message.what;
            l lVar = this.f208474a;
            if (i17 != 101) {
                if (i17 != 102) {
                    return;
                }
                int i18 = lVar.f208476b - 1;
                lVar.f208476b = i18;
                if (i18 > 0) {
                    lVar.f208480f.sendEmptyMessageDelayed(101, lVar.f208475a);
                    return;
                }
                return;
            }
            h7.b bVar = (h7.b) lVar.f208481g;
            h7.d dVar = bVar.f259511d;
            l lVar2 = dVar.f259524i;
            if (lVar2 != null) {
                synchronized (lVar2) {
                    i16 = lVar2.f208477c;
                }
            } else {
                i16 = bVar.f259509b;
            }
            dVar.e(bVar.f259508a, i16, bVar.f259510c, null);
            lVar.f208480f.sendEmptyMessageDelayed(102, lVar.f208478d);
        } catch (Throwable unused) {
        }
    }
}
