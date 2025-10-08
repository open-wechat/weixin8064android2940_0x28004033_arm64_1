package jl2;

import android.view.View;
import android.view.WindowManager;
import bv4.n0;
import com.tencent.mm.protocal.protobuf.FinderTipsShowEntranceExtInfo;
import dz0.w6;
import java.util.ArrayList;
import java.util.LinkedList;
import ph5.c0;
import pp2.f5;
import pp2.z8;
import wq4.kr2;
import wq4.l70;
import wq4.lk2;
import wq4.lq2;
import wq4.o30;
import wq4.p50;
import wq4.ua5;
import wq4.vc5;
import wq4.xc5;
import wq4.zc5;

/* loaded from: classes9.dex */
public final class m {

    /* renamed from: a */
    public static final m f280885a = new m();

    /* renamed from: b */
    public static boolean f280886b;

    /* renamed from: c */
    public static WindowManager f280887c;

    /* renamed from: d */
    public static View f280888d;

    /* renamed from: e */
    public static final ArrayList f280889e;

    /* renamed from: f */
    public static final ArrayList f280890f;

    static {
        ArrayList arrayList = new ArrayList(c0.i("\u89c6\u9891\u53f7", "\u76f4\u64ad", "\u542c\u4e00\u542c", "\u770b\u4e00\u770b", "\u957f\u89c6\u9891", "\u56fe\u6587(\u4e0b\u7ebf)", "\u641c\u4e00\u641c", "\u6e38\u620f"));
        f280889e = arrayList;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add("\u666e\u901a\u7ea2\u70b9(\u63a8\u8350)");
            arrayList3.add("s\u7ea7\u7ea2\u70b9");
            arrayList2.add(arrayList3);
        }
        f280890f = arrayList2;
    }

    public static final void a(m mVar, String str, String str2, int i16, int i17, boolean z16) {
        LinkedList linkedList;
        mVar.getClass();
        lk2 lk2Var = new lk2();
        lk2Var.f404144q = k12.b.f285577e.m0();
        lk2Var.f404138h = "tipsId_" + str + '_' + i17 + '_' + System.nanoTime();
        lk2Var.f404151x = "tipsUuid_" + str + '_' + i17 + '_' + System.nanoTime();
        lk2Var.f404139i = 1800;
        LinkedList linkedList2 = lk2Var.f404137g;
        kr2 kr2Var = new kr2();
        kr2Var.f403376h = 1;
        kr2Var.f403377i = str;
        kr2Var.f403372d = 999;
        kr2Var.f403384s = z16 ? 1 : 0;
        l70 l70Var = new l70();
        kr2Var.B = l70Var;
        kr2Var.f403379n = 1;
        FinderTipsShowEntranceExtInfo finderTipsShowEntranceExtInfo = new FinderTipsShowEntranceExtInfo();
        finderTipsShowEntranceExtInfo.set(0, -4688240171222493109L);
        kr2Var.f403380o = j42.b.a(finderTipsShowEntranceExtInfo);
        lq2 lq2Var = new lq2();
        l70Var.f403811d = lq2Var;
        LinkedList linkedList3 = lq2Var.f404318d;
        if (linkedList3 == null) {
            linkedList3 = new LinkedList();
        }
        lq2Var.f404318d = linkedList3;
        zc5 zc5Var = new zc5();
        zc5Var.f415925d = 1;
        xc5 xc5Var = new xc5();
        zc5Var.f415926e = xc5Var;
        xc5Var.f414207d = new p50();
        xc5 xc5Var2 = zc5Var.f415926e;
        p50 p50Var = xc5Var2 != null ? xc5Var2.f414207d : null;
        if (p50Var != null) {
            p50Var.f407094d = str2 + "_test_ori";
        }
        xc5 xc5Var3 = zc5Var.f415926e;
        p50 p50Var2 = xc5Var3 != null ? xc5Var3.f414207d : null;
        if (p50Var2 != null) {
            ua5 ua5Var = new ua5();
            ua5Var.f411445d = 1;
            p50Var2.f407096f = ua5Var;
        }
        xc5 xc5Var4 = zc5Var.f415926e;
        if (xc5Var4 != null) {
            xc5Var4.f414208e = new p50();
        }
        xc5 xc5Var5 = zc5Var.f415926e;
        p50 p50Var3 = xc5Var5 != null ? xc5Var5.f414208e : null;
        if (p50Var3 != null) {
            p50Var3.f407094d = str2 + "_test_thu";
        }
        xc5 xc5Var6 = zc5Var.f415926e;
        p50 p50Var4 = xc5Var6 != null ? xc5Var6.f414208e : null;
        if (p50Var4 != null) {
            ua5 ua5Var2 = new ua5();
            ua5Var2.f411445d = 1;
            p50Var4.f407096f = ua5Var2;
        }
        vc5 vc5Var = new vc5();
        zc5Var.f415927f = vc5Var;
        vc5Var.f412407d = new o30();
        vc5 vc5Var2 = zc5Var.f415927f;
        o30 o30Var = vc5Var2 != null ? vc5Var2.f412407d : null;
        if (o30Var != null) {
            o30Var.f406218f = 0;
        }
        lq2 lq2Var2 = l70Var.f403811d;
        if (lq2Var2 != null && (linkedList = lq2Var2.f404318d) != null) {
            linkedList.add(zc5Var);
        }
        linkedList2.add(kr2Var);
        lk2Var.f404135e = i16;
        lk2Var.f404153z = i17;
        z8.u0(((w6) ((f5) n0.c(f5.class))).ke(), lk2Var, "RedDotMock", null, false, null, 28, null);
    }
}
