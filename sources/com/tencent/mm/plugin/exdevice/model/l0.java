package com.tencent.mm.plugin.exdevice.model;

/* loaded from: classes10.dex */
public class l0 implements m0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f93420d;

    /* renamed from: e, reason: collision with root package name */
    public final String f93421e;

    /* renamed from: f, reason: collision with root package name */
    public final String f93422f;

    /* renamed from: g, reason: collision with root package name */
    public final String f93423g;

    public l0(o0 o0Var, String str, String str2, String str3, String str4) {
        this.f93420d = str;
        this.f93421e = str2;
        this.f93422f = str3;
        this.f93423g = str4;
    }

    @Override // com.tencent.mm.plugin.exdevice.model.m0
    public void W0(String str, int i16, long j16) {
        String str2 = this.f93421e;
        if (str2 == null || !str2.equals(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "onConnectStateChanged, mac(%s) is null or not correct.(mac : %s, state : %s, type : %s)", str2, str, Integer.valueOf(i16), Long.valueOf(j16));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "mac(%s), connectState(%s), profileType(%s)", str, Integer.valueOf(i16), Long.valueOf(j16));
        String str3 = this.f93423g;
        String str4 = this.f93422f;
        String str5 = this.f93420d;
        if (i16 == 0) {
            o0.n(str5, str4, 0, str3);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "onConnectStateChanged, device state none.(mac : %s)", str);
            return;
        }
        if (i16 == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "onConnectStateChanged, device is connectiong.(mac: %s)", str);
            o0.n(str5, str4, 1, str3);
            return;
        }
        if (i16 != 2) {
            if (i16 != 4) {
                o0.n(str5, str4, -1, str3);
                return;
            } else {
                o0.n(str5, str4, 4, str3);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "onConnectStateChanged, device disconnected.(mac : %s)", str);
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "onConnectStateChanged, device connected now start send data to it.(mac : %s)", str);
        o0.n(str5, str4, 2, str3);
        bj1.i iVar = new bj1.i();
        iVar.f16426e = bj1.i.f16454m;
        iVar.f16427f = 2;
        l3.ga().g(str2, iVar.c());
    }

    @Override // com.tencent.mm.plugin.exdevice.model.m0
    public void s1(String str, byte[] bArr, boolean z16) {
        String str2 = this.f93421e;
        if (str2 == null || !str2.equals(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "onRecvFromDevice, mac(%s) is null or not correct.(mac : %s, succ : %s)", str2, str, Boolean.valueOf(z16));
            return;
        }
        if (!z16 || bArr == null) {
            return;
        }
        try {
            if (l3.ga().h(str2, this.f93420d, bArr)) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.exdevice.ExdeviceEventManager", "The parser isn't a correct type.", null);
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceEventManager", "Read data from bytes failed.", null);
        }
    }

    @Override // com.tencent.mm.plugin.exdevice.model.m0
    public void y3(String str, String str2, boolean z16) {
        String str3 = this.f93421e;
        if (str3 != null) {
            str3.equals(str2);
        }
    }
}
