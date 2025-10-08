package ei;

import android.widget.Toast;

/* loaded from: classes11.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Toast f221365d;

    public c(e eVar, Toast toast) {
        this.f221365d = toast;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f221365d.cancel();
    }
}
