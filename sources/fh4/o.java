package fh4;

import android.os.Looper;
import b45.u5;
import bv4.n0;
import com.tencent.mm.autogen.events.WearActionEvent;
import com.tencent.mm.autogen.events.WearHardDeviceEvent;
import com.tencent.mm.plugin.wear.model.a0;
import com.tencent.mm.plugin.wear.model.b0;
import com.tencent.mm.plugin.wear.model.z;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.q3;
import com.tencent.tav.coremedia.TimeUtil;
import dl.g20;
import dl.j20;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import nt0.b2;
import nt0.n8;
import p53.s1;
import p53.z0;
import qp4.m1;
import rg0.j1;
import wq4.c16;
import wq4.kz6;
import wq4.ow6;
import wq4.pw6;
import wq4.qw6;
import wq4.rw6;
import wq4.tw6;
import wq4.uv6;

/* loaded from: classes10.dex */
public class o extends b {
    @Override // fh4.b
    public List a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(11022);
        arrayList.add(11023);
        arrayList.add(11025);
        arrayList.add(11024);
        arrayList.add(11026);
        arrayList.add(11029);
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // fh4.b
    public byte[] b(int i16, byte[] bArr) throws IOException {
        long jLongValue;
        ((gj1.d) ((hj1.l) n0.c(hj1.l.class))).ga(hj1.b.f262055j, com.tencent.mm.plugin.appbrand.ad.jsapi.c.CTRL_INDEX);
        if (i16 != 11029) {
            switch (i16) {
                case 11022:
                    rw6 rw6Var = new rw6();
                    try {
                        rw6Var.parseFrom(bArr);
                    } catch (IOException unused) {
                    }
                    com.tencent.mm.plugin.wear.model.g.ya().a(new n(rw6Var));
                    b0 b0VarMa = com.tencent.mm.plugin.wear.model.g.ma();
                    String str = rw6Var.f409369d;
                    synchronized (b0VarMa) {
                        if (b0VarMa.f171380a.containsKey(str)) {
                            a0 a0Var = (a0) b0VarMa.f171380a.get(str);
                            a0Var.f171377e = z.REPLY;
                            a0Var.f171376d = 0;
                            m2.j("MicroMsg.Wear.WearNotificationMap", "Update reply success, notification=%s", a0Var);
                        }
                    }
                    dh4.a.b(2, rw6Var.f409372g);
                    dh4.a.a(2);
                    break;
                case 11023:
                    qw6 qw6Var = new qw6();
                    try {
                        qw6Var.parseFrom(bArr);
                    } catch (IOException unused2) {
                    }
                    z0 z0VarA = s1.a();
                    String str2 = qw6Var.f408566d;
                    ((u5) z0VarA).Fa(str2, qw6Var.f408567e, b2.A(str2), 0);
                    ((q3) n8.b().s()).d0(qw6Var.f408566d);
                    dh4.a.b(3, qw6Var.f408568f);
                    dh4.a.a(5);
                    break;
                case 11024:
                    ow6 ow6Var = new ow6();
                    try {
                        ow6Var.parseFrom(bArr);
                    } catch (IOException unused3) {
                    }
                    ((cu1.h) ((gz.g) ((qt1.s) n0.c(qt1.s.class))).aa()).X(a3.f181960a, ow6Var.f406860d, ow6Var.f406861e, -1L);
                    ((q3) n8.b().s()).d0(ow6Var.f406860d);
                    dh4.a.b(7, ow6Var.f406863g);
                    dh4.a.a(3);
                    break;
                case 11025:
                    pw6 pw6Var = new pw6();
                    try {
                        pw6Var.parseFrom(bArr);
                    } catch (IOException unused4) {
                    }
                    z0 z0VarA2 = s1.a();
                    String str3 = pw6Var.f407722d;
                    ((u5) z0VarA2).Fa(str3, pw6Var.f407723e, b2.A(str3), 0);
                    ((cu1.h) ((gz.g) ((qt1.s) n0.c(qt1.s.class))).aa()).X(a3.f181960a, pw6Var.f407722d, pw6Var.f407724f, -1L);
                    ((q3) n8.b().s()).d0(pw6Var.f407722d);
                    dh4.a.b(8, pw6Var.f407726h);
                    dh4.a.a(4);
                    break;
                case 11026:
                    tw6 tw6Var = new tw6();
                    try {
                        tw6Var.parseFrom(bArr);
                    } catch (IOException unused5) {
                    }
                    com.tencent.mm.plugin.wear.model.g.da().getClass();
                    uv6 uv6Var = com.tencent.mm.plugin.wear.model.g.fa().f171413c.f229384a;
                    if (uv6Var != null) {
                        m2.j("MicroMsg.Wear.WearBizLogic", "receive step count %d | time %s", Integer.valueOf(tw6Var.f411130d), m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, tw6Var.f411131e / 1000));
                        kz6 kz6Var = new kz6();
                        c16 c16Var = new c16();
                        int i17 = tw6Var.f411130d;
                        c16Var.f396076d = i17 > 0 ? i17 : 0;
                        c16Var.f396077e = (int) (tw6Var.f411131e / 1000);
                        Calendar calendar = Calendar.getInstance();
                        calendar.setTimeInMillis(tw6Var.f411131e);
                        c16Var.f396078f = calendar.get(1);
                        c16Var.f396079g = calendar.get(2) + 1;
                        c16Var.f396080h = calendar.get(5);
                        c16Var.f396081i = calendar.get(11);
                        c16Var.f396082m = calendar.get(12);
                        c16Var.f396083n = calendar.get(13);
                        c16Var.f396084o = uv6Var.f412015e;
                        kz6Var.f403627d.add(c16Var);
                        WearHardDeviceEvent wearHardDeviceEvent = new WearHardDeviceEvent();
                        j20 j20Var = wearHardDeviceEvent.f52324g;
                        try {
                            j20Var.f213231e = kz6Var.toByteArray();
                        } catch (IOException unused6) {
                        }
                        j20Var.f213227a = 4;
                        j20Var.f213229c = uv6Var.f412014d;
                        j20Var.f213230d = "gh_43f2581f6fd6";
                        wearHardDeviceEvent.e();
                        break;
                    } else {
                        m2.e("MicroMsg.Wear.WearBizLogic", "logicRequest is null", null);
                        break;
                    }
            }
        } else if (com.tencent.mm.plugin.wear.model.g.fa().d() && ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("WearLuckyBlock", 0) == 0) {
            try {
                jLongValue = Long.valueOf(new String(bArr)).longValue();
            } catch (Exception unused7) {
                jLongValue = 0;
            }
            WearActionEvent wearActionEvent = new WearActionEvent();
            g20 g20Var = wearActionEvent.f52321g;
            g20Var.f212897a = 1;
            g20Var.f212898b = jLongValue;
            wearActionEvent.b(Looper.getMainLooper());
            dh4.a.b(11, 0);
            dh4.a.a(11);
        }
        return null;
    }

    @Override // fh4.b
    public boolean c(int i16) {
        return i16 == 11023 || i16 == 11025;
    }
}
