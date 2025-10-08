package tc3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.PriorityQueue;
import java.util.Queue;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final Queue f363599a;

    /* renamed from: b, reason: collision with root package name */
    public static final b f363600b;

    static {
        e eVar = new e();
        f363599a = new PriorityQueue(11, d.f363598d);
        a aVar = new a();
        b bVar = new b();
        f363600b = bVar;
        m2.j("MicroMsg.Nfc.NfcDispatchLogic", "<init>", null);
        eVar.a(aVar);
        eVar.a(bVar);
    }

    public final void a(c processor) {
        o.g(processor, "processor");
        m2.j("MicroMsg.Nfc.NfcDispatchLogic", "addProcessor, processor: " + processor.getName(), null);
        f363599a.add(processor);
    }
}
