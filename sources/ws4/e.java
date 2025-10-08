package ws4;

import com.tencent.mm.sdk.event.pending.PendingEventNotifier;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class e extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ PendingEventNotifier f416943d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(PendingEventNotifier pendingEventNotifier) {
        super(0);
        this.f416943d = pendingEventNotifier;
    }

    @Override // di5.a
    public Object invoke() {
        PendingEventNotifier pendingEventNotifier = this.f416943d;
        d dVar = new d(pendingEventNotifier);
        if (o.b(pendingEventNotifier.f181894e, at4.g.MainThread)) {
            return new q3(ee5.b.b(), dVar);
        }
        ConcurrentHashMap concurrentHashMap = ee5.b.f220768e;
        String str = pendingEventNotifier.f181894e;
        ee5.b bVarA = (ee5.b) concurrentHashMap.get(str);
        if (bVarA == null) {
            bVarA = ee5.b.a(str);
        }
        return new q3(bVarA, dVar);
    }
}
