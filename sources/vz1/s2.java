package vz1;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import wq4.gm0;
import wq4.hm0;
import wq4.im0;

/* loaded from: classes3.dex */
public class s2 {

    /* renamed from: a, reason: collision with root package name */
    public final im0 f387436a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f387437b;

    /* renamed from: c, reason: collision with root package name */
    public final HashSet f387438c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f387439d;

    /* renamed from: e, reason: collision with root package name */
    public final List f387440e;

    public s2() {
        im0 im0Var = new im0();
        this.f387436a = im0Var;
        this.f387437b = new HashMap();
        this.f387438c = new HashSet();
        this.f387439d = true;
        this.f387440e = new LinkedList();
        try {
            im0Var.parseFrom(x8.h((String) rg0.j1.u().d().l(225283, "")));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FavTagSetMgr", e16, "", new Object[0]);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavTagSetMgr", "init tag info set fail, %s", e16.getMessage());
            this.f387436a = new im0();
            Iterator it = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).cb().Y3().iterator();
            while (it.hasNext()) {
                d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().v(((Long) it.next()).longValue());
                if (d2VarV != null) {
                    for (String str : d2VarV.field_tagProto.f402530e) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTagSetMgr", "recover tag from db:%s", str);
                        a(str);
                    }
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTagSetMgr", "tag:\n%s", this.f387436a.f401717d);
    }

    public void a(String str) {
        if (x8.K0(str)) {
            return;
        }
        Integer numValueOf = Integer.valueOf(str.hashCode());
        HashSet hashSet = this.f387438c;
        if (hashSet.contains(numValueOf)) {
            return;
        }
        hashSet.add(Integer.valueOf(str.hashCode()));
        if (Looper.myLooper() != Looper.getMainLooper()) {
            com.tencent.mm.sdk.platformtools.x3.h(new p2(this, str));
        } else {
            b(str);
        }
    }

    public final void b(String str) throws UnsupportedEncodingException {
        hm0 hm0Var;
        String strA = yy0.k.a(str.toLowerCase());
        int i16 = 0;
        char cCharAt = (strA == null || strA.length() <= 0) ? '#' : strA.charAt(0);
        im0 im0Var = this.f387436a;
        Iterator it = im0Var.f401717d.iterator();
        int i17 = 0;
        while (true) {
            if (!it.hasNext()) {
                hm0Var = null;
                break;
            }
            hm0Var = (hm0) it.next();
            int i18 = hm0Var.f400896d;
            if (i18 == cCharAt) {
                break;
            }
            if (i18 > cCharAt) {
                hm0Var = new hm0();
                hm0Var.f400896d = cCharAt;
                im0Var.f401717d.add(i17, hm0Var);
                break;
            }
            i17++;
        }
        if (hm0Var == null) {
            hm0Var = new hm0();
            hm0Var.f400896d = cCharAt;
            im0Var.f401717d.add(hm0Var);
        }
        Iterator it5 = hm0Var.f400897e.iterator();
        while (true) {
            boolean zHasNext = it5.hasNext();
            LinkedList linkedList = hm0Var.f400897e;
            if (!zHasNext) {
                gm0 gm0Var = new gm0();
                gm0Var.f400044d = str;
                gm0Var.f400045e = strA;
                linkedList.add(gm0Var);
                d(str, true);
                i();
                return;
            }
            gm0 gm0Var2 = (gm0) it5.next();
            int iCompareTo = gm0Var2.f400045e.compareTo(strA);
            if (iCompareTo == 0) {
                iCompareTo = gm0Var2.f400044d.compareTo(str);
            }
            if (iCompareTo == 0) {
                return;
            }
            if (iCompareTo > 0) {
                gm0 gm0Var3 = new gm0();
                gm0Var3.f400044d = str;
                gm0Var3.f400045e = strA;
                linkedList.add(i16, gm0Var3);
                i();
                d(str, true);
                return;
            }
            i16++;
        }
    }

