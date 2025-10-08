package ws4;

import com.tencent.mm.sdk.event.pending.PendingEventNotifier;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class c extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ PendingEventNotifier f416941d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(PendingEventNotifier pendingEventNotifier) {
        super(0);
        this.f416941d = pendingEventNotifier;
    }

    @Override // di5.a
    public Object invoke() {
        PendingEventNotifier pendingEventNotifier = this.f416941d;
        pendingEventNotifier.f181896g.getLifecycle().a(pendingEventNotifier);
        return f0.f319900a;
    }
}
