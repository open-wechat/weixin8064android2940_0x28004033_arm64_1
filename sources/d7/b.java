package d7;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes15.dex */
public class b extends Thread {

    /* renamed from: f, reason: collision with root package name */
    public final Context f208453f;

    /* renamed from: d, reason: collision with root package name */
    public final Object f208451d = new Object();

    /* renamed from: e, reason: collision with root package name */
    public final Object f208452e = new Object();

    /* renamed from: g, reason: collision with root package name */
    public volatile boolean f208454g = false;

    /* renamed from: h, reason: collision with root package name */
    public List f208455h = new ArrayList();

    public b(Context context) {
        this.f208453f = context;
    }

    public void a(a aVar) {
        synchronized (this.f208451d) {
            aVar.f208449h = aVar.f208444c + c.c(this.f208453f).d(aVar.f208442a);
            aVar.f208447f = 0L;
            synchronized (this.f208452e) {
                if (((ArrayList) this.f208455h).size() > 0) {
                    ((a) ((ArrayList) this.f208455h).get(0)).f208448g = false;
                }
                ((ArrayList) this.f208455h).add(0, aVar);
            }
            try {
                this.f208451d.notify();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x01e6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01e1 A[SYNTHETIC] */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 539
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d7.b.run():void");
    }
}
