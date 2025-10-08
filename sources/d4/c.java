package d4;

import android.os.Handler;

/* loaded from: classes11.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final o f208023a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f208024b;

    public c(o oVar, Handler handler) {
        this.f208023a = oVar;
        this.f208024b = handler;
    }

    public void a(k kVar) {
        int i16 = kVar.f208042b;
        boolean z16 = i16 == 0;
        Handler handler = this.f208024b;
        o oVar = this.f208023a;
        if (z16) {
            handler.post(new a(this, oVar, kVar.f208041a));
        } else {
            handler.post(new b(this, oVar, i16));
        }
    }
}
