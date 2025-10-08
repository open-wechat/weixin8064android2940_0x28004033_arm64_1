package ws4;

import com.tencent.mm.sdk.event.pending.UIPendingEventNotifier;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class h extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ UIPendingEventNotifier f416946d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(UIPendingEventNotifier uIPendingEventNotifier) {
        super(0);
        this.f416946d = uIPendingEventNotifier;
    }

    @Override // di5.a
    public Object invoke() {
        UIPendingEventNotifier uIPendingEventNotifier = this.f416946d;
        uIPendingEventNotifier.f181907f.getLifecycle().a(uIPendingEventNotifier);
        return f0.f319900a;
    }
}
