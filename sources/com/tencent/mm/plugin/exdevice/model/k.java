package com.tencent.mm.plugin.exdevice.model;

import com.tencent.mm.feature.exdevice.NetworkDeviceInfo;
import java.util.concurrent.ConcurrentHashMap;
import wq4.s44;

/* loaded from: classes8.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final long f93399a;

    /* renamed from: b, reason: collision with root package name */
    public final String f93400b;

    /* renamed from: c, reason: collision with root package name */
    public final int f93401c;

    /* renamed from: d, reason: collision with root package name */
    public String f93402d;

    /* renamed from: e, reason: collision with root package name */
    public Integer f93403e;

    /* renamed from: f, reason: collision with root package name */
    public int f93404f;

    /* renamed from: g, reason: collision with root package name */
    public final ConcurrentHashMap f93405g;

    /* renamed from: h, reason: collision with root package name */
    public s44 f93406h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f93407i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f93408j;

    /* renamed from: k, reason: collision with root package name */
    public final ConcurrentHashMap f93409k;

    /* renamed from: l, reason: collision with root package name */
    public final com.tencent.mm.modelbase.u0 f93410l;

    /* renamed from: m, reason: collision with root package name */
    public final com.tencent.mm.modelbase.u0 f93411m;

    /* renamed from: n, reason: collision with root package name */
    public final dm.j f93412n;

    public k(long j16, String str) {
        this.f93399a = j16;
        this.f93400b = str;
        this.f93401c = 100;
        com.tencent.mm.sdk.platformtools.m2.j("ExDeviceSendIotLogic", "create", null);
        int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("MMIotSendMsgFileSizeLimit", 100) * 1024 * 1024;
        this.f93401c = iB;
        com.tencent.mm.sdk.platformtools.m2.j("ExDeviceSendIotLogic", "EX_DEVICE_MAX_SUPPORT_FILE_SIZE " + iB, null);
        this.f93405g = new ConcurrentHashMap();
        this.f93409k = new ConcurrentHashMap();
        this.f93410l = new i(this);
        this.f93411m = new g(this);
        this.f93412n = new f(this);
    }

    public final boolean a(s44 deviceMsg, NetworkDeviceInfo deviceInfo) {
        kotlin.jvm.internal.o.g(deviceMsg, "deviceMsg");
        kotlin.jvm.internal.o.g(deviceInfo, "deviceInfo");
        StringBuilder sb6 = new StringBuilder("type: ");
        sb6.append(deviceMsg.f409588d);
        sb6.append(' ');
        sb6.append(deviceMsg.f409594m != null);
        com.tencent.mm.sdk.platformtools.m2.j("ExDeviceSendIotLogic", sb6.toString(), null);
        int i16 = deviceMsg.f409588d;
        if ((i16 != 3 || deviceMsg.f409591g == null) && ((i16 != 4 || deviceMsg.f409592h == null) && (i16 != 6 || deviceMsg.f409594m == null))) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("ExDeviceSendIotLogic", "directUpload type: " + deviceMsg.f409588d, null);
        ((rd5.t0) rd5.t0.f344539d).h(new h(this, deviceInfo), "ExDeviceSendIotLogic");
        return true;
    }

    public final void b(s44 s44Var, NetworkDeviceInfo deviceInfo, com.tencent.mm.modelbase.u0 callback) {
        kotlin.jvm.internal.o.g(deviceInfo, "deviceInfo");
        kotlin.jvm.internal.o.g(callback, "callback");
        if (s44Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("ExDeviceSendIotLogic", "deviceMsg null", null);
            return;
        }
        com.tencent.mm.network.s sVar = rg0.j1.d().f66669d;
        if (sVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("ExDeviceSendIotLogic", "dispatcher null", null);
        } else {
            new q2(s44Var, deviceInfo).doScene(sVar, callback);
        }
    }
}
