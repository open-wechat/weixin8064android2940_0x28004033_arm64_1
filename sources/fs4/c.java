package fs4;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public final q3 f233189a = new q3(Looper.getMainLooper());

    /* renamed from: b, reason: collision with root package name */
    public final Map f233190b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final List f233191c = new ArrayList();

    public final void a(long j16, Map params, a callback) {
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(callback, "callback");
        synchronized (this.f233191c) {
            ((ArrayList) this.f233191c).add(Long.valueOf(j16));
        }
        this.f233189a.postDelayed(new b(j16, params, callback), 5000L);
    }

    public final Map b(long j16) {
        LinkedHashMap linkedHashMap;
        synchronized (this.f233190b) {
            Map map = (Map) ((LinkedHashMap) this.f233190b).get(Long.valueOf(j16));
            if (map != null) {
                linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(map);
            } else {
                linkedHashMap = null;
            }
        }
        return linkedHashMap;
    }
}
