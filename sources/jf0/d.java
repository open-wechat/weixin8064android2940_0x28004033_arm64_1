package jf0;

import android.os.SystemClock;
import com.tencent.mars.comm.WakerLock;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public class d {

    /* renamed from: b */
    public final b f279592b;

    /* renamed from: a */
    public volatile boolean f279591a = false;

    /* renamed from: c */
    public final Map f279593c = new HashMap();

    public d(WakerLock wakerLock) {
        this.f279592b = null;
        this.f279592b = new b(wakerLock);
    }

    public String a() {
        Collection<c> collectionValues = ((HashMap) this.f279593c).values();
        StringBuilder sb6 = new StringBuilder();
        boolean z16 = true;
        for (c cVar : collectionValues) {
            if (z16) {
                z16 = false;
            } else {
                sb6.append(',');
            }
            if (cVar.f279590b != 0) {
                sb6.append('{');
                sb6.append(cVar.f279589a);
                sb6.append(',');
                sb6.append(SystemClock.elapsedRealtime() - cVar.f279590b);
                sb6.append('}');
            }
        }
        if (sb6.length() == 0) {
            sb6.append("<empty>");
        }
        return sb6.toString();
    }
}
