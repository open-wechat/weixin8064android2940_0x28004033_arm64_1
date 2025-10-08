package u5;

import java.util.concurrent.ExecutionException;

/* loaded from: classes11.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final b f369923d;

    /* renamed from: e, reason: collision with root package name */
    public final String f369924e;

    /* renamed from: f, reason: collision with root package name */
    public final ma.a f369925f;

    public d(b bVar, String str, ma.a aVar) {
        this.f369923d = bVar;
        this.f369924e = str;
        this.f369925f = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zBooleanValue;
        try {
            zBooleanValue = ((Boolean) this.f369925f.get()).booleanValue();
        } catch (InterruptedException | ExecutionException unused) {
            zBooleanValue = true;
        }
        this.f369923d.d(this.f369924e, zBooleanValue);
    }
}
