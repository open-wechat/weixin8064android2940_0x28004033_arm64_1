package ke;

import android.content.Context;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class y0 extends le.b {
    @Override // le.b
    public View a() {
        WeakReference weakReference = z0.f288741g;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // le.b
    public Context b() {
        Iterator it = ((ArrayList) z0.f288745k).iterator();
        while (it.hasNext()) {
            v0 v0Var = (v0) it.next();
            if (v0Var.f288708a) {
                le.b bVar = v0Var.f288709b;
                if (bVar != null) {
                    return bVar.b();
                }
                return null;
            }
        }
        return null;
    }
}
