package x03;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.w1;
import rg0.j1;

/* loaded from: classes7.dex */
public class x0 implements xv0.a {

    /* renamed from: a, reason: collision with root package name */
    public final String f419304a;

    /* renamed from: b, reason: collision with root package name */
    public w03.b f419305b;

    /* renamed from: c, reason: collision with root package name */
    public final q3 f419306c;

    /* renamed from: d, reason: collision with root package name */
    public final List f419307d = new LinkedList();

    public x0() {
        z7 z7VarA = z7.a(j1.u().h() + "trackroom/");
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        b3 b3Var = a3.f199467a;
        z2 z2VarO = b3Var.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
            if (z2VarO2.a()) {
                z2VarO2.f199952a.t(z2VarO2.f199953b);
            }
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j1.u().h() + "trackroom/");
        sb6.append("trackroominfolist.info");
        String string = sb6.toString();
        this.f419304a = string;
        this.f419306c = new q3(Looper.getMainLooper());
        if (this.f419305b != null) {
            return;
        }
        if (!w6.k(string)) {
            this.f419305b = new w03.b();
            return;
        }
        try {
            this.f419305b = (w03.b) new w03.b().parseFrom(w6.O(string, 0, -1));
        } catch (Exception e16) {
            m2.n("MicroMsg.TrackRoomListMgr", e16, "", new Object[0]);
            this.f419305b = new w03.b();
        }
    }

    public final void a(String str, String str2, String str3) {
        Iterator it = this.f419307d.iterator();
        while (it.hasNext()) {
            this.f419306c.post(new w0(this, (xv0.c) it.next(), str, str2, str3));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003c, code lost:
    
        if (r1 == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
    
        g(r1.f388246d, null, 0.0d, 0.0d, "", "", "");
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0055, code lost:
    
        return new java.util.LinkedList();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized java.util.LinkedList b(java.lang.String r13) {
        /*
            r12 = this;
            monitor-enter(r12)
            w03.b r0 = r12.f419305b     // Catch: java.lang.Throwable -> L56
            java.util.LinkedList r0 = r0.f388252d     // Catch: java.lang.Throwable -> L56
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L56
        L9:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L56
            if (r1 == 0) goto L3b
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L56
            w03.a r1 = (w03.a) r1     // Catch: java.lang.Throwable -> L56
            java.lang.String r2 = r1.f388246d     // Catch: java.lang.Throwable -> L56
            boolean r2 = r2.equals(r13)     // Catch: java.lang.Throwable -> L56
            if (r2 == 0) goto L9
            java.lang.Class<iw.i> r0 = iw.i.class
            bv4.m r0 = bv4.n0.c(r0)     // Catch: java.lang.Throwable -> L56
            iw.i r0 = (iw.i) r0     // Catch: java.lang.Throwable -> L56
            hw.a r0 = (hw.a) r0     // Catch: java.lang.Throwable -> L56
            r0.getClass()     // Catch: java.lang.Throwable -> L56
            boolean r13 = nt0.s1.u(r13)     // Catch: java.lang.Throwable -> L56
            if (r13 == 0) goto L31
            goto L3c
        L31:
            java.util.LinkedList r13 = r1.f388247e     // Catch: java.lang.Throwable -> L56
            java.lang.Object r13 = r13.clone()     // Catch: java.lang.Throwable -> L56
            java.util.LinkedList r13 = (java.util.LinkedList) r13     // Catch: java.lang.Throwable -> L56
            monitor-exit(r12)
            return r13
        L3b:
            r1 = 0
        L3c:
            if (r1 == 0) goto L4f
            java.lang.String r3 = r1.f388246d     // Catch: java.lang.Throwable -> L56
            r4 = 0
            r5 = 0
            r7 = 0
            java.lang.String r9 = ""
            java.lang.String r10 = ""
            java.lang.String r11 = ""
            r2 = r12
            r2.g(r3, r4, r5, r7, r9, r10, r11)     // Catch: java.lang.Throwable -> L56
        L4f:
            java.util.LinkedList r13 = new java.util.LinkedList     // Catch: java.lang.Throwable -> L56
            r13.<init>()     // Catch: java.lang.Throwable -> L56
            monitor-exit(r12)
            return r13
        L56:
            r13 = move-exception
            monitor-exit(r12)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: x03.x0.b(java.lang.String):java.util.LinkedList");
    }

    public synchronized w03.a c(String str) {
        Iterator it = this.f419305b.f388252d.iterator();
        while (it.hasNext()) {
            w03.a aVar = (w03.a) it.next();
            if (aVar.f388246d.equals(str)) {
                return aVar;
            }
        }
        return null;
    }

    public final boolean d(w03.b bVar) {
        bVar.f388252d.size();
        boolean zIsEmpty = bVar.f388252d.isEmpty();
        String str = this.f419304a;
        if (zIsEmpty) {
            w6.h(str);
            return true;
        }
        try {
            byte[] byteArray = bVar.toByteArray();
            w6.T(str, byteArray, 0, byteArray.length);
            return true;
        } catch (Exception e16) {
            m2.n("MicroMsg.TrackRoomListMgr", e16, "", new Object[0]);
            return false;
        }
    }

    public boolean e() {
        Iterator it = this.f419305b.f388252d.iterator();
        while (it.hasNext()) {
            w03.a aVar = (w03.a) it.next();
            aVar.f388247e.size();
            Iterator it5 = aVar.f388247e.iterator();
            while (it5.hasNext()) {
                if (((String) it5.next()).equals(w1.s())) {
                    m2.j("MicroMsg.TrackRoomListMgr", "now is sharing location..", null);
                    return true;
                }
            }
        }
        return false;
    }

    public boolean f(String str) {
        return b(str).size() > 0;
    }

    public synchronized void g(String str, LinkedList linkedList, double d16, double d17, String str2, String str3, String str4) {
        if (linkedList == null) {
            linkedList = new LinkedList();
        }
        m2.j("MicroMsg.TrackRoomListMgr", "updateList talk: %s,  size: %d %f %f", str, Integer.valueOf(linkedList.size()), Double.valueOf(d16), Double.valueOf(d17));
        LinkedList linkedList2 = (LinkedList) linkedList.clone();
        boolean zIsEmpty = linkedList2.isEmpty();
        Iterator it = this.f419305b.f388252d.iterator();
        while (it.hasNext()) {
            w03.a aVar = (w03.a) it.next();
            if (aVar.f388246d.equals(str)) {
                if (zIsEmpty) {
                    this.f419305b.f388252d.remove(aVar);
                } else {
                    aVar.f388247e = linkedList2;
                    aVar.f388250h = str2;
                    aVar.f388249g = d16;
                    aVar.f388248f = d17;
                }
                d(this.f419305b);
                a(str, str3, str4);
                return;
            }
        }
        if (!zIsEmpty) {
            w03.a aVar2 = new w03.a();
            aVar2.f388246d = str;
            aVar2.f388247e = linkedList2;
            aVar2.f388250h = str2;
            aVar2.f388249g = d16;
            aVar2.f388248f = d17;
            this.f419305b.f388252d.add(aVar2);
        }
        d(this.f419305b);
        a(str, str3, str4);
    }
}
