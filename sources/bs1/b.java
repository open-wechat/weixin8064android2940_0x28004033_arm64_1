package bs1;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final List f17721a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final int f17722b;

    public b(int i16) {
        if ((i16 >>> 24) < 2) {
            throw new IllegalArgumentException("[WeakViewMap] argument tagKey must pass an application specific resource id.");
        }
        this.f17722b = i16;
    }

    public final void a() {
        Iterator it = ((ArrayList) this.f17721a).iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference == null || weakReference.get() == null) {
                it.remove();
            }
        }
    }

    public boolean b(View view) {
        if (view == null) {
            return false;
        }
        a();
        Iterator it = ((ArrayList) this.f17721a).iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference != null && weakReference.get() == view) {
                return true;
            }
        }
        return false;
    }

    public Object c(View view) {
        Object tag;
        if (view == null) {
            return null;
        }
        a();
        if (!b(view) || (tag = view.getTag(this.f17722b)) == null) {
            return null;
        }
        return tag;
    }
}
