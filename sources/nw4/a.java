package nw4;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f314915d;

    public a(Activity activity) {
        this.f314915d = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = mw4.d.f307406a.a(this.f314915d).f307404e.iterator();
        while (it.hasNext()) {
            ow4.a aVar = (ow4.a) ((WeakReference) it.next()).get();
            if (aVar != null) {
                aVar.k(true);
            }
        }
    }
}
