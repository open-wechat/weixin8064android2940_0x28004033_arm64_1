package cd2;

import android.content.res.Resources;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import s00.u0;
import yc2.s1;

/* loaded from: classes9.dex */
public final class s implements u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f23019a;

    public s(u uVar) {
        this.f23019a = uVar;
    }

    @Override // s00.u0
    public void onLiveStatusCallback(long j16, int i16, Object obj) throws Resources.NotFoundException {
        u uVar = this.f23019a;
        uVar.f23023c = i16;
        WeakReference weakReference = uVar.f23024d;
        uVar.s(weakReference != null ? (ImageView) weakReference.get() : null);
        uVar.getClass();
        if (i16 == 1) {
            ConcurrentHashMap concurrentHashMap = ux1.o.P;
            s1 s1Var = s1.f434493e;
            concurrentHashMap.put("live_enter_status", 1L);
        } else {
            ConcurrentHashMap concurrentHashMap2 = ux1.o.P;
            s1 s1Var2 = s1.f434493e;
            concurrentHashMap2.put("live_enter_status", 2L);
        }
    }
}
