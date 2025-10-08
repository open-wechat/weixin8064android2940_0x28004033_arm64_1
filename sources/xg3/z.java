package xg3;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes6.dex */
public class z {

    /* renamed from: a, reason: collision with root package name */
    public long f423555a;

    /* renamed from: b, reason: collision with root package name */
    public final a0 f423556b;

    /* renamed from: d, reason: collision with root package name */
    public final int f423558d = 1;

    /* renamed from: e, reason: collision with root package name */
    public final int f423559e = 2;

    /* renamed from: f, reason: collision with root package name */
    public int f423560f = 0;

    /* renamed from: c, reason: collision with root package name */
    public final List f423557c = new ArrayList();

    public z(String str) {
        this.f423556b = new a0(str);
    }

    public static char a(z zVar, String str) {
        zVar.getClass();
        if (x8.K0(str)) {
            return '~';
        }
        return str.charAt(0);
    }

    public void b(y yVar) {
        List list = this.f423557c;
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            if (((y) it.next()) == yVar) {
                return;
            }
        }
        ((ArrayList) list).add(yVar);
    }

    public void c(List list) {
        a0 a0Var = this.f423556b;
        LinkedList linkedListB = a0Var.b();
        if (linkedListB == null) {
            m2.e("MicroMsg.Plugin.MailAddrMgr", "addrs is null", null);
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            u uVar = (u) it.next();
            if (uVar == null) {
                m2.e("MicroMsg.Plugin.MailAddrMgr", "addr is null", null);
            } else {
                int iIndexOf = linkedListB.indexOf(new e1(uVar));
                if (iIndexOf != -1) {
                    ((e1) linkedListB.get(iIndexOf)).f423520g++;
                }
            }
        }
        a0Var.c(linkedListB);
    }

    public void d() {
        int i16 = this.f423560f;
        int i17 = this.f423558d;
        if (i16 == i17) {
            return;
        }
        boolean z16 = x8.f182599a;
        if (System.currentTimeMillis() - this.f423555a <= 600000) {
            Iterator it = ((ArrayList) this.f423557c).iterator();
            while (it.hasNext()) {
                ((y) it.next()).a();
            }
        } else {
            this.f423560f = i17;
            this.f423555a = System.currentTimeMillis();
            com.tencent.mm.ipcinvoker.d0.d(a3.f181961b, new IPCVoid(), wg3.k.class, new x(this));
        }
    }

    public List e(String str) {
        String str2;
        String str3;
        String str4;
        ArrayList arrayList = new ArrayList();
        LinkedList linkedListB = this.f423556b.b();
        if (linkedListB != null) {
            arrayList.addAll(linkedListB);
        }
        if (this.f423560f == 0) {
            d();
        }
        Collections.sort(arrayList, new v(this));
        if (str == null || str.length() == 0) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            u uVar = (u) it.next();
            if (uVar != null && (((str2 = uVar.f423518e) != null && str2.contains(str)) || (((str3 = uVar.f423521h) != null && str3.contains(str)) || ((str4 = uVar.f423519f) != null && str4.contains(str))))) {
                arrayList2.add(uVar);
            }
        }
        return arrayList2;
    }

    public void f(y yVar) {
        List list = this.f423557c;
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            y yVar2 = (y) it.next();
            if (yVar2 == yVar) {
                ((ArrayList) list).remove(yVar2);
                return;
            }
        }
    }

    public void finalize() {
        ((ArrayList) this.f423557c).clear();
    }
}
