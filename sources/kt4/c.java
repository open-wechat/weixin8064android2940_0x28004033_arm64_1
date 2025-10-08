package kt4;

import ht4.f0;
import java.util.HashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public class c implements ws4.a {

    /* renamed from: a, reason: collision with root package name */
    public final b f294025a;

    /* renamed from: b, reason: collision with root package name */
    public final String f294026b;

    /* renamed from: c, reason: collision with root package name */
    public final String f294027c;

    /* renamed from: d, reason: collision with root package name */
    public f0 f294028d;

    /* renamed from: e, reason: collision with root package name */
    public HashMap f294029e;

    public c(b eventId, String pendingKey, String logTag) {
        o.g(eventId, "eventId");
        o.g(pendingKey, "pendingKey");
        o.g(logTag, "logTag");
        this.f294025a = eventId;
        this.f294026b = pendingKey;
        this.f294027c = logTag;
    }

    @Override // ws4.a
    public String getKey() {
        return this.f294026b;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00df  */
    @Override // ws4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ws4.a mergeEvent(ws4.a r12) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kt4.c.mergeEvent(ws4.a):ws4.a");
    }
}
