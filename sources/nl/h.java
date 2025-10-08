package nl;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.l0;
import wq4.b20;
import wq4.b4;
import wq4.c20;
import wq4.nh5;
import wq4.oh5;
import wq4.qk4;
import wq4.wi4;
import yy0.j1;

/* loaded from: classes11.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final h f312545a = new h();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f312546b;

    static {
        oh5.i iVar = oh5.i.f319903d;
        oh5.h.b(iVar, g.f312542d);
        oh5.h.b(iVar, e.f312537d);
        oh5.h.b(iVar, f.f312539d);
        oh5.h.b(iVar, c.f312532d);
        oh5.h.b(iVar, a.f312523d);
        f312546b = oh5.h.b(iVar, b.f312531d);
    }

    public final void a(b4 add) {
        kotlin.jvm.internal.o.g(add, "add");
        if (((Boolean) ((oh5.n) j.f312555a).getValue()).booleanValue()) {
            oh5.g gVar = f312546b;
            synchronized (((Map) gVar.getValue())) {
                h hVar = f312545a;
                ((Map) gVar.getValue()).remove(Long.valueOf(add.f395294r));
                m2.j("MiroMsg.proc.MsgTracker", "freeAddMsg: add=" + hVar.c(add) + ':' + add.hashCode() + ", id=" + add.f395283d + ':' + add.f395294r, null);
            }
        }
    }

    public final int b(Object obj) {
        if (obj == null) {
            return 0;
        }
        boolean z16 = obj instanceof wi4;
        h hVar = f312545a;
        if (z16) {
            wi4 wi4Var = (wi4) obj;
            LinkedList CmdList = wi4Var.f413453i;
            kotlin.jvm.internal.o.f(CmdList, "CmdList");
            ArrayList arrayList = new ArrayList(ph5.d0.q(CmdList, 10));
            Iterator it = CmdList.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(hVar.b((b20) it.next())));
            }
            Object[] array = arrayList.toArray(new Object[0]);
            l0 l0Var = new l0(7);
            l0Var.a(Integer.valueOf(b(wi4Var.f413448d)));
            l0Var.a(Integer.valueOf(b(wi4Var.f413449e)));
            l0Var.a(Integer.valueOf(b(Integer.valueOf(wi4Var.f413450f))));
            l0Var.a(Integer.valueOf(b(Integer.valueOf(wi4Var.f413451g))));
            l0Var.a(Integer.valueOf(b(Integer.valueOf(wi4Var.f413452h))));
            l0Var.b(array);
            l0Var.a(Integer.valueOf(b(Integer.valueOf(wi4Var.f413454m))));
            return Objects.hash(l0Var.d(new Object[l0Var.c()]));
        }
        if (obj instanceof qk4) {
            qk4 qk4Var = (qk4) obj;
            return Objects.hash(Integer.valueOf(b(Integer.valueOf(qk4Var.f408358d))), Integer.valueOf(b(qk4Var.f408359e)), Integer.valueOf(b(Integer.valueOf(qk4Var.f408360f))), Integer.valueOf(b(qk4Var.f408361g)), Integer.valueOf(b(Integer.valueOf(qk4Var.f408362h))), Integer.valueOf(b(Integer.valueOf(qk4Var.f408363i))), Integer.valueOf(b(Integer.valueOf(qk4Var.f408364m))));
        }
        if (obj instanceof b4) {
            return c((b4) obj);
        }
        if (obj instanceof b20) {
            b20 b20Var = (b20) obj;
            return Objects.hash(Integer.valueOf(b20Var.f395256d), Integer.valueOf(b(b20Var.f395257e)));
        }
        if (!(obj instanceof c20)) {
            if (obj instanceof oh5) {
                String strG = j1.g((oh5) obj);
                if (strG == null) {
                    return 0;
                }
                return strG.hashCode();
            }
            if (!(obj instanceof nh5)) {
                return obj.hashCode();
            }
            byte[] bArrD = j1.d((nh5) obj);
            if (bArrD == null) {
                return 0;
            }
            return Arrays.hashCode(bArrD);
        }
        c20 c20Var = (c20) obj;
        LinkedList List = c20Var.f396095e;
        kotlin.jvm.internal.o.f(List, "List");
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(List, 10));
        Iterator it5 = List.iterator();
        while (it5.hasNext()) {
            arrayList2.add(Integer.valueOf(hVar.b((b20) it5.next())));
        }
        Object[] array2 = arrayList2.toArray(new Object[0]);
        l0 l0Var2 = new l0(2);
        l0Var2.a(Integer.valueOf(b(Integer.valueOf(c20Var.f396094d))));
        l0Var2.b(array2);
        return Objects.hash(l0Var2.d(new Object[l0Var2.c()]));
    }

    public final int c(b4 addMsg) {
        kotlin.jvm.internal.o.g(addMsg, "addMsg");
        return Objects.hash(Integer.valueOf(b(Integer.valueOf(addMsg.f395283d))), Integer.valueOf(b(addMsg.f395284e)), Integer.valueOf(b(addMsg.f395285f)), Integer.valueOf(b(Integer.valueOf(addMsg.f395286g))), Integer.valueOf(b(addMsg.f395287h)), Integer.valueOf(b(Integer.valueOf(addMsg.f395288i))), Integer.valueOf(b(Integer.valueOf(addMsg.f395289m))), Integer.valueOf(b(addMsg.f395290n)), Integer.valueOf(b(Integer.valueOf(addMsg.f395291o))), Integer.valueOf(b(addMsg.f395292p)), Integer.valueOf(b(addMsg.f395293q)), Integer.valueOf(b(Long.valueOf(addMsg.f395294r))), Integer.valueOf(b(Integer.valueOf(addMsg.f395295s))));
    }
}
