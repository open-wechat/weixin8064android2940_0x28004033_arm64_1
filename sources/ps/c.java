package ps;

import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.UUID;
import kotlin.jvm.internal.o;
import ys.l;

/* loaded from: classes7.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f330418a;

    /* renamed from: b, reason: collision with root package name */
    public final qn4.a f330419b;

    /* renamed from: c, reason: collision with root package name */
    public final WeakReference f330420c;

    /* renamed from: d, reason: collision with root package name */
    public final l f330421d;

    public c(String fromUsername, String toUsername, qn4.a prepareMsgXmlObj, WeakReference flowApiRef, l lVar) {
        o.g(fromUsername, "fromUsername");
        o.g(toUsername, "toUsername");
        o.g(prepareMsgXmlObj, "prepareMsgXmlObj");
        o.g(flowApiRef, "flowApiRef");
        this.f330418a = toUsername;
        this.f330419b = prepareMsgXmlObj;
        this.f330420c = flowApiRef;
        this.f330421d = lVar;
        o.f(UUID.randomUUID().toString(), "toString(...)");
        new LinkedHashMap();
    }
}
