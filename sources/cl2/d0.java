package cl2;

import com.tencent.mm.plugin.finder.feed.ol;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import sf2.j5;
import wq4.dc2;
import wq4.fx0;
import wq4.jp1;
import wq4.ly0;
import wq4.vx0;
import x52.nl;

/* loaded from: classes2.dex */
public final class d0 {
    public d0(kotlin.jvm.internal.i iVar) {
    }

    public static /* synthetic */ List i(d0 d0Var, int i16, String str, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            str = "";
        }
        return d0Var.h(i16, str);
    }

    public final void a(int i16, String username, LinkedList list) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(list, "list");
        if (!ph5.z.E(e0.f24668b, Integer.valueOf(i16))) {
            return;
        }
        try {
            ly0 ly0Var = new ly0();
            LinkedList linkedList = new LinkedList();
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((l0) it.next()).f24708a);
            }
            linkedList.addAll(arrayList);
            ly0Var.set(0, linkedList);
            ly0Var.set(1, username);
            ly0Var.set(2, Long.valueOf(System.currentTimeMillis()));
            a aVarA = e0.f24671e.a(i16);
            vx0 vx0Var = aVarA.f24663c;
            LinkedList list2 = vx0Var.getList(0);
            kotlin.jvm.internal.o.f(list2, "getInfoList(...)");
            ah0.v.c0(list2, new c0(username));
            while (true) {
                int size = vx0Var.getList(0).size();
                d0 d0Var = e0.f24667a;
                if (size <= 20) {
                    vx0Var.getList(0).add(ly0Var);
                    m2.j("Finder.FinderPage", "total cache username " + username + " type:" + i16 + " list " + list.size() + " totalCount: " + vx0Var.getList(0).size(), null);
                    b(aVarA);
                    return;
                }
                LinkedList list3 = vx0Var.getList(0);
                LinkedList list4 = vx0Var.getList(0);
                kotlin.jvm.internal.o.f(list4, "getInfoList(...)");
                list3.remove(ph5.n0.Y(list4, 0));
            }
        } catch (Exception e16) {
            m2.n("Finder.FinderPage", e16, "", new Object[0]);
        }
    }

    public final void b(a aVar) {
        try {
            vx0 vx0Var = aVar.f24663c;
            String str = aVar.f24662b;
            byte[] byteArray = vx0Var.toByteArray();
            ah0.c cVar = new ah0.c("cache2File");
            r6 r6Var = new r6(((ap.i) bv4.n0.c(ap.i.class)).ga(2));
            if (!r6Var.w()) {
                r6Var.l();
            }
            if (!r6Var.m()) {
                r6Var.H();
            }
            String str2 = r6Var.o() + '/' + str + ".ext";
            m2.j("Finder.FinderPage", "cache2File(result=" + w6.S(str2, byteArray) + ") " + str + ' ' + byteArray.length + ' ' + str2 + ' ' + cVar, null);
        } catch (Exception e16) {
            m2.n("Finder.FinderPage", e16, "", new Object[0]);
        }
    }

    public final void c(boolean z16) {
        bv4.m mVarC = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        boolean z17 = ap.i.f8369i;
        String strGa = ((ap.i) mVarC).ga(0);
        if (z16 && w6.k(strGa)) {
            w6.f(strGa);
            w6.v(strGa);
            m2.j("Finder.FinderPage", "del " + strGa + " and ret " + w6.k(strGa), null);
        }
        i0 i0Var = e0.f24670d;
        e0.f24671e = i0Var;
        for (a aVar : i0Var.f24689a) {
            aVar.f24664d = false;
            aVar.f24663c = new vx0();
        }
        m2.j("Finder.FinderPage", "clearAll " + e0.f24671e + ' ' + e0.f24671e.f24689a.length, null);
    }

    public final void d(int i16, String username, di5.l filter, boolean z16) throws Throwable {
        LinkedList list;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(filter, "filter");
        m2.j("Finder.FinderPage", "deleteData typeFlag: " + i16 + ", username: " + username + " isFlush: " + z16, null);
        l(i16);
        ly0 ly0VarG = g(e0.f24671e.a(i16), username);
        if (ly0VarG == null || (list = ly0VarG.getList(0)) == null) {
            return;
        }
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        ah0.v.c0(list, new v(filter, c0Var));
        if (c0Var.f292771d && z16) {
            e0.f24667a.b(e0.f24671e.a(i16));
        }
    }

    public final void e(long j16, int i16) {
        ly0 ly0Var;
        LinkedList list;
        l(i16);
        LinkedList list2 = e0.f24671e.a(i16).f24663c.getList(0);
        if (list2 == null || (ly0Var = (ly0) ph5.n0.Y(list2, 0)) == null || (list = ly0Var.getList(0)) == null) {
            return;
        }
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        ah0.v.c0(list, new t(j16, c0Var));
        if (c0Var.f292771d) {
            e0.f24667a.b(e0.f24671e.a(i16));
        }
    }

    public final void f(String str, ly0 ly0Var) {
        LinkedList list;
        FinderContact contact;
        FinderObjectDesc objectDesc;
        jp1 liveInfo;
        jp1 liveInfo2;
        if (System.currentTimeMillis() - (ly0Var != null ? ly0Var.getLong(2) : 0L) > ((long) (((Number) ((o32.g) ((oh5.n) nl.W1).getValue()).p()).intValue() * CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL))) {
            ArrayList arrayList = null;
            if (ly0Var != null && (list = ly0Var.getList(0)) != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    fx0 fx0Var = (fx0) obj;
                    FinderObject finderObject = (FinderObject) fx0Var.getCustom(2);
                    boolean z16 = ((finderObject == null || (liveInfo2 = finderObject.getLiveInfo()) == null) ? null : Long.valueOf(liveInfo2.getLong(0))) != null;
                    if (z16) {
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(str);
                        sb6.append(" filter live:");
                        FinderObject finderObject2 = (FinderObject) fx0Var.getCustom(2);
                        sb6.append((finderObject2 == null || (liveInfo = finderObject2.getLiveInfo()) == null) ? null : Long.valueOf(liveInfo.getLong(0)));
                        sb6.append(',');
                        FinderObject finderObject3 = (FinderObject) fx0Var.getCustom(2);
                        sb6.append((finderObject3 == null || (objectDesc = finderObject3.getObjectDesc()) == null) ? null : objectDesc.getDescription());
                        sb6.append(',');
                        FinderObject finderObject4 = (FinderObject) fx0Var.getCustom(2);
                        sb6.append((finderObject4 == null || (contact = finderObject4.getContact()) == null) ? null : contact.getNickname());
                        m2.j("Finder.FinderPage", sb6.toString(), null);
                    }
                    if (!z16) {
                        arrayList2.add(obj);
                    }
                }
                arrayList = arrayList2;
            }
            if (ly0Var == null) {
                return;
            }
            ly0Var.set(0, new LinkedList(arrayList));
        }
    }

    public final ly0 g(a aVar, String str) {
        vx0 vx0Var;
        LinkedList list;
        vx0 vx0Var2;
        LinkedList list2;
        Object obj = null;
        if ((str.length() == 0) || kotlin.jvm.internal.o.b(str, k12.b.f285577e.m0())) {
            if (aVar == null || (vx0Var = aVar.f24663c) == null || (list = vx0Var.getList(0)) == null) {
                return null;
            }
            return (ly0) ph5.n0.Y(list, 0);
        }
        if (aVar == null || (vx0Var2 = aVar.f24663c) == null || (list2 = vx0Var2.getList(0)) == null) {
            return null;
        }
        Iterator it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (kotlin.jvm.internal.o.b(((ly0) next).getString(1), str)) {
                obj = next;
                break;
            }
        }
        return (ly0) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    public final List h(int i16, String username) throws Throwable {
        ly0 next;
        ly0 ly0Var;
        LinkedList list;
        LinkedList<fx0> list2;
        j5 j5VarA;
        kotlin.jvm.internal.o.g(username, "username");
        l(i16);
        vx0 vx0Var = e0.f24671e.a(i16).f24663c;
        LinkedList linkedList = new LinkedList();
        if (username.length() == 0) {
            LinkedList list3 = vx0Var.getList(0);
            kotlin.jvm.internal.o.f(list3, "getInfoList(...)");
            ly0Var = (ly0) ph5.n0.Y(list3, 0);
        } else {
            LinkedList list4 = vx0Var.getList(0);
            kotlin.jvm.internal.o.f(list4, "getInfoList(...)");
            Iterator it = list4.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = 0;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.o.b(((ly0) next).getString(1), username)) {
                    break;
                }
            }
            ly0Var = next;
        }
        f("cacheToRVFeedList", ly0Var);
        if (ly0Var != null && (list2 = ly0Var.getList(0)) != null) {
            for (fx0 fx0Var : list2) {
                int integer = fx0Var.getInteger(5);
                l0 k0Var = integer == 0 ? new k0(fx0Var) : integer == 1 ? new m0(fx0Var) : integer == 3 ? new com.tencent.mm.plugin.finder.profile.e0(fx0Var) : integer == 4 ? new n0(fx0Var) : integer == 6 ? new j0(fx0Var) : null;
                if (k0Var != null && (j5VarA = k0Var.a()) != null) {
                    linkedList.add(j5VarA);
                }
            }
        }
        StringBuilder sb6 = new StringBuilder("read cache type:");
        sb6.append(i16);
        sb6.append(" username:");
        sb6.append(username);
        sb6.append(" size:");
        sb6.append((ly0Var == null || (list = ly0Var.getList(0)) == null) ? null : Integer.valueOf(list.size()));
        m2.j("Finder.FinderPage", sb6.toString(), null);
        d0 d0Var = e0.f24667a;
        return linkedList;
    }

    public final List j(String username, int i16) throws Throwable {
        ly0 ly0Var;
        LinkedList list;
        LinkedList<fx0> list2;
        Object next;
        kotlin.jvm.internal.o.g(username, "username");
        l(i16);
        vx0 vx0Var = e0.f24671e.a(i16).f24663c;
        LinkedList linkedList = new LinkedList();
        if ((username.length() == 0) || kotlin.jvm.internal.o.b(username, k12.b.f285577e.m0())) {
            LinkedList list3 = vx0Var.getList(0);
            kotlin.jvm.internal.o.f(list3, "getInfoList(...)");
            ly0Var = (ly0) ph5.n0.Y(list3, 0);
        } else {
            ly0Var = null;
        }
        if (!kotlin.jvm.internal.o.b(ly0Var != null ? ly0Var.getString(1) : null, username)) {
            LinkedList list4 = vx0Var.getList(0);
            kotlin.jvm.internal.o.f(list4, "getInfoList(...)");
            Iterator it = list4.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.o.b(((ly0) next).getString(1), username)) {
                    break;
                }
            }
            ly0Var = (ly0) next;
        }
        f("cacheToFinderItemList", ly0Var);
        if (ly0Var != null && (list2 = ly0Var.getList(0)) != null) {
            for (fx0 fx0Var : list2) {
                kotlin.jvm.internal.o.d(fx0Var);
                FinderItem finderItemA = y.f24742a.a(fx0Var);
                if (finderItemA != null) {
                    linkedList.add(finderItemA);
                }
            }
        }
        StringBuilder sb6 = new StringBuilder("read cache username:");
        sb6.append(username);
        sb6.append(" size:");
        sb6.append((ly0Var == null || (list = ly0Var.getList(0)) == null) ? null : Integer.valueOf(list.size()));
        m2.j("Finder.FinderPage", sb6.toString(), null);
        d0 d0Var = e0.f24667a;
        return linkedList;
    }

    public final List k(int i16) throws Throwable {
        ly0 ly0Var;
        LinkedList list;
        LinkedList<fx0> list2;
        dc2 dc2Var;
        Object next;
        l(i16);
        vx0 vx0Var = e0.f24671e.a(i16).f24663c;
        LinkedList linkedList = new LinkedList();
        if (("".length() == 0) || kotlin.jvm.internal.o.b("", k12.b.f285577e.m0())) {
            LinkedList list3 = vx0Var.getList(0);
            kotlin.jvm.internal.o.f(list3, "getInfoList(...)");
            ly0Var = (ly0) ph5.n0.Y(list3, 0);
        } else {
            LinkedList list4 = vx0Var.getList(0);
            kotlin.jvm.internal.o.f(list4, "getInfoList(...)");
            Iterator it = list4.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.o.b(((ly0) next).getString(1), "")) {
                    break;
                }
            }
            ly0Var = (ly0) next;
        }
        if (ly0Var != null && (list2 = ly0Var.getList(0)) != null) {
            for (fx0 fx0Var : list2) {
                kotlin.jvm.internal.o.d(fx0Var);
                sf2.i iVarA = (!(fx0Var.getInteger(5) == 1) || (dc2Var = (dc2) fx0Var.getCustom(4)) == null) ? null : ol.f102801a.a(dc2Var);
                if (iVarA != null) {
                    linkedList.add(iVarA);
                }
            }
        }
        StringBuilder sb6 = new StringBuilder("read cache username: size:");
        sb6.append((ly0Var == null || (list = ly0Var.getList(0)) == null) ? null : Integer.valueOf(list.size()));
        m2.j("Finder.FinderPage", sb6.toString(), null);
        d0 d0Var = e0.f24667a;
        return linkedList;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x007b A[Catch: Exception -> 0x00aa, TryCatch #0 {Exception -> 0x00aa, blocks: (B:49:0x001a, B:58:0x006c, B:60:0x007b, B:62:0x0082, B:64:0x00a2, B:65:0x00a7, B:56:0x0062, B:53:0x005d), top: B:77:0x001a, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a2 A[Catch: Exception -> 0x00aa, TryCatch #0 {Exception -> 0x00aa, blocks: (B:49:0x001a, B:58:0x006c, B:60:0x007b, B:62:0x0082, B:64:0x00a2, B:65:0x00a7, B:56:0x0062, B:53:0x005d), top: B:77:0x001a, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final cl2.a l(int r12) throws java.lang.Throwable {
        /*
            r11 = this;
            cl2.i0 r0 = cl2.e0.f24671e
            cl2.a r0 = r0.a(r12)
            boolean r0 = r0.f24664d
            if (r0 == 0) goto L11
            cl2.i0 r0 = cl2.e0.f24671e
            cl2.a r12 = r0.a(r12)
            return r12
        L11:
            cl2.i0 r0 = cl2.e0.f24671e
            java.lang.String r1 = ""
            java.lang.String r2 = "Finder.FinderPage"
            java.lang.String r3 = "file2Cache "
            r4 = 0
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Laa
            r5.<init>()     // Catch: java.lang.Exception -> Laa
            java.lang.Class<ap.i> r6 = ap.i.class
            bv4.m r6 = bv4.n0.c(r6)     // Catch: java.lang.Exception -> Laa
            ap.i r6 = (ap.i) r6     // Catch: java.lang.Exception -> Laa
            r7 = 2
            java.lang.String r6 = r6.ga(r7)     // Catch: java.lang.Exception -> Laa
            r5.append(r6)     // Catch: java.lang.Exception -> Laa
            r6 = 47
            r5.append(r6)     // Catch: java.lang.Exception -> Laa
            cl2.i0 r6 = cl2.e0.f24671e     // Catch: java.lang.Exception -> Laa
            cl2.a r6 = r6.a(r12)     // Catch: java.lang.Exception -> Laa
            java.lang.String r6 = r6.f24662b     // Catch: java.lang.Exception -> Laa
            r5.append(r6)     // Catch: java.lang.Exception -> Laa
            java.lang.String r6 = ".ext"
            r5.append(r6)     // Catch: java.lang.Exception -> Laa
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Exception -> Laa
            ah0.c r6 = new ah0.c     // Catch: java.lang.Exception -> Laa
            java.lang.String r7 = "file2Cache"
            r6.<init>(r7)     // Catch: java.lang.Exception -> Laa
            r7 = -1
            byte[] r7 = com.tencent.mm.vfs.w6.O(r5, r4, r7)     // Catch: java.lang.Exception -> Laa
            wq4.vx0 r8 = new wq4.vx0     // Catch: java.lang.Exception -> Laa
            r8.<init>()     // Catch: java.lang.Exception -> Laa
            r9 = 0
            if (r7 != 0) goto L5d
            goto L6b
        L5d:
            r8.parseFrom(r7)     // Catch: java.lang.Exception -> L61
            goto L6c
        L61:
            r8 = move-exception
            java.lang.String r10 = "safeParser"
            java.lang.Object[] r8 = new java.lang.Object[]{r8}     // Catch: java.lang.Exception -> Laa
            com.tencent.mm.sdk.platformtools.m2.m(r10, r1, r8)     // Catch: java.lang.Exception -> Laa
        L6b:
            r8 = r9
        L6c:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Laa
            r10.<init>(r3)     // Catch: java.lang.Exception -> Laa
            r10.append(r12)     // Catch: java.lang.Exception -> Laa
            java.lang.String r3 = "  "
            r10.append(r3)     // Catch: java.lang.Exception -> Laa
            if (r7 == 0) goto L81
            int r3 = r7.length     // Catch: java.lang.Exception -> Laa
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Exception -> Laa
            goto L82
        L81:
            r3 = r9
        L82:
            r10.append(r3)     // Catch: java.lang.Exception -> Laa
            r3 = 32
            r10.append(r3)     // Catch: java.lang.Exception -> Laa
            r10.append(r5)     // Catch: java.lang.Exception -> Laa
            r10.append(r3)     // Catch: java.lang.Exception -> Laa
            r10.append(r6)     // Catch: java.lang.Exception -> Laa
            java.lang.String r3 = r10.toString()     // Catch: java.lang.Exception -> Laa
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r9)     // Catch: java.lang.Exception -> Laa
            cl2.i0 r3 = cl2.e0.f24671e     // Catch: java.lang.Exception -> Laa
            cl2.a r3 = r3.a(r12)     // Catch: java.lang.Exception -> Laa
            if (r8 != 0) goto La7
            wq4.vx0 r8 = new wq4.vx0     // Catch: java.lang.Exception -> Laa
            r8.<init>()     // Catch: java.lang.Exception -> Laa
        La7:
            r3.f24663c = r8     // Catch: java.lang.Exception -> Laa
            goto Lb0
        Laa:
            r3 = move-exception
            java.lang.Object[] r5 = new java.lang.Object[r4]
            com.tencent.mm.sdk.platformtools.m2.n(r2, r3, r1, r5)
        Lb0:
            cl2.i0 r1 = cl2.e0.f24671e
            cl2.a r1 = r1.a(r12)
            r2 = 1
            r1.f24664d = r2
            cl2.i0 r1 = cl2.e0.f24671e
            cl2.a r1 = r1.a(r12)
            r0.getClass()
            cl2.a[] r0 = r0.f24689a
            int r2 = r0.length
            r3 = r4
        Lc6:
            if (r4 >= r2) goto Ld6
            r5 = r0[r4]
            int r6 = r3 + 1
            int r5 = r5.f24661a
            if (r12 != r5) goto Ld2
            r0[r3] = r1
        Ld2:
            int r4 = r4 + 1
            r3 = r6
            goto Lc6
        Ld6:
            cl2.i0 r0 = cl2.e0.f24671e
            cl2.a r12 = r0.a(r12)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: cl2.d0.l(int):cl2.a");
    }

    public final void m(long j16, int i16, FinderObject item) {
        LinkedList list;
        kotlin.jvm.internal.o.g(item, "item");
        m2.j("Finder.FinderPage", "updatePageData pageName:" + i16 + ", svrId:" + j16, null);
        if (i16 < 0) {
            return;
        }
        try {
            l(i16);
            ly0 ly0VarG = g(e0.f24671e.a(i16), "");
            if (ly0VarG == null || (list = ly0VarG.getList(0)) == null || !y.f24742a.b(j16, item, list)) {
                return;
            }
            e0.f24667a.b(e0.f24671e.a(i16));
        } catch (Throwable th6) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            m2.n("Finder.FinderPage", th6, "updatePageData " + i16, new Object[0]);
        }
    }
}
