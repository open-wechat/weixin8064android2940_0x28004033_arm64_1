package ut0;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes9.dex */
public class c {

    /* renamed from: b, reason: collision with root package name */
    public static final q3 f375564b = new q3(Looper.getMainLooper());

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f375565a = new ConcurrentHashMap(64);

    public void a(b bVar) {
        for (Map.Entry entry : this.f375565a.entrySet()) {
            Object key = entry.getKey();
            Looper looper = entry.getValue() instanceof Looper ? (Looper) entry.getValue() : null;
            a aVar = new a(this, bVar, key);
            if (looper != null) {
                new q3(looper).post(aVar);
            } else {
                f375564b.post(aVar);
            }
        }
    }
}
