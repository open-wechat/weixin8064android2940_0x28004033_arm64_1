package com.tencent.mm.plugin.exdevice.model;

import android.os.RemoteException;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.of;
import wq4.pf;
import wq4.tl3;

/* loaded from: classes10.dex */
public class w2 extends yv1.f0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: n, reason: collision with root package name */
    public static w2 f93543n;

    /* renamed from: d, reason: collision with root package name */
    public v2 f93547d;

    /* renamed from: e, reason: collision with root package name */
    public volatile String f93548e;

    /* renamed from: m, reason: collision with root package name */
    public static final byte[] f93542m = {-2, 1, 1};

    /* renamed from: o, reason: collision with root package name */
    public static final Object f93544o = new Object();

    /* renamed from: p, reason: collision with root package name */
    public static final LinkedList f93545p = new LinkedList();

    /* renamed from: q, reason: collision with root package name */
    public static final HashMap f93546q = new HashMap(32);

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f93550g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f93551h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final e4 f93552i = new e4(new u2(this), true);

    /* renamed from: f, reason: collision with root package name */
    public boolean f93549f = false;

    public static w2 e() {
        w2 w2Var = f93543n;
        if (w2Var != null) {
            return w2Var;
        }
        w2 w2Var2 = new w2();
        f93543n = w2Var2;
        return w2Var2;
    }

    public final void g(pf pfVar) {
        byte[] bArr = null;
        if (pfVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ScanDeviceLogic", "item null..", null);
            return;
        }
        if (x8.K0(pfVar.f407329g)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ScanDeviceLogic", "invalid mac(null or nil)", null);
            return;
        }
        if (pfVar.f407326d != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ScanDeviceLogic", "device(%s) is invalid", pfVar.f407329g);
            return;
        }
        tl3 tl3Var = pfVar.f407331i;
        if (tl3Var == null || x8.K0(tl3Var.f410857e)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ScanDeviceLogic", "invalid device id(mac=%s)", pfVar.f407329g);
            return;
        }
        if (x8.K0(pfVar.f407331i.f410856d) || !pfVar.f407331i.f410856d.equals(this.f93548e)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ScanDeviceLogic", "device type (%s) is not equal to brand name (%s)", pfVar.f407330h, this.f93548e);
            return;
        }
        byte[] bArr2 = (byte[]) this.f93550g.get(pfVar.f407329g);
        Object[] objArr = new Object[5];
        objArr[0] = pfVar.f407329g;
        tl3 tl3Var2 = pfVar.f407331i;
        objArr[1] = tl3Var2.f410856d;
        objArr[2] = tl3Var2.f410857e;
        objArr[3] = pfVar.f407330h;
        objArr[4] = Integer.valueOf(bArr2 == null ? 0 : bArr2.length);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ScanDeviceLogic", "hakon, BatchSearch find mac=%s, deviceType=%s, deviceId=%s, %s, %s", objArr);
        if (this.f93547d == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ScanDeviceLogic", "mCallback null", null);
            return;
        }
        if (bArr2 != null) {
            byte[] bArr3 = null;
            int i16 = 0;
            int i17 = 0;
            while (i16 < bArr2.length - 2) {
                try {
                    int i18 = i16 + 1;
                    int i19 = bArr2[i16];
                    if (i19 == 0) {
                        break;
                    }
                    int i26 = i18 + 1;
                    if (bArr2[i18] != -1) {
                        i16 = (i19 - 1) + i26;
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ScanDeviceLogic", "hakon, Manufacturer Specific Data size = %s", Integer.valueOf(i19));
                        int i27 = i19 - 1;
                        byte[] bArr4 = new byte[i27];
                        while (i19 > 1) {
                            if (i17 < 32 && i17 < i27) {
                                bArr4[i17] = bArr2[i26];
                                i17++;
                                i26++;
                            }
                            i19--;
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ScanDeviceLogic", "hakon, Manufacturer Specific Data %s" + ew1.i.a(bArr4), null);
                        bArr3 = bArr4;
                        i16 = i26;
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.exdevice.ScanDeviceLogic", e16, "", new Object[0]);
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ScanDeviceLogic", "EX in parseBroadcastPacket %s", e16.getMessage());
                }
            }
            bArr = bArr3;
        }
        ((f0) this.f93547d).a(pfVar.f407331i.f410857e, bArr, false);
    }

    public void h(int i16) {
        boolean zW2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ScanDeviceLogic", "stopScanDevice %s, stopTimer", Integer.valueOf(i16));
        this.f93552i.d();
        if (this.f93549f) {
            d0 d0VarFa = l3.fa();
            d0VarFa.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectManager", "stopScanLogic, bluetooth version = %d", Integer.valueOf(i16));
            if (d0VarFa.f93320a == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceConnectManager", "exdevice process is dead, just leave", null);
            } else if (yv1.h1.c().f93461a == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceConnectManager", "dispatcher is null.", null);
            } else {
                yv1.n0 n0Var = yv1.h1.c().f93461a;
                yv1.g0 g0Var = d0VarFa.f93325f;
                yv1.k1 k1Var = (yv1.k1) n0Var;
                k1Var.getClass();
                try {
                    zW2 = k1Var.f439925a.W2(i16, g0Var);
                } catch (RemoteException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.RDeviceTaskDispatcher", "stopScan failed!!! %s", e16.getMessage());
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.exdevice.RDeviceTaskDispatcher", e16, "", new Object[0]);
                    zW2 = false;
                }
                if (!zW2) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceConnectManager", "stopScan failed!!!", null);
                }
            }
            this.f93549f = false;
            this.f93548e = null;
            this.f93550g.clear();
            rg0.j1.n().f345592b.s(542, this);
            Iterator it = this.f93551h.iterator();
            while (it.hasNext()) {
                com.tencent.mm.modelbase.n1 n1Var = (com.tencent.mm.modelbase.n1) it.next();
                if (n1Var != null) {
                    rg0.j1.n().f345592b.d(n1Var);
                }
            }
            this.f93551h.clear();
            v2 v2Var = this.f93547d;
            if (v2Var != null) {
                ((f0) v2Var).a(null, null, true);
            }
            this.f93547d = null;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ScanDeviceLogic", "stopScanDevice has been stoped", null);
        }
        synchronized (f93544o) {
            f93545p.clear();
        }
    }

    @Override // yv1.g0
    public void i6(int i16, int i17, String str, String str2, String str3, int i18, byte[] bArr) {
        int i19;
        int i26;
        if (this.f93550g.containsKey(str2)) {
            return;
        }
        if (str2 == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.exdevice.ScanDeviceLogic", "deviceMac is null", null);
            return;
        }
        String strReplaceAll = str2.replaceAll(":", "");
        byte[] bArr2 = f93542m;
        if (x8.M0(bArr) || x8.M0(bArr2) || 3 > bArr.length) {
            i19 = -1;
        } else {
            i19 = 0;
            while (i19 < bArr.length) {
                if (ew1.i.c(bArr, i19, bArr2)) {
                    break;
                } else {
                    i19++;
                }
            }
            i19 = -1;
        }
        if (i19 == -1 || (i26 = i19 + 9) > bArr.length) {
            this.f93550g.put(strReplaceAll, null);
        } else {
            byte[] bArr3 = new byte[i26];
            System.arraycopy(bArr, 0, bArr3, 0, i26);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ScanDeviceLogic", "hakon, scanFound mac:%s, realAd:%s", strReplaceAll, ew1.i.a(bArr3));
            this.f93550g.put(strReplaceAll, bArr3);
        }
        String str4 = this.f93548e + "_" + str2;
        HashMap map = f93546q;
        if (map.containsKey(str4)) {
            g((pf) map.get(str4));
            return;
        }
        synchronized (f93544o) {
            LinkedList linkedList = f93545p;
            if (linkedList.contains(str4)) {
                return;
            }
            linkedList.add(str4);
            d2 d2Var = new d2(new String[]{str2}, this.f93548e, 3);
            if (rg0.j1.n().f345592b.h(d2Var, 0)) {
                this.f93551h.add(d2Var);
            } else {
                linkedList.remove(str4);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ScanDeviceLogic", "network().getNetSceneQueue().doScene failed!!!", null);
            }
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.protobuf.f fVar;
        Object[] objArr = new Object[4];
        objArr[0] = n1Var == null ? "" : Integer.valueOf(n1Var.getType());
        objArr[1] = Integer.valueOf(i16);
        objArr[2] = Integer.valueOf(i17);
        objArr[3] = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ScanDeviceLogic", "onSceneEnd, %s, errType=%d, errCode=%d, errMsg=%s", objArr);
        this.f93551h.remove(n1Var);
        if (i16 != 0 || i17 != 0 || n1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ScanDeviceLogic", "do scene failed!!!", null);
            return;
        }
        if (542 == n1Var.getType()) {
            com.tencent.mm.modelbase.o oVar = ((d2) n1Var).f93330d;
            Iterator it = ((oVar == null || (fVar = oVar.f66621b.f66604a) == null) ? null : (of) fVar).f406526d.iterator();
            while (it.hasNext()) {
                pf pfVar = (pf) it.next();
                if (x8.K0(pfVar.f407329g)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ScanDeviceLogic", "invalid mac(null or nil)", null);
                } else {
                    String str2 = this.f93548e + "_" + pfVar.f407329g;
                    synchronized (f93544o) {
                        LinkedList linkedList = f93545p;
                        if (linkedList.contains(str2)) {
                            linkedList.remove(str2);
                        }
                    }
                    HashMap map = f93546q;
                    if (!map.containsKey(str2)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ScanDeviceLogic", "hakon, put into cache, %s", str2);
                        map.put(str2, pfVar);
                    }
                    g(pfVar);
                }
            }
        }
    }
}
