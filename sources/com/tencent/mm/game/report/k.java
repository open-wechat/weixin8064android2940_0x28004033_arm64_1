package com.tencent.mm.game.report;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.wxmm.v2helper;
import java.util.LinkedList;
import rg0.j1;
import rg0.m;
import tq4.lf;
import vn.q;

/* loaded from: classes6.dex */
public abstract class k {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f64205b;

    /* renamed from: a, reason: collision with root package name */
    public static final LinkedList f64204a = new LinkedList();

    /* renamed from: c, reason: collision with root package name */
    public static final String f64206c = "log_id";

    /* renamed from: d, reason: collision with root package name */
    public static final String f64207d = "log_ext";

    public static void a(td0.b bVar) {
        if (!a3.q()) {
            Bundle bundle = new Bundle();
            bundle.putInt(f64206c, bVar.f363623a);
            bundle.putString(f64207d, bVar.f363624b);
            d0.d(z9.f182649a, bundle, j.class, null);
            return;
        }
        synchronized (k.class) {
            if (!j1.b().m() || m.s()) {
                m2.s("MicroMsg.ReportService", "report, account not ready", null);
            } else if (bVar != null) {
                f64204a.add(bVar);
                b();
            }
        }
    }

    public static synchronized void b() {
        if (f64205b) {
            m2.j("MicroMsg.ReportService", "tryDoScene isBusy", null);
            return;
        }
        LinkedList linkedList = f64204a;
        if (x8.L0(linkedList)) {
            m2.j("MicroMsg.ReportService", "waitingList is null", null);
            return;
        }
        td0.b bVar = (td0.b) linkedList.remove(0);
        if (bVar != null) {
            f64205b = true;
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66576c = "/cgi-bin/micromsg-bin/gamereportkv";
            lVar.f66577d = v2helper.EMethodPcMicLevel;
            lVar.f66578e = 0;
            lVar.f66579f = 0;
            wd0.c cVar = new wd0.c();
            cVar.f390561d = lf.f366622c;
            cVar.f390562e = lf.f366621b;
            cVar.f390563f = lf.f366624e;
            cVar.f390564g = q.f384897f;
            cVar.f390565h = k2.d();
            cVar.f390566i = bVar.f363623a;
            cVar.f390567m = bVar.f363624b;
            lVar.f66574a = cVar;
            lVar.f66575b = new wd0.d();
            c3.d(lVar.a(), new i(), false);
        } else {
            b();
        }
    }
}
