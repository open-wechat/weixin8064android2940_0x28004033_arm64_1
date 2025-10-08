package at4;

import com.tencent.mm.sdk.observer.MvvmObserverOwner$LifecycleBoundObserver;
import de5.j;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class f implements j {

    /* renamed from: d */
    public final /* synthetic */ MvvmObserverOwner$LifecycleBoundObserver f9177d;

    /* renamed from: e */
    public final /* synthetic */ List f9178e;

    /* renamed from: f */
    public final /* synthetic */ g f9179f;

    public f(MvvmObserverOwner$LifecycleBoundObserver mvvmObserverOwner$LifecycleBoundObserver, List list, g gVar) {
        this.f9177d = mvvmObserverOwner$LifecycleBoundObserver;
        this.f9178e = list;
        this.f9179f = gVar;
    }

    @Override // de5.f
    public boolean a() {
        return false;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return this.f9179f.getLogTag();
    }

    @Override // java.lang.Runnable
    public void run() {
        MvvmObserverOwner$LifecycleBoundObserver mvvmObserverOwner$LifecycleBoundObserver = this.f9177d;
        if (mvvmObserverOwner$LifecycleBoundObserver.b()) {
            Iterator it = this.f9178e.iterator();
            while (it.hasNext()) {
                mvvmObserverOwner$LifecycleBoundObserver.f181916e.onChanged(it.next());
            }
        }
    }
}
