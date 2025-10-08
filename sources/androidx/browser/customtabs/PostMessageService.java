package androidx.browser.customtabs;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import p0.d;
import y.e;

/* loaded from: classes11.dex */
public class PostMessageService extends Service {

    /* renamed from: d */
    public final e f5626d = new d(this);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f5626d;
    }
}
