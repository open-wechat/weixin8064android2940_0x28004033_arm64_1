package vn3;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.e0;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import oy1.e;
import ph5.c0;
import wk5.i0;
import wq4.nk5;
import wq4.rj5;
import wq4.s2;
import wq4.tk3;
import wq4.yb4;

/* loaded from: classes8.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f385091a;

    /* renamed from: b, reason: collision with root package name */
    public static final ArrayList f385092b;

    /* renamed from: c, reason: collision with root package name */
    public static final ArrayList f385093c;

    static {
        c cVar = new c();
        f385091a = cVar;
        ArrayList arrayListD = c0.d("https://c.weixin.com/g/");
        f385092b = arrayListD;
        ArrayList arrayListD2 = c0.d("https://work.weixin.qq.com/gm/");
        f385093c = arrayListD2;
        String strFa = ((e) ((e0) n0.c(e0.class))).Fa(iw1.c0.clicfg_scan_openim_normal_room_report_url_prefix, "", true);
        o.d(strFa);
        cVar.a(strFa, arrayListD);
        String strFa2 = ((e) ((e0) n0.c(e0.class))).Fa(iw1.c0.clicfg_scan_openim_multi_room_report_url_prefix, "", true);
        o.d(strFa2);
        cVar.a(strFa2, arrayListD2);
        m2.j("MicroMsg.ScanOpenIMReporter", "initScanOpenIMReporter normalRoomUrlList: " + strFa + ", multiRoomUrlList: " + strFa2, null);
    }

    public final void a(String str, ArrayList arrayList) {
        for (String str2 : wk5.n0.b0(str, new String[]{";"}, false, 0, 6, null)) {
            if ((str2.length() > 0) && !arrayList.contains(str2)) {
                arrayList.add(str2);
            }
        }
    }

    public final void b(String str, int i16, nk5 nk5Var) {
        boolean z16;
        boolean z17;
        Integer num;
        if (str == null) {
            return;
        }
        Iterator it = f385092b.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            }
            String str2 = (String) it.next();
            if (i0.w(str, str2, false)) {
                m2.j("MicroMsg.ScanOpenIMReporter", "isNormalRoomUrl isNormalRoomUrl: " + str + ", prefix: " + str2, null);
                z16 = true;
                break;
            }
        }
        if (z16) {
            num = 1;
        } else {
            Iterator it5 = f385093c.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    z17 = false;
                    break;
                }
                String str3 = (String) it5.next();
                if (i0.w(str, str3, false)) {
                    m2.j("MicroMsg.ScanOpenIMReporter", "isMultiRoomUrl isMultiRoomUrl: " + str + ", prefix: " + str3, null);
                    z17 = true;
                    break;
                }
            }
            num = z17 ? 2 : null;
        }
        if (num != null) {
            int iIntValue = num.intValue();
            rj5 rj5Var = new rj5();
            rj5Var.f409100d = i16;
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(i16);
            objArr[1] = Integer.valueOf(nk5Var != null ? nk5Var.f405722e : 0);
            m2.j("MicroMsg.ScanOpenIMReporter", "buildSearchContactContext getA8KeyScene: %s, subScene: %s", objArr);
            if (nk5Var != null) {
                rj5Var.f409101e = nk5Var.f405722e;
                String str4 = nk5Var.f405723f;
                rj5Var.f409102f = str4;
                rj5Var.f409103g = nk5Var.f405724g;
                rj5Var.f409104h = nk5Var.f405725h;
                rj5Var.f409105i = nk5Var.f405726i;
                if (str4 != null) {
                    m2.j("MicroMsg.ScanOpenIMReporter", "buildSearchContactContext search_context: %s", str4);
                }
                yb4 yb4Var = nk5Var.f405724g;
                if (yb4Var != null) {
                    m2.j("MicroMsg.ScanOpenIMReporter", "buildSearchContactContext miniprogramContext: %s, %s", yb4Var.f415084d, Integer.valueOf(yb4Var.f415085e));
                }
                s2 s2Var = nk5Var.f405725h;
                if (s2Var != null) {
                    m2.j("MicroMsg.ScanOpenIMReporter", "buildSearchContactContext adContext: %s, %s", Integer.valueOf(s2Var.f409519d), Long.valueOf(nk5Var.f405725h.f409520e));
                }
                tk3 tk3Var = nk5Var.f405726i;
                if (tk3Var != null) {
                    m2.j("MicroMsg.ScanOpenIMReporter", "buildSearchContactContext h5Context: %s", tk3Var.f410823d);
                }
            }
            m2.j("MicroMsg.ScanOpenIMReporter", "reportJoinOpenIMRoom url: " + str + ", reportType: " + iIntValue, null);
            new a(iIntValue, str, rj5Var).j().i(b.f385090a);
        }
    }
}
