package at4;

import com.tencent.mm.sdk.observer.MvvmObserverOwner$LifecycleBoundObserver;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes9.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MvvmObserverOwner$LifecycleBoundObserver f9174d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(MvvmObserverOwner$LifecycleBoundObserver mvvmObserverOwner$LifecycleBoundObserver) {
        super(0);
        this.f9174d = mvvmObserverOwner$LifecycleBoundObserver;
    }

    @Override // di5.a
    public Object invoke() {
        MvvmObserverOwner$LifecycleBoundObserver mvvmObserverOwner$LifecycleBoundObserver = this.f9174d;
        mvvmObserverOwner$LifecycleBoundObserver.f181915d.getLifecycle().c(mvvmObserverOwner$LifecycleBoundObserver);
        return f0.f319900a;
    }
}
