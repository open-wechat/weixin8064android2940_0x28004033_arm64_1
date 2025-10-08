package pg;

import android.app.Application;
import com.tencent.matrix.lifecycle.p;
import com.tencent.matrix.lifecycle.q;
import com.tencent.matrix.lifecycle.supervisor.j0;
import java.util.HashSet;
import java.util.Iterator;
import ph5.p0;

/* loaded from: classes11.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final Application f326952a;

    /* renamed from: b, reason: collision with root package name */
    public xh.c f326953b;

    /* renamed from: c, reason: collision with root package name */
    public q f326954c = new q(new j0(false, false, p0.f327427d), false, false, new p(null, 0, 0, null, null, 31, null), false);

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f326955d = new HashSet();

    public c(Application application) {
        if (application == null) {
            throw new RuntimeException("matrix init, application is null");
        }
        this.f326952a = application;
    }

    public c a(xh.b bVar) {
        String strB = bVar.b();
        HashSet hashSet = this.f326955d;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (strB.equals(((xh.b) it.next()).b())) {
                throw new RuntimeException(String.format("plugin with tag %s is already exist", strB));
            }
        }
        hashSet.add(bVar);
        return this;
    }
}
