package wr1;

import bv4.n0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.List;
import oy1.e;
import ym5.l;

/* loaded from: classes12.dex */
public abstract class a {

    /* renamed from: a */
    public static Boolean f416783a;

    /* renamed from: b */
    public static int f416784b;

    /* renamed from: c */
    public static int f416785c;

    /* renamed from: d */
    public static int f416786d;

    /* renamed from: e */
    public static final List f416787e = new ArrayList();

    public static boolean a() {
        if (f416783a == null) {
            f416783a = Boolean.valueOf(((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_data_report_is_open_performance_report, false));
            m2.j("Amoeba.DataReportPerformanceReport", "[isOpenPerformanceReport] mIsOpenPerformanceReport : " + f416783a, null);
        }
        if (zr1.a.j()) {
            f416783a = Boolean.TRUE;
        }
        return f416783a.booleanValue();
    }

    public static void b(String str) {
        if (a() && !l.e(str)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("2");
            arrayList.add(str.replace(",", "`"));
            g0.INSTANCE.l(24504, arrayList);
        }
    }
}
