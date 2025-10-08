package com.tencent.wechat.aff.affroam;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;
import yr.b4;

/* loaded from: classes7.dex */
class ZIDL_esFfH6f8K {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f202343a = new ConcurrentHashMap();

    static {
        new AtomicLong(0L);
    }

    private void ZIDL_DX(Object obj, int i16) {
        ((n1) obj).complete(i16);
    }

    private void ZIDL_EX(Object obj, int i16) {
        ((q1) obj).complete(i16);
    }

    private void ZIDL_FI(boolean z16) throws JSONException {
        ConcurrentHashMap concurrentHashMap = this.f202343a;
        concurrentHashMap.size();
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            com.tencent.mm.plugin.backup.roambackup.o oVar = (com.tencent.mm.plugin.backup.roambackup.o) ((o1) entry.getValue());
            oVar.getClass();
            com.tencent.mm.plugin.backup.roambackup.q0 q0Var = com.tencent.mm.plugin.backup.roambackup.q0.f87256a;
            boolean zYa = ((com.tencent.mm.plugin.backup.roambackup.o1) ((tt.x) bv4.n0.c(tt.x.class))).ya();
            StringBuilder sb6 = new StringBuilder("[onConnectivityChanged] deviceId=");
            String str = oVar.f87243a;
            sb6.append(str);
            sb6.append(", isConnect=");
            sb6.append(z16);
            sb6.append(", isRoamEnable=");
            sb6.append(zYa);
            m2.j("MicroMsg.NewRoamBackupManager", sb6.toString(), null);
            eh1.i.f221325a.b(str, z16);
        }
    }

    private void ZIDL_GX(Object obj, int i16, int i17, String str, String str2) {
        s.e.a(obj);
        if (i17 != 0) {
        }
        throw null;
    }

    private void ZIDL_HX(Object obj, int i16, byte[] bArr) throws JSONException {
        v vVar = (v) ZidlUtil.mmpbUnSerialize(v.f202610i, bArr);
        eh1.d dVar = (eh1.d) ((r1) obj);
        dVar.getClass();
        StringBuilder sb6 = new StringBuilder("on deviceInfo gotten, errorCode=");
        sb6.append(i16);
        sb6.append(", deviceId=");
        String str = dVar.f221319a;
        sb6.append(str);
        sb6.append(", info=");
        sb6.append(vVar);
        m2.j("MicroMsg.RoamBackup.AppBrandJsApiRoamApiHandler", sb6.toString(), null);
        if (i16 != 0) {
            dVar.f221320b.invoke();
            return;
        }
        JSONObject jSONObjectPut = new JSONObject().put("deviceId", str).put("totalSize", vVar.f202611d).put("usedSize", vVar.f202612e).put("backupUsedSize", vVar.f202613f).put("lastBackupTime", vVar.f202614g).put("cached", vVar.f202615h);
        kotlin.jvm.internal.o.d(jSONObjectPut);
        m2.j("MicroMsg.RoamBackup.RoamJsApiEvent", "post event:deviceInfo, data:" + jSONObjectPut, null);
        jSONObjectPut.put("notify_type", "deviceInfo");
        ((t51.s) ((b4) bv4.n0.c(b4.class))).da("wxd930c3b7cf7c92e6", jSONObjectPut.toString());
    }

    public static native void ZIDL_esFfH6f8D(long j16, String str, String str2);

    public native int ZIDL_B(long j16, String str);

    public native int ZIDL_C(long j16, String str);

    public native void ZIDL_DV(long j16, Object obj);

    public native void ZIDL_EV(long j16, Object obj);

    public native void ZIDL_GV(long j16, Object obj);

    public native void ZIDL_HV(long j16, Object obj);

    public native void ZIDL_esFfH6f8C(Object obj, String str, String str2, Object obj2);
}
