package kt4;

import com.tencent.mm.sdk.event.pending.StoragePendingEventNotifier;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f294030d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar) {
        super(0);
        this.f294030d = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        e eVar = this.f294030d;
        return new StoragePendingEventNotifier(50L, eVar.getLogTag(), eVar);
    }
}
