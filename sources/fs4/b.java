package fs4;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final long f233179d;

    /* renamed from: e, reason: collision with root package name */
    public final a f233180e;

    /* renamed from: f, reason: collision with root package name */
    public final Map f233181f;

    public b(long j16, Map sdkParams, a callback) {
        kotlin.jvm.internal.o.g(sdkParams, "sdkParams");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f233179d = j16;
        this.f233180e = callback;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(sdkParams);
        this.f233181f = linkedHashMap;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f233180e.a(this.f233179d, this.f233181f);
    }
}
