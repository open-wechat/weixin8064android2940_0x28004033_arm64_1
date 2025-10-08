package com.tencent.mm.ui.conversation;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ListView;
import com.tencent.mm.sdk.event.IListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class q implements rt.e0, ht4.x0, nt0.i8 {

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.network.s0 f195099i;

    /* renamed from: m, reason: collision with root package name */
    public IListener f195100m;

    /* renamed from: n, reason: collision with root package name */
    public IListener f195101n;

    /* renamed from: o, reason: collision with root package name */
    public Context f195102o;

    /* renamed from: p, reason: collision with root package name */
    public ListView f195103p;

    /* renamed from: q, reason: collision with root package name */
    public View f195104q;

    /* renamed from: d, reason: collision with root package name */
    public final List f195094d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final List f195095e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final List f195096f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final List f195097g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final List f195098h = new LinkedList();

    /* renamed from: r, reason: collision with root package name */
    public boolean f195105r = false;

    /* renamed from: s, reason: collision with root package name */
    public boolean f195106s = false;

    /* renamed from: t, reason: collision with root package name */
    public boolean f195107t = false;

    @Override // nt0.i8
    public void Q() {
        h();
    }

    @Override // rt.e0
    public void U(String str) {
        if (!rg0.j1.a() || rg0.m.s()) {
            return;
        }
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if ((str == null ? "" : str).length() <= 0 || !str.equals(nt0.w1.s())) {
            return;
        }
        h();
    }

    public final void a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((yp4.b) it.next()).a();
        }
        list.clear();
    }

    public final void b(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((yp4.b) it.next()).e();
        }
    }

    public void c() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BannerHelper", "releaseBanner", null);
        if (this.f195107t) {
            this.f195107t = false;
            e(this.f195094d);
            e(this.f195095e);
            e(this.f195096f);
            e(this.f195097g);
            if (rg0.j1.a()) {
                ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                com.tencent.mm.modelavatar.b1.da().f66469a.j(this);
            }
            if (rg0.j1.a()) {
                nt0.n8.b().q().e(this);
            }
        }
    }

    public final boolean d(List list, boolean z16) {
        Iterator it = list.iterator();
        boolean z17 = false;
        while (it.hasNext()) {
            yp4.b bVar = (yp4.b) it.next();
            if (bVar.j()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BannerHelper", "refreshAndReturnIsVisible[true] :%s, checkAll:%b, isVisible:%b, hc:%d", bVar, Boolean.valueOf(z16), Boolean.valueOf(bVar.h()), Integer.valueOf(hashCode()));
                z17 = true;
                if (!z16) {
                    return true;
                }
            } else if (bVar.h()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BannerHelper", "refreshAndReturnIsVisible[false] but visible :%s, checkAll:%b, hc:%d", bVar, Boolean.valueOf(z16), Integer.valueOf(hashCode()));
            }
        }
        return z17;
    }

    public final void e(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((yp4.b) it.next()).k();
        }
    }

    public final void f(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LinearLayout linearLayout = ((yp4.b) it.next()).f438413h;
            if (linearLayout != null) {
                this.f195103p.removeHeaderView(linearLayout);
            }
        }
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        if (rg0.j1.a() && y0Var == nt0.n8.b().q()) {
            int iO1 = com.tencent.mm.sdk.platformtools.x8.o1(obj, 0);
            if (8193 == iO1) {
                h();
            }
            if (42 == iO1) {
                h();
            }
        }
    }

    public void h() {
        if (this.f195105r && this.f195102o != null && rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BannerHelper", "updateBanner, :%d", Integer.valueOf(hashCode()));
            boolean zD = d(this.f195094d, true);
            boolean zD2 = d(this.f195095e, true);
            List list = this.f195096f;
            boolean zD3 = d(list, true);
            List list2 = this.f195097g;
            boolean z16 = zD || zD2 || zD3 || d(list2, true);
            if (zD2) {
                b(list);
                b(list2);
            } else if (zD3) {
                b(list2);
            }
            LinkedList linkedList = new LinkedList();
            for (yp4.b bVar : this.f195098h) {
                if (bVar != null && bVar.h()) {
                    bVar.f438409d = false;
                    bVar.f438410e = false;
                    linkedList.add(bVar);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BannerHelper", "visibleList.size() = %s", Integer.valueOf(linkedList.size()));
            if (linkedList.size() > 0) {
                ((yp4.b) linkedList.getFirst()).f438409d = true;
                ((yp4.b) linkedList.getLast()).f438410e = true;
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    ((yp4.b) it.next()).j();
                }
            }
            if (!z16 || this.f195103p.getVisibility() == 0) {
                return;
            }
            this.f195103p.setVisibility(0);
            View view = this.f195104q;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/conversation/BannerHelper", "updateBanner", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/conversation/BannerHelper", "updateBanner", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
