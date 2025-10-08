package at4;

import com.tencent.mm.sdk.observer.MvvmObserverOwner$LifecycleBoundObserver;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes9.dex */
public final class e extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MvvmObserverOwner$LifecycleBoundObserver f9175d;

    /* renamed from: e */
    public final /* synthetic */ List f9176e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(MvvmObserverOwner$LifecycleBoundObserver mvvmObserverOwner$LifecycleBoundObserver, List list) {
        super(0);
        this.f9175d = mvvmObserverOwner$LifecycleBoundObserver;
        this.f9176e = list;
    }

    @Override // di5.a
    public Object invoke() {
        MvvmObserverOwner$LifecycleBoundObserver mvvmObserverOwner$LifecycleBoundObserver = this.f9175d;
        if (mvvmObserverOwner$LifecycleBoundObserver.b()) {
            Iterator it = this.f9176e.iterator();
            while (it.hasNext()) {
                mvvmObserverOwner$LifecycleBoundObserver.f181916e.onChanged(it.next());
            }
        }
        return f0.f319900a;
    }
}