    public int c() {
        Iterator it = this.f387436a.f401717d.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((hm0) it.next()).f400897e.size();
        }
        return size;
    }

    public final void d(String str, boolean z16) {
        for (WeakReference weakReference : this.f387437b.values()) {
            if (weakReference != null && weakReference.get() != null) {
                if (z16) {
                    ((r2) weakReference.get()).getClass();
                } else {
                    ((r2) weakReference.get()).getClass();
                }
            }
        }
    }

    public void e(String str) throws UnsupportedEncodingException {
        if (x8.K0(str)) {
            return;
        }
        this.f387438c.remove(Integer.valueOf(str.hashCode()));
        if (Looper.myLooper() != Looper.getMainLooper()) {
            com.tencent.mm.sdk.platformtools.x3.h(new q2(this, str));
        } else {
            h(str);
        }
    }

    public void f(d2 d2Var) {
        if (d2Var == null) {
            return;
        }
        Iterator it = d2Var.field_tagProto.f402530e.iterator();
        while (it.hasNext()) {
            e((String) it.next());
        }
    }

    public void g(Set set) throws UnsupportedEncodingException {
        if (set == null || set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            e((String) it.next());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0039, code lost:
    
        if (r6 != null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003c, code lost:
    
        r2 = r6.f400897e.iterator();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0047, code lost:
    
        if (r2.hasNext() == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0049, code lost:
    
        r7 = (wq4.gm0) r2.next();
        r8 = r7.f400045e.compareTo(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0055, code lost:
    
        if (r8 != 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0057, code lost:
    
        r8 = r7.f400044d.compareTo(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005d, code lost:
    
        if (r8 != 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0073, code lost:
    
        if (((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).cb().U2(r7.f400044d) != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0075, code lost:
    
        r0 = r6.f400897e;
        r0.remove(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007e, code lost:
    
        if (r0.isEmpty() == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0080, code lost:
    
        r3.f401717d.remove(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0085, code lost:
    
        d(r10, false);
        i();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008c, code lost:
    
        if (r8 <= 0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008f, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0092, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(java.lang.String r10) throws java.io.UnsupportedEncodingException {
        /*
            r9 = this;
            java.lang.String r0 = r10.toLowerCase()
            java.lang.String r0 = yy0.k.a(r0)
            r1 = 0
            if (r0 == 0) goto L16
            int r2 = r0.length()
            if (r2 <= 0) goto L16
            char r2 = r0.charAt(r1)
            goto L18
        L16:
            r2 = 35
        L18:
            wq4.im0 r3 = r9.f387436a
            java.util.LinkedList r4 = r3.f401717d
            java.util.Iterator r4 = r4.iterator()
            r5 = r1
        L21:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L38
            java.lang.Object r6 = r4.next()
            wq4.hm0 r6 = (wq4.hm0) r6
            int r7 = r6.f400896d
            if (r7 != r2) goto L32
            goto L39
        L32:
            if (r7 <= r2) goto L35
            return
        L35:
            int r5 = r5 + 1
            goto L21
        L38:
            r6 = 0
        L39:
            if (r6 != 0) goto L3c
            return
        L3c:
            java.util.LinkedList r2 = r6.f400897e
            java.util.Iterator r2 = r2.iterator()
            r4 = r1
        L43:
            boolean r7 = r2.hasNext()
            if (r7 == 0) goto L92
            java.lang.Object r7 = r2.next()
            wq4.gm0 r7 = (wq4.gm0) r7
            java.lang.String r8 = r7.f400045e
            int r8 = r8.compareTo(r0)
            if (r8 != 0) goto L5d
            java.lang.String r8 = r7.f400044d
            int r8 = r8.compareTo(r10)
        L5d:
            if (r8 != 0) goto L8c
            java.lang.Class<vz1.g4> r0 = vz1.g4.class
            bv4.m r0 = bv4.n0.c(r0)
            vz1.g4 r0 = (vz1.g4) r0
            com.tencent.mm.plugin.fav.o r0 = (com.tencent.mm.plugin.fav.o) r0
            vz1.w3 r0 = r0.cb()
            java.lang.String r2 = r7.f400044d
            boolean r0 = r0.U2(r2)
            if (r0 != 0) goto L8b
            java.util.LinkedList r0 = r6.f400897e
            r0.remove(r4)
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L85
            java.util.LinkedList r0 = r3.f401717d
            r0.remove(r5)
        L85:
            r9.d(r10, r1)
            r9.i()
        L8b:
            return
        L8c:
            if (r8 <= 0) goto L8f
            return
        L8f:
            int r4 = r4 + 1
            goto L43
        L92:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vz1.s2.h(java.lang.String):void");
    }

    public void i() {
        byte[] byteArray;
        try {
            byteArray = this.f387436a.toByteArray();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FavTagSetMgr", e16, "", new Object[0]);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavTagSetMgr", "save tag info set fail, %s", e16.getMessage());
            byteArray = null;
        }
        rg0.j1.e().j(new o2(this, byteArray));
        this.f387439d = true;
    }
}
