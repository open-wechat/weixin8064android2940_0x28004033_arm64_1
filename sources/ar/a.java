package ar;

import android.app.FragmentManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public class a implements Handler.Callback {

    /* renamed from: f, reason: collision with root package name */
    public static final a f8734f = new a();

    /* renamed from: e, reason: collision with root package name */
    public final Map f8736e = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final Handler f8735d = new Handler(Looper.getMainLooper(), this);

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            return false;
        }
        FragmentManager fragmentManager = (FragmentManager) message.obj;
        boolean zIsDestroyed = fragmentManager.isDestroyed();
        Map map = this.f8736e;
        if (!zIsDestroyed) {
            ((HashMap) map).get(fragmentManager);
        }
        ((HashMap) map).remove(fragmentManager);
        return true;
    }
}
