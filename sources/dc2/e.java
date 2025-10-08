package dc2;

import android.content.Context;
import android.view.View;
import bv4.n0;
import cc2.d7;
import cc2.e8;
import cc2.l8;
import cc2.m8;
import cc2.p8;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.a3;
import di5.p;
import dz0.w6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import md2.k4;
import pp2.f5;
import pp2.z8;
import wq4.kr2;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a */
    public final p8 f209953a;

    /* renamed from: b */
    public final int f209954b;

    /* renamed from: c */
    public final List f209955c;

    /* renamed from: d */
    public e f209956d;

    /* renamed from: e */
    public p f209957e;

    /* renamed from: f */
    public View f209958f;

    public e(p8 helper, int i16) {
        o.g(helper, "helper");
        this.f209953a = helper;
        this.f209954b = i16;
        this.f209955c = new ArrayList();
    }

    public static void e(e eVar, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: disposeRedDot");
        }
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        boolean z17 = z16;
        if (eVar.i()) {
            xc2.e.b(xc2.e.f422337a, eVar.g(), z17, false, 4, null);
            eVar.j();
        }
    }

    public final void a(e item) {
        o.g(item, "item");
        f().add(item);
    }

    public final void b() {
        for (e eVar : f()) {
            eVar.f209956d = this;
            eVar.b();
        }
    }

    public final boolean c() {
        if (!l()) {
            return false;
        }
        if (i()) {
            com.tencent.mm.plugin.finder.extension.reddot.a aVar = (com.tencent.mm.plugin.finder.extension.reddot.a) xc2.e.f422337a.g(g()).getValue();
            if (aVar != null && aVar.f99557a) {
                return true;
            }
        }
        Iterator it = f().iterator();
        while (it.hasNext()) {
            if (((e) it.next()).c()) {
                return true;
            }
        }
        return false;
    }

    public final void d() {
        for (e eVar : f()) {
            xc2.e eVar2 = xc2.e.f422337a;
            if (eVar2.a(eVar.g()) && eVar.i()) {
                xc2.e.b(eVar2, eVar.g(), true, false, 4, null);
                eVar.j();
            }
        }
    }

    public List f() {
        return this.f209955c;
    }

    public abstract String g();

    public final x0 h() {
        d7 d7Var;
        int i16 = this.f209954b;
        p8 p8Var = this.f209953a;
        if (i16 == 1) {
            l8 l8Var = p8Var.f22527g;
            if (l8Var != null) {
                return l8Var.f22421a;
            }
            return null;
        }
        e8 e8Var = p8Var.f22525f;
        if (e8Var == null || (d7Var = e8Var.f22200a) == null) {
            return null;
        }
        return ((m8) d7Var).c();
    }

    public final boolean i() {
        z8 z8VarKe = ((w6) ((f5) n0.c(f5.class))).ke();
        String strG = g();
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        Iterator it = z8.O0(z8VarKe, strG, np2.c.e(context), true, false, 8, null).iterator();
        while (it.hasNext()) {
            LinkedList<kr2> show_infos = ((ra) it.next()).field_ctrInfo.f404137g;
            o.f(show_infos, "show_infos");
            for (kr2 kr2Var : show_infos) {
                if (o.b(kr2Var.f403377i, g()) && kr2Var.f403376h == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void j() {
        e eVar = this.f209956d;
        if (eVar == null || eVar.c()) {
            return;
        }
        View view = eVar.f209958f;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/model/MoreActionItem", "hideParentRedDotsIfNeeded", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/moreaction/model/MoreActionItem", "hideParentRedDotsIfNeeded", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        p pVar = eVar.f209957e;
        if (pVar != null) {
            Context context = a3.f181960a;
            o.f(context, "getContext(...)");
            pVar.invoke(new com.tencent.mm.plugin.finder.extension.reddot.a(false, null, null, np2.c.e(context)), Boolean.FALSE);
        }
        eVar.j();
    }

    public final boolean k() {
        return this.f209954b == 0;
    }

    public abstract boolean l();

    public final boolean m() {
        k4 k4Var = k4.f304092a;
        return k4Var.A1() && !k4Var.B1();
    }

    public final void n() {
        if (c()) {
            xc2.e.f422337a.k(this.f209953a.f22521d, g(), new d(this));
            return;
        }
        View view = this.f209958f;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/model/MoreActionItem", "registerRedDot", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/moreaction/model/MoreActionItem", "registerRedDot", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        p pVar = this.f209957e;
        if (pVar != null) {
            Context context = a3.f181960a;
            o.f(context, "getContext(...)");
            pVar.invoke(new com.tencent.mm.plugin.finder.extension.reddot.a(false, null, null, np2.c.e(context)), Boolean.FALSE);
        }
    }
}
