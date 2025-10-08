package dh5;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f211598a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final int f211599b;

    public b(int i16) {
        if ((i16 >>> 24) < 2) {
            throw new IllegalArgumentException("[WeakViewMap] argument tagKey must pass an application specific resource id.");
        }
        this.f211599b = i16;
    }

    public final Object a(View view) {
        if (view == null) {
            return null;
        }
        b();
        b();
        Iterator it = this.f211598a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference != null && weakReference.get() == view) {
                Object tag = view.getTag(this.f211599b);
                if (tag != null) {
                    return tag;
                }
            }
        }
        return null;
    }

    public final void b() {
        Iterator it = this.f211598a.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference == null || weakReference.get() == null) {
                it.remove();
            }
        }
    }

    public final void c(View view, Object obj) {
        int i16;
        if (view == null) {
            return;
        }
        b();
        b();
        b();
        ArrayList arrayList = this.f211598a;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            i16 = this.f211599b;
            if (!zHasNext) {
                break;
            }
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference != null && weakReference.get() == view) {
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    WeakReference weakReference2 = (WeakReference) it5.next();
                    if (weakReference2 != null && weakReference2.get() == view) {
                        it5.remove();
                    }
                }
                if (view.getTag(i16) != null) {
                    view.setTag(i16, null);
                }
            }
        }
        view.setTag(i16, obj);
        arrayList.add(new WeakReference(view));
    }
}
