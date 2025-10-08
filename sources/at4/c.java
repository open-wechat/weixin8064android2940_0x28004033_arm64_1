package at4;

import androidx.lifecycle.y;
import com.tencent.mm.sdk.observer.MvvmObserverOwner$LifecycleBoundObserver;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes9.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MvvmObserverOwner$LifecycleBoundObserver f9172d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f9173e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(MvvmObserverOwner$LifecycleBoundObserver mvvmObserverOwner$LifecycleBoundObserver, g gVar) {
        super(0);
        this.f9172d = mvvmObserverOwner$LifecycleBoundObserver;
        this.f9173e = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        MvvmObserverOwner$LifecycleBoundObserver mvvmObserverOwner$LifecycleBoundObserver = this.f9172d;
        boolean zB = mvvmObserverOwner$LifecycleBoundObserver.b();
        y yVar = mvvmObserverOwner$LifecycleBoundObserver.f181915d;
        if (zB) {
            yVar.getLifecycle().a(mvvmObserverOwner$LifecycleBoundObserver);
        } else {
            m2.e(this.f9173e.getLogTag(), "attachObserver fail, lifecycle is destroyed owner:" + yVar.hashCode() + " observer:" + mvvmObserverOwner$LifecycleBoundObserver.f181916e.hashCode(), null);
        }
        return f0.f319900a;
    }
}
