package wp4;

import bv4.n0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.storage.w2;
import com.tencent.mm.vfs.q7;
import cw3.a0;
import dw0.x0;
import java.util.HashMap;
import pq3.p2;
import rg0.j1;

/* loaded from: classes10.dex */
public final /* synthetic */ class b$$a implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        System.currentTimeMillis();
        boolean[] zArr = b.f394258a;
        if (!zArr[5] && !b.a(vj0.b.z())) {
            g0.INSTANCE.y(951, 5);
            zArr[5] = true;
        }
        if (!zArr[7] && !b.a(vj0.b.l())) {
            g0.INSTANCE.y(951, 7);
            zArr[7] = true;
        }
        if (!zArr[8] && !b.a(vj0.b.h0())) {
            g0.INSTANCE.y(951, 8);
            zArr[8] = true;
        }
        if (!zArr[9]) {
            StringBuilder sb6 = new StringBuilder();
            j1.i();
            sb6.append(j1.u().e());
            sb6.append("emoji/");
            if (!b.a(sb6.toString())) {
                g0.INSTANCE.y(951, 9);
                zArr[9] = true;
            }
        }
        if (!zArr[10]) {
            StringBuilder sb7 = new StringBuilder();
            j1.i();
            sb7.append(j1.u().e());
            sb7.append("record/");
            if (!b.a(sb7.toString())) {
                g0.INSTANCE.y(951, 10);
                zArr[10] = true;
            }
        }
        if (!zArr[11] && !b.a(((p2) ((a0) n0.c(a0.class))).aa())) {
            g0.INSTANCE.y(951, 11);
            zArr[11] = true;
        }
        if (!zArr[12] && !b.a(w2.a())) {
            g0.INSTANCE.y(951, 12);
            zArr[12] = true;
        }
        if (!zArr[13] && !b.a(py2.a.a())) {
            g0.INSTANCE.y(951, 13);
            zArr[13] = true;
        }
        if (!zArr[14] && !b.a(py2.a.b())) {
            g0.INSTANCE.y(951, 14);
            zArr[14] = true;
        }
        if (!zArr[15]) {
            StringBuilder sb8 = new StringBuilder();
            j1.i();
            sb8.append(j1.u().e());
            sb8.append("video/");
            if (!b.a(sb8.toString())) {
                g0.INSTANCE.y(951, 15);
                zArr[15] = true;
            }
        }
        if (!zArr[16]) {
            HashMap map = x0.f216760a;
            if (!b.a(q7.b("voice") + "/")) {
                g0.INSTANCE.y(951, 16);
                zArr[16] = true;
            }
        }
        if (!zArr[17]) {
            HashMap map2 = x0.f216760a;
            if (!b.a(q7.b("voice2") + "/")) {
                g0.INSTANCE.y(951, 17);
                zArr[17] = true;
            }
        }
        if (!zArr[18]) {
            StringBuilder sb9 = new StringBuilder();
            j1.i();
            sb9.append(j1.u().e());
            sb9.append("dbback/");
            if (!b.a(sb9.toString())) {
                g0.INSTANCE.y(951, 18);
                zArr[18] = true;
            }
        }
        if (!zArr[19]) {
            StringBuilder sb10 = new StringBuilder();
            j1.i();
            sb10.append(j1.u().e());
            sb10.append("mailapp/");
            if (!b.a(sb10.toString())) {
                g0.INSTANCE.y(951, 19);
                zArr[19] = true;
            }
        }
        if (!zArr[20]) {
            StringBuilder sb11 = new StringBuilder();
            j1.i();
            sb11.append(j1.u().e());
            sb11.append("openim/");
            if (!b.a(sb11.toString())) {
                g0.INSTANCE.y(951, 20);
                zArr[20] = true;
            }
        }
        System.currentTimeMillis();
    }
}
