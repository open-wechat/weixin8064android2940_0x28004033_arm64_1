package com.tencent.mm.plugin.appbrand.widget.recent;

import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.plugin.appbrand.appusage.b6;
import com.tencent.mm.plugin.appbrand.appusage.x5;
import com.tencent.mm.plugin.appbrand.appusage.y5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class h extends d implements y5 {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y5 f86708g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(y5 delegate) {
        super(delegate);
        kotlin.jvm.internal.o.g(delegate, "delegate");
        this.f86708g = delegate;
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.y5
    public int Fc(String str, int i16, boolean z16) {
        if (str == null || str.length() == 0) {
            return -1;
        }
        if (!Z1(str, i16)) {
            return ((y5) this.f86681d).Fc(str, i16, z16);
        }
        m2.j("MicroMsg.AppBrandCollectionStorageWithCache", "isCollection reorder", null);
        p1 p1Var = q0.f86761a;
        List listT0 = ph5.n0.T0(Ng(p1Var.f86758b, p1Var.f86759c));
        ArrayList arrayList = (ArrayList) listT0;
        Iterator it = arrayList.iterator();
        int i17 = 0;
        while (true) {
            if (!it.hasNext()) {
                i17 = -1;
                break;
            }
            LocalUsageInfo localUsageInfo = (LocalUsageInfo) it.next();
            if (kotlin.jvm.internal.o.b(localUsageInfo.f71954d, str) && localUsageInfo.f71956f == i16) {
                break;
            }
            i17++;
        }
        if (i17 < 0) {
            return -1;
        }
        m2.j("MicroMsg.AppBrandCollectionStorageWithCache", "addCollection exist, remove and insert: " + str + " atPos:" + i17, null);
        arrayList.add((LocalUsageInfo) arrayList.remove(i17));
        return mo102if(listT0, 0) ? 0 : -1;
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.y5
    public boolean Ff(String str, int i16) {
        return this.f86708g.Ff(str, i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.y5
    public boolean N1(String str, int i16) {
        return this.f86708g.N1(str, i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.y5
    public List Ng(int i16, x5 x5Var) {
        return (List) o(Integer.valueOf(i16), x5Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.y5
    public int P6() {
        return this.f86708g.P6();
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.y5
    public boolean Z1(String str, int i16) {
        return this.f86708g.Z1(str, i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.y5
    public List Zc(int i16, x5 x5Var, int i17) {
        return this.f86708g.Zc(i16, x5Var, i17);
    }

    @Override // ht4.j0
    public void add(String str, ht4.o0 o0Var) {
        this.f86708g.add(str, o0Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.d
    public void f(ht4.o0 listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        ((y5) this.f86681d).add(listener);
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.y5
    public int getCount() {
        return this.f86708g.getCount();
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.y5
    /* renamed from: if */
    public boolean mo102if(List list, int i16) {
        return this.f86708g.mo102if(list, i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.d
    public void l(String str, ht4.u0 eventData) {
        kotlin.jvm.internal.o.g(eventData, "eventData");
        zq.g.b(b6.class, new g(str, eventData));
    }

    @Override // com.tencent.mm.plugin.appbrand.appusage.y5
    public int mb(String str, int i16) {
        if (str == null || str.length() == 0) {
            return -1;
        }
        if (!Z1(str, i16)) {
            return ((y5) this.f86681d).mb(str, i16);
        }
        m2.j("MicroMsg.AppBrandCollectionStorageWithCache", "isCollection reorder", null);
        p1 p1Var = q0.f86761a;
        List listT0 = ph5.n0.T0(Ng(p1Var.f86758b, p1Var.f86759c));
        ArrayList arrayList = (ArrayList) listT0;
        Iterator it = arrayList.iterator();
        int i17 = 0;
        while (true) {
            if (!it.hasNext()) {
                i17 = -1;
                break;
            }
            LocalUsageInfo localUsageInfo = (LocalUsageInfo) it.next();
            if (kotlin.jvm.internal.o.b(localUsageInfo.f71954d, str) && localUsageInfo.f71956f == i16) {
                break;
            }
            i17++;
        }
        if (i17 < 0) {
            return -1;
        }
        m2.j("MicroMsg.AppBrandCollectionStorageWithCache", "addCollection exist, remove and insert: " + str + " atPos:" + i17, null);
        arrayList.add((LocalUsageInfo) arrayList.remove(i17));
        return mo102if(listT0, 0) ? 0 : -1;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.d
    public Object p(Object[] args) {
        kotlin.jvm.internal.o.g(args, "args");
        Iterator itA = kotlin.jvm.internal.c.a(args);
        y5 y5Var = (y5) this.f86681d;
        kotlin.jvm.internal.b bVar = (kotlin.jvm.internal.b) itA;
        Object next = bVar.next();
        kotlin.jvm.internal.o.e(next, "null cannot be cast to non-null type kotlin.Int");
        List listNg = y5Var.Ng(((Integer) next).intValue(), (x5) bVar.next());
        return listNg == null ? ph5.p0.f327427d : listNg;
    }

    @Override // ht4.j0
    public void remove(ht4.o0 o0Var) {
        if (o0Var != null) {
            q(o0Var);
        }
    }

    @Override // ht4.j0
    public void add(ht4.o0 o0Var) {
        if (o0Var != null) {
            b(o0Var);
        }
    }
}
