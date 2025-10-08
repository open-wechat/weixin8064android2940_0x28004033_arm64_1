package d4;

import android.os.Handler;
import java.util.concurrent.Callable;

/* loaded from: classes11.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final Callable f208059d;

    /* renamed from: e, reason: collision with root package name */
    public final f4.a f208060e;

    /* renamed from: f, reason: collision with root package name */
    public final Handler f208061f;

    public s(Handler handler, Callable callable, f4.a aVar) {
        this.f208059d = callable;
        this.f208060e = aVar;
        this.f208061f = handler;
    }

    @Override // java.lang.Runnable
    public void run() throws Exception {
        Object objCall;
        try {
            objCall = this.f208059d.call();
        } catch (Exception unused) {
            objCall = null;
        }
        this.f208061f.post(new r(this, this.f208060e, objCall));
    }
}
