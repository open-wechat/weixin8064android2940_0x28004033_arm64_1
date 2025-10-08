package o42;

import ah0.v;
import bv4.n0;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import fk2.q2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import pp2.z8;
import wq4.kr2;
import wq4.lk2;

/* loaded from: classes9.dex */
public final class g {

    /* renamed from: a */
    public static final g f316463a = new g();

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(lk2 lk2Var) {
        LinkedList linkedList;
        LinkedList linkedList2;
        kr2 kr2Var = null;
        if (lk2Var != null && (linkedList2 = lk2Var.f404137g) != null) {
            Iterator it = linkedList2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (o.b(((kr2) next).f403377i, "FinderLiveEntrance")) {
                    kr2Var = next;
                    break;
                }
            }
            kr2Var = kr2Var;
        }
        kr2 kr2Var2 = kr2Var;
        if (!((lk2Var == null || (linkedList = lk2Var.f404137g) == null) ? false : v.c0(linkedList, a.f316457d)) || lk2Var == null || kr2Var2 == null) {
            return;
        }
        q2 q2Var = q2.f230565a;
        ra raVar = new ra();
        raVar.y0(lk2Var);
        q2.j(q2Var, raVar, kr2Var2, 5, 2, null, null, 48, null);
    }

    public final void b(String tag, String source) {
        kr2 kr2Var;
        Object next;
        o.g(tag, "tag");
        o.g(source, "source");
        m2.j(tag, "[removeFinderLiveEntranceShowInfo] ".concat(source), null);
        for (ra raVar : ((w6) n0.c(w6.class)).ke().Y()) {
            LinkedList linkedList = raVar.field_ctrInfo.f404137g;
            if (linkedList != null) {
                Iterator it = linkedList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (o.b(((kr2) next).f403377i, "FinderLiveEntrance")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                kr2Var = (kr2) next;
            } else {
                kr2Var = null;
            }
            if (!(kr2Var != null)) {
                raVar = null;
            }
            if (raVar != null) {
                LinkedList linkedList2 = raVar.field_ctrInfo.f404137g;
                m2.j(tag, "removeFinderLiveEntranceShowInfo " + source + " result:" + (linkedList2 != null ? Boolean.valueOf(v.c0(linkedList2, b.f316458d)) : null), null);
                LinkedList linkedList3 = raVar.field_ctrInfo.f404137g;
                if (linkedList3 != null) {
                    ArrayList<kr2> arrayList = new ArrayList();
                    for (Object obj : linkedList3) {
                        if (o.b(((kr2) obj).f403378m, "FinderLiveEntrance")) {
                            arrayList.add(obj);
                        }
                    }
                    for (kr2 kr2Var2 : arrayList) {
                        kr2Var2.f403376h = 1;
                        kr2Var2.f403378m = "";
                    }
                }
                lk2 lk2Var = new lk2();
                lk2Var.parseFrom(raVar.field_ctrInfo.toByteArray());
                z8.u0(((w6) n0.c(w6.class)).ke(), lk2Var, "removeFinderLiveEntranceShowInfo", null, false, null, 28, null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(lk2 lk2Var) {
        LinkedList linkedList;
        LinkedList linkedList2;
        kr2 kr2Var = null;
        if (lk2Var != null && (linkedList2 = lk2Var.f404137g) != null) {
            Iterator it = linkedList2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (o.b(((kr2) next).f403377i, "NearbyLiveTab")) {
                    kr2Var = next;
                    break;
                }
            }
            kr2Var = kr2Var;
        }
        kr2 kr2Var2 = kr2Var;
        if (!((lk2Var == null || (linkedList = lk2Var.f404137g) == null) ? false : v.c0(linkedList, c.f316459d)) || lk2Var == null || kr2Var2 == null) {
            return;
        }
        q2 q2Var = q2.f230565a;
        ra raVar = new ra();
        raVar.y0(lk2Var);
        q2.j(q2Var, raVar, kr2Var2, 5, 2, null, null, 48, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(java.lang.String r18) {
        /*
            r17 = this;
            r0 = r18
            java.lang.String r1 = "source"
            kotlin.jvm.internal.o.g(r0, r1)
            java.lang.String r1 = "[removeNearByEntranceShowInfo] "
            java.lang.String r0 = r1.concat(r0)
            java.lang.String r1 = "Finder.NearbyRedDotLogic"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            java.lang.Class<dz0.w6> r0 = dz0.w6.class
            bv4.m r1 = bv4.n0.c(r0)
            dz0.w6 r1 = (dz0.w6) r1
            pp2.z8 r1 = r1.ke()
            java.util.Set r1 = r1.Y()
            java.util.Iterator r1 = r1.iterator()
        L28:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto Lde
            java.lang.Object r3 = r1.next()
            com.tencent.mm.plugin.finder.extension.reddot.ra r3 = (com.tencent.mm.plugin.finder.extension.reddot.ra) r3
            wq4.lk2 r4 = r3.field_ctrInfo
            int r5 = r4.f404135e
            r6 = 1014(0x3f6, float:1.421E-42)
            java.lang.String r7 = "NearbyEntrance"
            r8 = 1
            if (r5 == r6) goto L66
            java.util.LinkedList r4 = r4.f404137g
            if (r4 == 0) goto L61
            java.util.Iterator r4 = r4.iterator()
        L47:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L5d
            java.lang.Object r5 = r4.next()
            r6 = r5
            wq4.kr2 r6 = (wq4.kr2) r6
            java.lang.String r6 = r6.f403377i
            boolean r6 = kotlin.jvm.internal.o.b(r6, r7)
            if (r6 == 0) goto L47
            goto L5e
        L5d:
            r5 = r2
        L5e:
            wq4.kr2 r5 = (wq4.kr2) r5
            goto L62
        L61:
            r5 = r2
        L62:
            if (r5 == 0) goto L66
            r4 = r8
            goto L67
        L66:
            r4 = 0
        L67:
            if (r4 == 0) goto L6a
            goto L6b
        L6a:
            r3 = r2
        L6b:
            if (r3 == 0) goto L28
            wq4.lk2 r4 = r3.field_ctrInfo
            java.util.LinkedList r4 = r4.f404137g
            if (r4 == 0) goto L78
            o42.d r5 = o42.d.f316460d
            ah0.v.c0(r4, r5)
        L78:
            wq4.lk2 r4 = r3.field_ctrInfo
            java.util.LinkedList r4 = r4.f404137g
            if (r4 == 0) goto Lb7
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r4 = r4.iterator()
        L87:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto La0
            java.lang.Object r6 = r4.next()
            r9 = r6
            wq4.kr2 r9 = (wq4.kr2) r9
            java.lang.String r9 = r9.f403378m
            boolean r9 = kotlin.jvm.internal.o.b(r9, r7)
            if (r9 == 0) goto L87
            r5.add(r6)
            goto L87
        La0:
            java.util.Iterator r4 = r5.iterator()
        La4:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto Lb7
            java.lang.Object r5 = r4.next()
            wq4.kr2 r5 = (wq4.kr2) r5
            r5.f403376h = r8
            java.lang.String r6 = ""
            r5.f403378m = r6
            goto La4
        Lb7:
            wq4.lk2 r10 = new wq4.lk2
            r10.<init>()
            wq4.lk2 r3 = r3.field_ctrInfo
            byte[] r3 = r3.toByteArray()
            r10.parseFrom(r3)
            bv4.m r3 = bv4.n0.c(r0)
            dz0.w6 r3 = (dz0.w6) r3
            pp2.z8 r9 = r3.ke()
            java.lang.String r11 = "removeNearByEntranceShowInfo"
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 28
            r16 = 0
            pp2.z8.u0(r9, r10, r11, r12, r13, r14, r15, r16)
            goto L28
        Lde:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o42.g.d(java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(lk2 lk2Var) {
        LinkedList linkedList;
        LinkedList linkedList2;
        kr2 kr2Var = null;
        if (lk2Var != null && (linkedList2 = lk2Var.f404137g) != null) {
            Iterator it = linkedList2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (o.b(((kr2) next).f403377i, "NearbyEntrance")) {
                    kr2Var = next;
                    break;
                }
            }
            kr2Var = kr2Var;
        }
        kr2 kr2Var2 = kr2Var;
        if (!((lk2Var == null || (linkedList = lk2Var.f404137g) == null) ? false : v.c0(linkedList, e.f316461d)) || lk2Var == null || kr2Var2 == null) {
            return;
        }
        q2 q2Var = q2.f230565a;
        ra raVar = new ra();
        raVar.y0(lk2Var);
        q2.j(q2Var, raVar, kr2Var2, 5, 2, null, null, 48, null);
    }
}
