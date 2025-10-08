package u5;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import t5.j0;
import t5.p0;
import t5.t0;

/* loaded from: classes11.dex */
public class h extends p0 {

    /* renamed from: i */
    public static final String f369939i = t5.a0.e("WorkContinuationImpl");

    /* renamed from: a */
    public final w f369940a;

    /* renamed from: b */
    public final String f369941b;

    /* renamed from: c */
    public final t5.n f369942c;

    /* renamed from: d */
    public final List f369943d;

    /* renamed from: e */
    public final List f369944e;

    /* renamed from: f */
    public final List f369945f = new ArrayList();

    /* renamed from: g */
    public boolean f369946g;

    /* renamed from: h */
    public j0 f369947h;

    public h(w wVar, String str, t5.n nVar, List list, List list2) {
        this.f369940a = wVar;
        this.f369941b = str;
        this.f369942c = nVar;
        this.f369943d = list;
        this.f369944e = new ArrayList(list.size());
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                h hVar = (h) it.next();
                ((ArrayList) this.f369945f).addAll(hVar.f369945f);
            }
        }
        for (int i16 = 0; i16 < list.size(); i16++) {
            String string = ((t0) list.get(i16)).f361522a.toString();
            ((ArrayList) this.f369944e).add(string);
            ((ArrayList) this.f369945f).add(string);
        }
    }

    public static boolean b(h hVar, Set set) {
        set.addAll(hVar.f369944e);
        Set setC = c(hVar);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (((HashSet) setC).contains((String) it.next())) {
                return true;
            }
        }
        set.removeAll(hVar.f369944e);
        return false;
    }

    public static Set c(h hVar) {
        HashSet hashSet = new HashSet();
        hVar.getClass();
        return hashSet;
    }

    public j0 a() {
        if (this.f369946g) {
            t5.a0.c().f(f369939i, String.format("Already enqueued work ids (%s)", TextUtils.join(", ", this.f369944e)), new Throwable[0]);
        } else {
            d6.e eVar = new d6.e(this);
            ((f6.c) this.f369940a.f369967d).a(eVar);
            this.f369947h = eVar.f208238e;
        }
        return this.f369947h;
    }
}
