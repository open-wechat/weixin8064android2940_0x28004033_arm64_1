package v55;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Objects;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public final Future[] f378915a = {null};

    /* renamed from: b, reason: collision with root package name */
    public final j f378916b = new k(null);

    /* renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f378917c = new AtomicBoolean(false);

    /* renamed from: d, reason: collision with root package name */
    public volatile i f378918d;

    public Object a() {
        Object obj;
        if (((k) this.f378916b).f378926a.get()) {
            return ((k) this.f378916b).f378927b.get();
        }
        try {
            Future[] futureArr = this.f378915a;
            Future future = futureArr[0];
            if (future != null) {
                return future.get();
            }
            synchronized (futureArr) {
                Objects.requireNonNull(this.f378915a[0]);
                obj = this.f378915a[0].get();
            }
            return obj;
        } catch (Exception e16) {
            m2.e("MicroMsg.AsyncComputedValue", "get() exception(%s) occurs", e16);
            return null;
        }
    }
}
