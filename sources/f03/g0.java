package f03;

import android.content.Context;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes12.dex */
public final class g0 extends d {
    @Override // f03.d
    public Context a() {
        Iterator it = ((ArrayList) h0.f224832h).iterator();
        while (it.hasNext()) {
            i40.w wVar = (i40.w) it.next();
            if (((f0) wVar).f224819a) {
                d dVar = ((f0) wVar).f224820b;
                if (dVar != null) {
                    return dVar.a();
                }
                return null;
            }
        }
        return null;
    }

    @Override // f03.d
    public View b() {
        WeakReference weakReference = h0.f224828d;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }
}
