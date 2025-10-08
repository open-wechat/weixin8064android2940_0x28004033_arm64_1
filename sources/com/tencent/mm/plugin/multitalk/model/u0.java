package com.tencent.mm.plugin.multitalk.model;

import com.tencent.mars.smc.IDKey;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public abstract class u0 {

    /* renamed from: a */
    public static int f141335a;

    /* renamed from: b */
    public static int f141336b;

    /* renamed from: c */
    public static int f141337c;

    /* renamed from: d */
    public static int f141338d;

    /* renamed from: e */
    public static int f141339e;

    /* renamed from: f */
    public static int f141340f;

    /* renamed from: g */
    public static int f141341g;

    /* renamed from: h */
    public static int f141342h;

    /* renamed from: i */
    public static int f141343i;

    public static void a(int i16) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Integer numValueOf = Integer.valueOf(i16);
        r83.g gVar = r83.g.f343355a;
        g0Var.c(26010, numValueOf, Long.valueOf(r83.g.f343356b), 0L, Integer.valueOf(k83.a1.f287264J));
    }

    public static final void b(int i16, int i17) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(220L, i16, i17, false);
    }

    public static final void c(boolean z16) {
        ArrayList arrayList = new ArrayList();
        IDKey iDKey = new IDKey();
        iDKey.SetID(220);
        iDKey.SetKey(3);
        iDKey.SetValue(1L);
        arrayList.add(iDKey);
        if (z16) {
            IDKey iDKey2 = new IDKey();
            iDKey2.SetID(220);
            iDKey2.SetKey(4);
            iDKey2.SetValue(1L);
            arrayList.add(iDKey2);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.j(arrayList, false, false);
    }

    public static final void d(boolean z16) {
        ArrayList arrayList = new ArrayList();
        IDKey iDKey = new IDKey();
        iDKey.SetID(220);
        iDKey.SetKey(5);
        iDKey.SetValue(1L);
        arrayList.add(iDKey);
        if (z16) {
            IDKey iDKey2 = new IDKey();
            iDKey2.SetID(220);
            iDKey2.SetKey(6);
            iDKey2.SetValue(1L);
            arrayList.add(iDKey2);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.j(arrayList, false, false);
    }

    public static final void e(int i16, String str) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12723, Integer.valueOf(i16), str);
    }

    public static final void f(int i16, boolean z16, int i17, String str, int i18) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12727, Integer.valueOf(i16), Integer.valueOf(z16 ? 1 : 2), Integer.valueOf(i17), Integer.valueOf(i16), str, Integer.valueOf(i18));
    }

    public static final void g(int i16, String str, int i17) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19424, Integer.valueOf(i16), 0, Integer.valueOf(i17), str);
    }

    public static void h(boolean z16, boolean z17) {
        int i16 = !z16 ? 2 : 1;
        int i17 = z17 ? 1 : 2;
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Integer numValueOf = Integer.valueOf(i16);
        r83.g gVar = r83.g.f343355a;
        g0Var.c(19424, numValueOf, 0L, Integer.valueOf(i17), r83.g.f343361g, Long.valueOf(r83.g.f343356b));
    }
}
