package kotlin.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes6.dex */
public class l0 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f292785a;

    public l0(int i16) {
        this.f292785a = new ArrayList(i16);
    }

    public void a(Object obj) {
        this.f292785a.add(obj);
    }

    public void b(Object obj) {
        if (obj == null) {
            return;
        }
        boolean z16 = obj instanceof Object[];
        ArrayList arrayList = this.f292785a;
        if (z16) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(arrayList, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            arrayList.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        } else {
            if (!(obj instanceof Iterator)) {
                throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
            }
            Iterator it5 = (Iterator) obj;
            while (it5.hasNext()) {
                arrayList.add(it5.next());
            }
        }
    }

    public int c() {
        return this.f292785a.size();
    }

    public Object[] d(Object[] objArr) {
        return this.f292785a.toArray(objArr);
    }
}
