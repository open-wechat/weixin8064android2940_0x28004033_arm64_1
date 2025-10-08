package com.tencent.mm.plugin.backup.roambackup;

import com.tencent.mars.Mars;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class u {

    /* renamed from: b */
    public static volatile boolean f87311b;

    /* renamed from: a */
    public static final u f87310a = new u();

    /* renamed from: c */
    public static final HashMap f87312c = new HashMap();

    /* renamed from: d */
    public static final HashMap f87313d = new HashMap();

    /* renamed from: e */
    public static final oh5.g f87314e = oh5.h.a(s.f87295d);

    /* renamed from: f */
    public static final oh5.g f87315f = oh5.h.a(t.f87308d);

    public final synchronized void a() {
        if (f87311b) {
            return;
        }
        Mars.loadDependentLibrariesAll();
        eo.d0.n("aff_biz");
        eo.d0.n("zidl2");
        eo.d0.n("ilink_network");
        eo.d0.n("ilink2");
        f87311b = true;
        yg1.n.f436613a.f("Backup", "Init RoamBackup.", new Object[0]);
    }

    public final com.tencent.wechat.aff.affroam.l1 b(long j16) {
        d();
        HashMap map = f87312c;
        synchronized (map) {
            com.tencent.wechat.aff.affroam.l1 l1Var = (com.tencent.wechat.aff.affroam.l1) map.get(Long.valueOf(j16));
            if (l1Var != null) {
                return l1Var;
            }
            com.tencent.wechat.aff.affroam.l1 l1Var2 = new com.tencent.wechat.aff.affroam.l1();
            m2.j("MicroMsg.RoamBackup.NewRoamFetcher", "[+] Roam backup init, packageId = %s", Long.valueOf(j16));
            if (l1Var2.d(j16) != 0) {
                l1Var2 = null;
            } else {
                map.put(Long.valueOf(j16), l1Var2);
            }
            return l1Var2;
        }
    }

    public final com.tencent.wechat.aff.affroam.s1 c(String deviceId) {
        kotlin.jvm.internal.o.g(deviceId, "deviceId");
        d();
        com.tencent.wechat.aff.affroam.s1 s1Var = null;
        m2.j("MicroMsg.RoamBackup.NewRoamFetcher", "[+] Roam roamDeviceManager init, deviceId=".concat(deviceId), null);
        if (deviceId.length() == 0) {
            return null;
        }
        HashMap map = f87313d;
        synchronized (map) {
            com.tencent.wechat.aff.affroam.s1 s1Var2 = (com.tencent.wechat.aff.affroam.s1) map.get(deviceId);
            if (s1Var2 != null) {
                return s1Var2;
            }
            com.tencent.wechat.aff.affroam.s1 s1Var3 = new com.tencent.wechat.aff.affroam.s1();
            int iD = s1Var3.d(deviceId);
            m2.j("MicroMsg.RoamBackup.NewRoamFetcher", "[+] Roam device manager init, deviceId=" + deviceId + ", ret=" + iD, null);
            if (iD == 0) {
                map.put(deviceId, s1Var3);
                s1Var3.e("ConnectivityChanged", new o(deviceId));
                s1Var = s1Var3;
            }
            return s1Var;
        }
    }

    public final com.tencent.wechat.aff.affroam.t1 d() {
        Object value = ((oh5.n) f87314e).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (com.tencent.wechat.aff.affroam.t1) value;
    }

    public final com.tencent.wechat.aff.affroam.g1 e() {
        return (com.tencent.wechat.aff.affroam.g1) ((oh5.n) f87315f).getValue();
    }
}
