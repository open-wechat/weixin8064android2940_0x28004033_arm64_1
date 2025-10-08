package t62;

import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import md2.j4;
import ph5.d0;
import ph5.n0;
import ph5.z;
import qb2.a6;
import qb2.a7;
import qb2.b7;
import qb2.fd;
import qb2.h8;
import qb2.tc;
import qb2.vc;
import qb2.z4;
import qb2.z5;
import r62.q;
import tb2.e;
import wq4.g21;
import wq4.ku1;
import wq4.tc1;
import wq4.vc1;
import wq4.xa1;
import wq4.xc1;
import wq4.yc1;
import zd2.t4;

/* loaded from: classes3.dex */
public final class a extends q {

    /* renamed from: a, reason: collision with root package name */
    public final e f361753a;

    /* renamed from: b, reason: collision with root package name */
    public final String f361754b;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f361755c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f361756d;

    public a(e liveContext) {
        o.g(liveContext, "liveContext");
        this.f361753a = liveContext;
        this.f361754b = "LiveMsgBulletInterceptor";
        this.f361755c = new int[]{10012, 10005};
        this.f361756d = new int[]{20076, 20078, 20122, 20101, 20120, 1000067, 1000068, 20111, 20118, 20125, 20127};
    }

    @Override // r62.q
    public boolean b(r62.b respWrapper) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        z4 z4Var;
        LinkedList list;
        LinkedList list2;
        LinkedList list3;
        LinkedList list4;
        o.g(respWrapper, "respWrapper");
        StringBuilder sb6 = new StringBuilder("on receive appmsg: ");
        g21 g21Var = respWrapper.f342815a;
        if (g21Var == null || (list4 = g21Var.getList(14)) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(d0.q(list4, 10));
            Iterator it = list4.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((xa1) it.next()).getInteger(1)));
            }
        }
        sb6.append(arrayList);
        sb6.append(", livemsg: ");
        if (g21Var == null || (list3 = g21Var.getList(2)) == null) {
            arrayList2 = null;
        } else {
            arrayList2 = new ArrayList(d0.q(list3, 10));
            Iterator it5 = list3.iterator();
            while (it5.hasNext()) {
                arrayList2.add(Integer.valueOf(((ku1) it5.next()).getInteger(3)));
            }
        }
        sb6.append(arrayList2);
        String string = sb6.toString();
        String str = this.f361754b;
        m2.j(str, string, null);
        if (g21Var == null || (list2 = g21Var.getList(2)) == null) {
            arrayList3 = null;
        } else {
            arrayList3 = new ArrayList();
            for (Object obj : list2) {
                if (z.D(this.f361755c, ((ku1) obj).getInteger(3))) {
                    arrayList3.add(obj);
                }
            }
        }
        if (g21Var == null || (list = g21Var.getList(14)) == null) {
            arrayList4 = null;
        } else {
            arrayList4 = new ArrayList();
            for (Object obj2 : list) {
                if (z.D(this.f361756d, ((xa1) obj2).getInteger(1))) {
                    arrayList4.add(obj2);
                }
            }
        }
        LinkedList linkedList = new LinkedList(arrayList3);
        LinkedList linkedList2 = new LinkedList(arrayList4);
        e eVar = this.f361753a;
        ((t4) eVar.a(t4.class)).f444086g.clear();
        t4 t4Var = (t4) eVar.a(t4.class);
        ArrayList arrayList5 = new ArrayList(d0.q(linkedList, 10));
        Iterator it6 = linkedList.iterator();
        while (it6.hasNext()) {
            arrayList5.add(new vc((ku1) it6.next()));
        }
        t4Var.f444086g.addAll(arrayList5);
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        t4 t4Var2 = (t4) eVar.a(t4.class);
        ArrayList arrayList6 = new ArrayList();
        Iterator it7 = linkedList2.iterator();
        while (true) {
            if (!it7.hasNext()) {
                break;
            }
            Object next = it7.next();
            if (((xa1) next).getInteger(1) == 20076) {
                arrayList6.add(next);
            }
        }
        ArrayList arrayList7 = new ArrayList(d0.q(arrayList6, 10));
        Iterator it8 = arrayList6.iterator();
        while (it8.hasNext()) {
            arrayList7.add(new h8((xa1) it8.next()));
        }
        t4Var2.f444086g.addAll(arrayList7);
        t4 t4Var3 = (t4) eVar.a(t4.class);
        ArrayList arrayList8 = new ArrayList();
        for (Object obj3 : linkedList2) {
            if (((xa1) obj3).getInteger(1) == 20118) {
                arrayList8.add(obj3);
            }
        }
        ArrayList arrayList9 = new ArrayList(d0.q(arrayList8, 10));
        Iterator it9 = arrayList8.iterator();
        while (it9.hasNext()) {
            arrayList9.add(new a6((xa1) it9.next()));
        }
        t4Var3.f444086g.addAll(arrayList9);
        t4 t4Var4 = (t4) eVar.a(t4.class);
        ArrayList arrayList10 = new ArrayList();
        for (Object obj4 : linkedList2) {
            if (((xa1) obj4).getInteger(1) == 20078) {
                arrayList10.add(obj4);
            }
        }
        ArrayList arrayList11 = new ArrayList(d0.q(arrayList10, 10));
        Iterator it10 = arrayList10.iterator();
        while (it10.hasNext()) {
            arrayList11.add(new b7((xa1) it10.next()));
        }
        LinkedList linkedList3 = new LinkedList(arrayList11);
        ArrayList arrayList12 = new ArrayList();
        for (Object obj5 : linkedList3) {
            Object objB = ((b7) obj5).B();
            vc1 vc1Var = objB instanceof vc1 ? (vc1) objB : null;
            if (vc1Var != null && vc1Var.getInteger(2) == 0) {
                arrayList12.add(obj5);
            }
        }
        t4Var4.f444086g.addAll(arrayList12);
        t4 t4Var5 = (t4) eVar.a(t4.class);
        ArrayList arrayList13 = new ArrayList();
        for (Object obj6 : linkedList2) {
            if (((xa1) obj6).getInteger(1) == 20122) {
                arrayList13.add(obj6);
            }
        }
        ArrayList arrayList14 = new ArrayList(d0.q(arrayList13, 10));
        Iterator it11 = arrayList13.iterator();
        while (it11.hasNext()) {
            arrayList14.add(new b7((xa1) it11.next()));
        }
        LinkedList linkedList4 = new LinkedList(arrayList14);
        ArrayList arrayList15 = new ArrayList();
        for (Object obj7 : linkedList4) {
            Object objB2 = ((b7) obj7).B();
            tc1 tc1Var = objB2 instanceof tc1 ? (tc1) objB2 : null;
            if (tc1Var != null && tc1Var.getInteger(2) == 0) {
                arrayList15.add(obj7);
            }
        }
        t4Var5.f444086g.addAll(arrayList15);
        t4 t4Var6 = (t4) eVar.a(t4.class);
        ArrayList arrayList16 = new ArrayList();
        for (Object obj8 : linkedList2) {
            if (((xa1) obj8).getInteger(1) == 20125) {
                arrayList16.add(obj8);
            }
        }
        ArrayList arrayList17 = new ArrayList(d0.q(arrayList16, 10));
        Iterator it12 = arrayList16.iterator();
        while (it12.hasNext()) {
            arrayList17.add(new b7((xa1) it12.next()));
        }
        LinkedList linkedList5 = new LinkedList(arrayList17);
        ArrayList arrayList18 = new ArrayList();
        for (Object obj9 : linkedList5) {
            Object objB3 = ((b7) obj9).B();
            yc1 yc1Var = objB3 instanceof yc1 ? (yc1) objB3 : null;
            if (yc1Var != null && yc1Var.getInteger(2) == 0) {
                arrayList18.add(obj9);
            }
        }
        t4Var6.f444086g.addAll(arrayList18);
        t4 t4Var7 = (t4) eVar.a(t4.class);
        ArrayList arrayList19 = new ArrayList();
        for (Object obj10 : linkedList2) {
            if (((xa1) obj10).getInteger(1) == 20111) {
                arrayList19.add(obj10);
            }
        }
        ArrayList arrayList20 = new ArrayList(d0.q(arrayList19, 10));
        Iterator it13 = arrayList19.iterator();
        while (it13.hasNext()) {
            arrayList20.add(new a7((xa1) it13.next()));
        }
        t4Var7.f444086g.addAll(arrayList20);
        t4 t4Var8 = (t4) eVar.a(t4.class);
        ArrayList arrayList21 = new ArrayList();
        for (Object obj11 : linkedList2) {
            if (((xa1) obj11).getInteger(1) == 20127) {
                arrayList21.add(obj11);
            }
        }
        ArrayList arrayList22 = new ArrayList(d0.q(arrayList21, 10));
        Iterator it14 = arrayList21.iterator();
        while (it14.hasNext()) {
            arrayList22.add(new z5((xa1) it14.next()));
        }
        t4Var8.f444086g.addAll(arrayList22);
        t4 t4Var9 = (t4) eVar.a(t4.class);
        ArrayList arrayList23 = new ArrayList();
        for (Object obj12 : linkedList2) {
            if (((xa1) obj12).getInteger(1) == 20101) {
                arrayList23.add(obj12);
            }
        }
        ArrayList arrayList24 = new ArrayList(d0.q(arrayList23, 10));
        Iterator it15 = arrayList23.iterator();
        while (it15.hasNext()) {
            xa1 xa1Var = (xa1) it15.next();
            xc1 xc1Var = new xc1();
            g byteString = xa1Var.getByteString(4);
            byte[] bArrG = byteString != null ? byteString.g() : null;
            if (bArrG == null) {
                xc1Var = null;
            } else {
                try {
                    xc1Var.parseFrom(bArrG);
                } catch (Exception e16) {
                    m2.m("safeParser", "", e16);
                }
            }
            Integer numValueOf = xc1Var != null ? Integer.valueOf(xc1Var.getInteger(0)) : null;
            if ((numValueOf != null && numValueOf.intValue() == 1) || (numValueOf != null && numValueOf.intValue() == 2)) {
                m2.j(str, "add FinderLiveEnterRoomBulletAppMsg, " + xc1Var.getInteger(0) + ", " + xc1Var.getString(1), null);
                z4Var = new z4(xc1Var, xa1Var);
            } else {
                z4Var = null;
            }
            arrayList24.add(z4Var);
        }
        t4Var9.f444086g.addAll(n0.T(arrayList24));
        t4 t4Var10 = (t4) eVar.a(t4.class);
        ArrayList arrayList25 = new ArrayList();
        for (Object obj13 : linkedList2) {
            if (((xa1) obj13).getInteger(1) == 20120) {
                arrayList25.add(obj13);
            }
        }
        ArrayList arrayList26 = new ArrayList(d0.q(arrayList25, 10));
        Iterator it16 = arrayList25.iterator();
        while (it16.hasNext()) {
            arrayList26.add(new tc((xa1) it16.next()));
        }
        t4Var10.f444086g.addAll(arrayList26);
        if (j4.f304079a.E() && ((t4) eVar.a(t4.class)).f444086g.size() > 0) {
            StringBuilder sb7 = new StringBuilder("handleBulletMsg size:");
            sb7.append(((t4) eVar.a(t4.class)).f444086g.size());
            sb7.append(',');
            List list5 = ((t4) eVar.a(t4.class)).f444086g;
            o.f(list5, "<get-bulletCommetList>(...)");
            ArrayList arrayList27 = new ArrayList(d0.q(list5, 10));
            Iterator it17 = list5.iterator();
            while (it17.hasNext()) {
                arrayList27.add(((fd) it17.next()).e());
            }
            sb7.append(arrayList27);
            m2.j(str, sb7.toString(), null);
        }
        return true;
    }
}
