package r03;

import java.util.concurrent.CountDownLatch;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public final JSONObject f341287a;

    /* renamed from: b, reason: collision with root package name */
    public final String f341288b;

    /* renamed from: c, reason: collision with root package name */
    public final String f341289c;

    /* renamed from: d, reason: collision with root package name */
    public final long f341290d;

    public a(String cmd, JSONObject jsonObject) {
        kotlin.jvm.internal.o.g(cmd, "cmd");
        kotlin.jvm.internal.o.g(jsonObject, "jsonObject");
        this.f341287a = jsonObject;
        this.f341288b = "LiteAppTestCMD";
        this.f341289c = "appId";
        this.f341290d = jsonObject.has("timer") ? jsonObject.getLong("timer") : 0L;
    }

    public abstract void a(CountDownLatch countDownLatch);

    public String toString() {
        String string = this.f341287a.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
