package ka2;

import android.graphics.Bitmap;
import b32.s1;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import kotlinx.coroutines.flow.g3;
import md2.k4;
import ph5.n0;
import qb2.fd;
import qb2.h4;
import vh0.i;
import wa2.k0;
import wq4.fv1;
import wq4.jp1;
import wq4.l35;
import wq4.na4;
import wq4.o76;
import wq4.sq1;
import zd2.d4;
import zd2.p2;
import zd2.t4;
import zd2.v0;
import zd2.x0;

/* loaded from: classes3.dex */
public final class y implements k0 {

    /* renamed from: a */
    public final tb2.e f288002a;

    public y(tb2.e buContext) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        this.f288002a = buContext;
    }

    @Override // wa2.k0
    public void A(Bitmap bitmap) {
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        ((v0) this.f288002a.a(v0.class)).A4 = bitmap;
    }

    @Override // wa2.k0
    public int B() {
        return ((ae2.g) this.f288002a.a(ae2.g.class)).f2623x;
    }

    @Override // wa2.k0
    public boolean C() {
        return ((v0) this.f288002a.a(v0.class)).G4;
    }

    @Override // wa2.k0
    public String D(int i16) {
        return ((p2) this.f288002a.a(p2.class)).G3(i16);
    }

    @Override // wa2.k0
    public boolean E() {
        return ((v0) this.f288002a.a(v0.class)).Q;
    }

    @Override // wa2.k0
    public int F() {
        return ((x0) this.f288002a.a(x0.class)).E3();
    }

    @Override // wa2.k0
    public h4 G() {
        return ((d4) this.f288002a.a(d4.class)).Y;
    }

    @Override // wa2.k0
    public boolean H() {
        return ((v0) this.f288002a.a(v0.class)).f444182m3;
    }

    @Override // wa2.k0
    public void I(boolean z16) {
        ((v0) this.f288002a.a(v0.class)).p6(z16);
    }

    @Override // wa2.k0
    public void J(fd msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        ((t4) this.f288002a.a(t4.class)).f444085f.add(msg);
    }

    @Override // wa2.k0
    public int K() {
        return ((v0) this.f288002a.a(v0.class)).V1;
    }

    @Override // wa2.k0
    public i L() {
        return ((x0) this.f288002a.a(x0.class)).f444319s;
    }

    @Override // wa2.k0
    public boolean M() {
        if (((v0) this.f288002a.a(v0.class)).F) {
            return true;
        }
        m2.s("LiveRoomBuContextAbility", "enableAudienceViewPkBoard false, do not open panel for audience or other users' contributor", null);
        return false;
    }

    @Override // wa2.k0
    public int a() {
        l92.c cVar = (l92.c) ((d4) this.f288002a.a(d4.class)).B.getValue();
        if (cVar != null) {
            return cVar.f296819c;
        }
        return 0;
    }

    @Override // wa2.k0
    public void b(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        s1 s1VarB = b32.h.f11556a.b(((v0) this.f288002a.a(v0.class)).f444185n);
        if (s1VarB != null) {
            k4.f304092a.Z(s1VarB.I0(), new x(callback));
        }
    }

    @Override // wa2.k0
    public boolean c() {
        return ((v0) this.f288002a.a(v0.class)).E;
    }

    @Override // wa2.k0
    public boolean d(int i16) {
        return ((p2) this.f288002a.a(p2.class)).Q3(i16);
    }

    @Override // wa2.k0
    public long e() {
        if (((x0) this.f288002a.a(x0.class)).f444317q != null) {
            return r0.getInteger(1);
        }
        return -1L;
    }

    @Override // wa2.k0
    public Bitmap f() {
        return ((v0) this.f288002a.a(v0.class)).A4;
    }

    @Override // wa2.k0
    public List g() {
        List list = ((d4) this.f288002a.a(d4.class)).f443706s;
        kotlin.jvm.internal.o.f(list, "<get-anchorPkMicUserList>(...)");
        return list;
    }

    @Override // wa2.k0
    public boolean h(String sdkUserId) {
        kotlin.jvm.internal.o.g(sdkUserId, "sdkUserId");
        sq1 sq1VarD3 = ((ae2.g) this.f288002a.a(ae2.g.class)).D3();
        return kotlin.jvm.internal.o.b(sq1VarD3 != null ? sq1VarD3.f410103r : null, sdkUserId);
    }

    @Override // wa2.k0
    public int i() {
        return ((x0) this.f288002a.a(x0.class)).I3();
    }

    @Override // wa2.k0
    public List j() {
        List list = ((d4) this.f288002a.a(d4.class)).f443714w;
        kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
        return list;
    }

    @Override // wa2.k0
    public qa2.k k(String sdkUserId) {
        kotlin.jvm.internal.o.g(sdkUserId, "sdkUserId");
        return ((p2) this.f288002a.a(p2.class)).J3(sdkUserId);
    }

    @Override // wa2.k0
    public int l(xd2.p pVar) {
        String string;
        long j16;
        p2 p2Var = (p2) this.f288002a.a(p2.class);
        if (pVar == null) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        h4 h4Var = ((d4) p2Var.business(d4.class)).Y;
        Object obj = null;
        if (h4Var != null) {
            Iterator it = h4Var.f334443j.iterator();
            while (true) {
                if (it.hasNext()) {
                    LinkedList<o76> list = ((fv1) it.next()).getList(0);
                    kotlin.jvm.internal.o.f(list, "getMembers(...)");
                    for (o76 o76Var : list) {
                        if (kotlin.jvm.internal.o.b(o76Var.getString(1), pVar.f422719a)) {
                            string = o76Var.getString(0);
                            if (string == null) {
                            }
                        }
                    }
                } else {
                    string = pVar.f422721c;
                    if (string == null) {
                    }
                }
            }
            string = "";
        } else {
            string = null;
        }
        h4 h4Var2 = ((d4) p2Var.business(d4.class)).Y;
        if (h4Var2 != null) {
            j16 = 0;
            for (xd2.k kVar : h4Var2.f334439f) {
                boolean zB = kotlin.jvm.internal.o.b(string, kVar.f422671a);
                long j17 = kVar.f422673c;
                if (zB || kotlin.jvm.internal.o.b(pVar.f422719a, kVar.f422672b)) {
                    arrayList.add(Long.valueOf(j17));
                    j16 = j17;
                } else {
                    arrayList.add(Long.valueOf(j17));
                }
            }
        } else {
            j16 = 0;
        }
        Iterator it5 = arrayList.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next = it5.next();
            if (((Number) next).longValue() != 0) {
                obj = next;
                break;
            }
        }
        if (obj == null) {
            return 0;
        }
        List listC0 = n0.C0(arrayList);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = listC0.size();
        int i16 = 1;
        for (int i17 = 0; i17 < size; i17++) {
            if (!linkedHashMap.containsKey(listC0.get(i17))) {
                linkedHashMap.put(listC0.get(i17), Integer.valueOf(i16));
            }
            if (i17 < listC0.size() - 1 && ((Number) listC0.get(i17)).longValue() != ((Number) listC0.get(i17 + 1)).longValue()) {
                i16++;
            }
        }
        Integer num = (Integer) linkedHashMap.get(Long.valueOf(j16));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // wa2.k0
    public boolean m() {
        return ((Boolean) ((g3) ((d4) this.f288002a.a(d4.class)).G).getValue()).booleanValue();
    }

    @Override // wa2.k0
    public boolean n() {
        return ((v0) this.f288002a.a(v0.class)).I;
    }

    @Override // wa2.k0
    public String o() {
        String str = ((x0) this.f288002a.a(x0.class)).f444316p.f411178n;
        return str == null ? "" : str;
    }

    @Override // wa2.k0
    public long p() {
        jp1 liveInfo;
        FinderObject finderObject = ((v0) this.f288002a.a(v0.class)).f444180m;
        if (finderObject == null || (liveInfo = finderObject.getLiveInfo()) == null) {
            return 0L;
        }
        return liveInfo.getLong(0);
    }

    @Override // wa2.k0
    public String q() {
        return ((v0) this.f288002a.a(v0.class)).f444185n;
    }

    @Override // wa2.k0
    public String r() {
        String strK5 = ((v0) this.f288002a.a(v0.class)).k5();
        return strK5 == null ? "" : strK5;
    }

    @Override // wa2.k0
    public List s() {
        ArrayList arrayList = new ArrayList();
        tb2.e eVar = this.f288002a;
        arrayList.add(((d4) eVar.a(d4.class)).M3());
        arrayList.addAll(((d4) eVar.a(d4.class)).f443714w);
        arrayList.addAll(((d4) eVar.a(d4.class)).f443706s);
        return arrayList;
    }

    @Override // wa2.k0
    public boolean t() {
        return ((Boolean) ((g3) ((ae2.e) this.f288002a.a(ae2.e.class)).f2602m).getValue()).booleanValue();
    }

    @Override // wa2.k0
    public boolean u() {
        tb2.e eVar = this.f288002a;
        return ((v0) eVar.a(v0.class)).D || ((x0) eVar.a(x0.class)).S3();
    }

    @Override // wa2.k0
    public boolean v() {
        return ((v0) this.f288002a.a(v0.class)).H;
    }

    @Override // wa2.k0
    public boolean w() {
        int i16;
        l92.b bVar = ((p2) this.f288002a.a(p2.class)).f443988r;
        return bVar != null && ((i16 = bVar.f296811d) == 2 || i16 == 3 || i16 == 4);
    }

    @Override // wa2.k0
    public int x() {
        l35 l35Var;
        na4 na4Var = ((d4) this.f288002a.a(d4.class)).T;
        if (na4Var == null || (l35Var = na4Var.f405538g) == null) {
            return 0;
        }
        return l35Var.f403719e;
    }

    @Override // wa2.k0
    public FinderObject y() {
        return ((v0) this.f288002a.a(v0.class)).f444180m;
    }

    @Override // wa2.k0
    public String z(String str) {
        ((v0) this.f288002a.a(v0.class)).O3(str);
        return str == null ? "" : str;
    }
}
