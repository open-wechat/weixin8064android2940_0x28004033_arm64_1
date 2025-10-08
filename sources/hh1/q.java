package hh1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.LinkedHashSet;
import java.util.UUID;
import nt0.kc;
import ph5.n0;
import vn.w0;

/* loaded from: classes7.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public static final q f261632a = new q();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f261633b = oh5.h.a(p.f261631d);

    /* renamed from: c, reason: collision with root package name */
    public static final oh5.g f261634c = oh5.h.a(o.f261630d);

    /* renamed from: d, reason: collision with root package name */
    public static final oh5.g f261635d = oh5.h.a(n.f261629d);

    /* renamed from: e, reason: collision with root package name */
    public static final oh5.g f261636e = oh5.h.a(m.f261628d);

    public final void a(String deviceId) {
        String strE0;
        kotlin.jvm.internal.o.g(deviceId, "deviceId");
        if (kotlin.jvm.internal.o.b(deviceId, "deviceId@raom-at")) {
            return;
        }
        m2.j("MicroMsg.RoamBackupMmkv", "add last active deviceId=".concat(deviceId), null);
        if (deviceId.length() == 0) {
            return;
        }
        oh5.g gVar = f261636e;
        synchronized (((LinkedHashSet) ((oh5.n) gVar).getValue())) {
            ((LinkedHashSet) ((oh5.n) gVar).getValue()).remove(deviceId);
            ((LinkedHashSet) ((oh5.n) gVar).getValue()).add(deviceId);
            strE0 = n0.e0((LinkedHashSet) ((oh5.n) gVar).getValue(), ",", null, null, 0, null, null, 62, null);
        }
        ((r4) ((oh5.n) f261635d).getValue()).A("lastActiveDevice", strE0);
    }

    public final String b() {
        oh5.g gVar = f261635d;
        String strS = ((r4) ((oh5.n) gVar).getValue()).s("phone_id");
        if (strS == null || strS.length() == 0) {
            strS = w0.k();
            if (strS.length() == 0) {
                strS = UUID.randomUUID().toString();
            }
            m2.j("MicroMsg.RoamBackupMmkv", "Create new phoneId=" + strS + " for uin=" + c(), null);
            ((r4) ((oh5.n) gVar).getValue()).A("phone_id", strS);
        }
        kotlin.jvm.internal.o.d(strS);
        return strS;
    }

    public final int c() {
        return ((Number) ((oh5.n) f261633b).getValue()).intValue();
    }

    public final void d(String talker) {
        kotlin.jvm.internal.o.g(talker, "talker");
        ((r4) ((oh5.n) f261634c).getValue()).y(talker, kc.c());
    }
}
