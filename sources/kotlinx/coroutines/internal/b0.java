package kotlinx.coroutines.internal;

import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.f3;

/* loaded from: classes12.dex */
public abstract class b0 {

    /* renamed from: a */
    public static final f3 f293133a;

    static {
        String property;
        Object next;
        int i16 = n0.f293160a;
        f3 f3VarCreateDispatcher = null;
        try {
            property = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null) {
            Boolean.parseBoolean(property);
        }
        List listV = vk5.d0.v(vk5.v.a(a0.a()));
        Iterator it = listV.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int loadPriority = ((z) next).getLoadPriority();
                do {
                    Object next2 = it.next();
                    int loadPriority2 = ((z) next2).getLoadPriority();
                    if (loadPriority < loadPriority2) {
                        next = next2;
                        loadPriority = loadPriority2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        z zVar = (z) next;
        if (zVar == null) {
            throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
        }
        try {
            f3VarCreateDispatcher = zVar.createDispatcher(listV);
        } catch (Throwable unused2) {
            zVar.hintOnError();
        }
        if (f3VarCreateDispatcher != null) {
            f293133a = f3VarCreateDispatcher;
            return;
        }
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }
}
