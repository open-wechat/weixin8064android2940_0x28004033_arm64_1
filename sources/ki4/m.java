package ki4;

import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final long f290433a;

    public m(int i16, JSONObject config) {
        kotlin.jvm.internal.o.g(config, "config");
        this.f290433a = config.optLong("minTimestamp");
    }
}
