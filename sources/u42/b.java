package u42;

import ah0.v;
import android.content.Intent;
import android.view.View;
import androidx.lifecycle.j1;
import c75.r;
import c75.s0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes2.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final r f369878a;

    /* renamed from: b, reason: collision with root package name */
    public final List f369879b;

    /* renamed from: c, reason: collision with root package name */
    public final String f369880c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f369881d;

    public b(r convert, List controllerTypeList) {
        o.g(convert, "convert");
        o.g(controllerTypeList, "controllerTypeList");
        this.f369878a = convert;
        this.f369879b = controllerTypeList;
        this.f369880c = "Finder.ConvertControllerHandler";
        this.f369881d = new HashMap();
    }

    public final Object a(s0 holder, Class ctrl) {
        o.g(holder, "holder");
        o.g(ctrl, "ctrl");
        g gVarC = c(holder);
        if (gVarC != null) {
            return gVarC.b(ctrl);
        }
        return null;
    }

    public final void b(s0 s0Var) {
        g gVarC = c(s0Var);
        if (gVarC != null) {
            m2.s(this.f369880c, "destroyStore " + gVarC.hashCode(), null);
            HashSet hashSet = gVarC.f369885d;
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((c) it.next()).L3();
            }
            StringBuilder sb6 = new StringBuilder("clear ");
            f fVar = gVarC.f369886e;
            sb6.append(fVar.size());
            sb6.append(", ");
            sb6.append(hashSet.size());
            m2.j("Finder.FinderFeedControllerStore", sb6.toString(), null);
            try {
                hashSet.clear();
                fVar.clear();
            } catch (Exception e16) {
                j42.c.a(e16, "FinderFeedControllerStore clear");
            }
            gVarC.f369890i = null;
            gVarC.f369889h = null;
            gVarC.f369891m = null;
            this.f369881d.remove(s0Var);
        }
    }

    public final g c(s0 s0Var) {
        return (g) this.f369881d.get(s0Var);
    }

    public final void d(s0 holder, BaseFinderFeed item, int i16, int i17, boolean z16, List list) {
        HashSet hashSet;
        o.g(holder, "holder");
        o.g(item, "item");
        if (z16) {
            g gVarC = c(holder);
            if (gVarC != null) {
                gVarC.f369889h = item;
                Iterator it = gVarC.f369885d.iterator();
                while (it.hasNext()) {
                    ((c) it.next()).E3(list);
                }
                return;
            }
            return;
        }
        g gVarC2 = c(holder);
        String str = this.f369880c;
        if (gVarC2 != null) {
            m2.s(str, "createStore oldStore:" + gVarC2.hashCode(), null);
            b(holder);
        }
        g gVar = new g();
        gVar.f369891m = this.f369878a;
        gVar.f369890i = holder;
        gVar.f369889h = item;
        this.f369881d.put(holder, gVar);
        m2.j(str, "createStore store:" + gVar.hashCode() + ", holder:" + holder.hashCode() + ", item:" + v.t(item.getItemId()), null);
        Iterator it5 = this.f369879b.iterator();
        while (true) {
            boolean zHasNext = it5.hasNext();
            hashSet = gVar.f369885d;
            if (!zHasNext) {
                break;
            }
            Class cls = (Class) it5.next();
            hashSet.add((c) new j1(gVar.getViewModel(), new d(gVar)).b(gVar.c(cls), cls));
        }
        Iterator it6 = hashSet.iterator();
        while (it6.hasNext()) {
            ((c) it6.next()).C3();
        }
    }

    public final void e(s0 holder, View view, Intent intent) {
        HashSet hashSet;
        o.g(holder, "holder");
        o.g(view, "view");
        g gVarC = c(holder);
        if (gVarC == null || (hashSet = gVarC.f369885d) == null) {
            return;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((c) it.next()).F3(view, intent);
        }
    }

    public final void f(s0 holder, int i16, int i17, boolean z16) {
        o.g(holder, "holder");
        g gVarC = c(holder);
        if (gVarC != null) {
            x0 x0Var = gVarC.f369888g;
            if (x0Var != null) {
                y0.c(x0Var, null);
            }
            gVarC.f369888g = null;
            Iterator it = gVarC.f369885d.iterator();
            while (it.hasNext()) {
                ((c) it.next()).I3();
            }
        }
    }

    public final void g(s0 holder, g42.f ev5) {
        HashSet hashSet;
        o.g(holder, "holder");
        o.g(ev5, "ev");
        g gVarC = c(holder);
        if (gVarC == null || (hashSet = gVarC.f369885d) == null) {
            return;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((c) it.next()).J3(ev5);
        }
    }

    public final void h(s0 holder, g42.f ev5) {
        HashSet hashSet;
        o.g(holder, "holder");
        o.g(ev5, "ev");
        g gVarC = c(holder);
        if (gVarC == null || (hashSet = gVarC.f369885d) == null) {
            return;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((c) it.next()).K3(ev5);
        }
    }
}
