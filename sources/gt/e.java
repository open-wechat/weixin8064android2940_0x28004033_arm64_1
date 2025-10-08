package gt;

import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.UUID;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f255622a;

    /* renamed from: b, reason: collision with root package name */
    public final long f255623b;

    /* renamed from: c, reason: collision with root package name */
    public final String f255624c;

    /* renamed from: d, reason: collision with root package name */
    public final qn4.a f255625d;

    /* renamed from: e, reason: collision with root package name */
    public final WeakReference f255626e;

    /* renamed from: f, reason: collision with root package name */
    public String f255627f;

    public e(String fromUsername, String toUsername, long j16, String msgTalker, qn4.a msgXmlObj, WeakReference flowApiRef) {
        o.g(fromUsername, "fromUsername");
        o.g(toUsername, "toUsername");
        o.g(msgTalker, "msgTalker");
        o.g(msgXmlObj, "msgXmlObj");
        o.g(flowApiRef, "flowApiRef");
        this.f255622a = toUsername;
        this.f255623b = j16;
        this.f255624c = msgTalker;
        this.f255625d = msgXmlObj;
        this.f255626e = flowApiRef;
        String string = UUID.randomUUID().toString();
        o.f(string, "toString(...)");
        this.f255627f = string;
        new LinkedHashMap();
    }
}
