package dv0;

import android.util.Log;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;
import tq4.lf;
import wq4.b20;
import wq4.b4;
import wq4.jh0;
import wq4.kh0;
import wq4.nh5;

/* loaded from: classes4.dex */
public final class l {

    /* renamed from: a */
    public static final l f216365a = new l();

    /* renamed from: b */
    public static final oh5.g f216366b = oh5.h.a(j.f216344d);

    /* renamed from: c */
    public static final oh5.g f216367c = oh5.h.a(i.f216332d);

    public static final void a(l lVar, jh0 jh0Var) {
        lVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DoCmdErrorHandler", "tryClean() called", null);
        long jC = kc.c();
        int size = jh0Var.f402369d.size();
        LinkedList items = jh0Var.f402369d;
        kotlin.jvm.internal.o.f(items, "items");
        List listD0 = ph5.n0.D0(items, new k());
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (jC - ((kh0) obj).f403126g < 604800000) {
                arrayList.add(obj);
            }
        }
        int size2 = arrayList.size();
        Collection collectionJ0 = arrayList;
        if (size2 > 10) {
            collectionJ0 = ph5.n0.J0(arrayList, 10);
        }
        LinkedList linkedList = new LinkedList(collectionJ0);
        jh0Var.f402369d = linkedList;
        int size3 = linkedList.size();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DoCmdErrorHandler", "tryClean() end called cost:" + (System.currentTimeMillis() - jCurrentTimeMillis) + " beforeSize:" + size + " afterSize:" + size3, null);
        Object value = ((oh5.n) f216366b).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((r4) value).D(rg0.j1.b().j(), jh0Var.toByteArray());
    }

    public final void b(b20 cmdItem, Throwable e16, int i16) {
        int i17;
        kotlin.jvm.internal.o.g(cmdItem, "cmdItem");
        kotlin.jvm.internal.o.g(e16, "e");
        int i18 = cmdItem.f395256d;
        if (i18 != 5) {
            i17 = 0;
        } else {
            try {
                nh5 nh5Var = cmdItem.f395257e;
                byte[] bArr = nh5Var != null ? nh5Var.f405660f.f181696a : null;
                b4 b4Var = new b4();
                b4Var.parseFrom(bArr);
                i17 = b4Var.f395286g;
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.DoCmdErrorHandler", th6, "CmdItem.getMsgType error cmdId:" + i18, new Object[0]);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DoCmdErrorHandler", "collectError() called with cmdid:" + cmdItem.f395256d + " msgType:" + i17 + " callSource:" + i16, null);
        String stackTraceString = Log.getStackTraceString(e16);
        kotlin.jvm.internal.o.f(stackTraceString, "getStackTraceString(...)");
        String strS = wk5.i0.s(stackTraceString, ',', ' ', false, 4, null);
        kh0 kh0Var = new kh0();
        kh0Var.f403123d = cmdItem;
        boolean z16 = true;
        String str = String.format("%08X", Arrays.copyOf(new Object[]{Integer.valueOf(lf.f366626g)}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        kh0Var.f403124e = str;
        kh0Var.f403125f = com.tencent.mm.sdk.platformtools.z.f182620e;
        kh0Var.f403126g = kc.c();
        kh0Var.f403127h = strS;
        kh0Var.f403128i = i16;
        kh0Var.f403129m = i17;
        oh5.g gVar = f216367c;
        ((jh0) ((oh5.n) gVar).getValue()).f402369d.add(kh0Var);
        jh0 jh0Var = (jh0) ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.g(jh0Var, "<this>");
        Object value = ((oh5.n) f216366b).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((r4) value).D(rg0.j1.b().j(), jh0Var.toByteArray());
        ((rd5.t0) rd5.t0.f344539d).h(new h(cmdItem, kh0Var, strS), "DoCmdErrorHandler.Report");
        int i19 = com.tencent.mm.sdk.platformtools.z.f182623h;
        if (!(i19 == 788529167 || i19 == 788529166) && !vs4.c.a()) {
            z16 = false;
        }
        if (z16 && v55.c1.f378898a.a() && !(e16 instanceof nt0.c)) {
            try {
                s.e.a(bv4.n0.c(com.tencent.mm.app.n2.class));
                kotlin.jvm.internal.o.f(rg0.j1.b().j(), "getUinString(...)");
                throw null;
            } catch (Throwable th7) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.DoCmdErrorHandler", th7, "showDebugInfo err", new Object[0]);
            }
        }
    }
}
