package com.tencent.mm.plugin.exdevice.model;

import android.database.Cursor;
import com.tencent.mm.autogen.events.ExDeviceScanNetworkDeviceResultEvent;
import com.tencent.mm.autogen.events.GetSnsTimeLineObjectEvent;
import com.tencent.mm.plugin.exdevice.jni.Java2CExDevice;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import wq4.mb6;
import wq4.p44;
import wq4.q44;
import wq4.q84;
import wq4.s44;

/* loaded from: classes10.dex */
public class z0 implements com.tencent.mm.modelbase.u0 {
    public final HashMap A;
    public final HashMap B;
    public b2 C;
    public b2 D;
    public b2 E;
    public b2 F;
    public final k G;
    public final Runnable H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public s44 f93574J;
    public String K;
    public String L;
    public int M;
    public final dm.j N;
    public final HashMap P;

    /* renamed from: h, reason: collision with root package name */
    public long f93579h;

    /* renamed from: i, reason: collision with root package name */
    public String f93580i;

    /* renamed from: m, reason: collision with root package name */
    public String f93581m;

    /* renamed from: n, reason: collision with root package name */
    public String f93582n;

    /* renamed from: o, reason: collision with root package name */
    public String f93583o;

    /* renamed from: s, reason: collision with root package name */
    public s44 f93587s;

    /* renamed from: u, reason: collision with root package name */
    public long f93589u;

    /* renamed from: v, reason: collision with root package name */
    public long f93590v;

    /* renamed from: w, reason: collision with root package name */
    public final List f93591w;

    /* renamed from: x, reason: collision with root package name */
    public final List f93592x;

    /* renamed from: y, reason: collision with root package name */
    public final List f93593y;

    /* renamed from: z, reason: collision with root package name */
    public final HashMap f93594z;

    /* renamed from: d, reason: collision with root package name */
    public boolean f93575d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f93576e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f93577f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f93578g = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f93584p = false;

    /* renamed from: q, reason: collision with root package name */
    public boolean f93585q = false;

    /* renamed from: r, reason: collision with root package name */
    public final HashMap f93586r = new HashMap();

    /* renamed from: t, reason: collision with root package name */
    public String f93588t = "";

    public z0(long j16, String str) {
        ArrayList arrayList = new ArrayList();
        this.f93592x = arrayList;
        HashMap map = new HashMap();
        this.f93594z = map;
        this.A = new HashMap();
        HashMap map2 = new HashMap();
        this.B = map2;
        this.H = new r0(this);
        this.N = new s0(this);
        this.P = new HashMap();
        this.G = new k(j16, str);
        arrayList.clear();
        map.clear();
        map2.clear();
        this.f93591w = l3.ya().G0();
        zv1.g gVarFa = l3.Fa();
        gVarFa.getClass();
        ArrayList arrayList2 = new ArrayList();
        Cursor all = gVarFa.getAll();
        if (all != null && all.moveToFirst()) {
            do {
                zv1.f fVar = new zv1.f();
                fVar.convertFrom(all);
                q44 q44Var = new q44();
                q44Var.f407997d = fVar.field_deviceType;
                q44Var.f407998e = fVar.field_deviceId;
                q44Var.f408000g = fVar.field_iconUrl;
                q44Var.f407999f = fVar.field_nickName;
                q44Var.f408001h = ew1.i.i(fVar.field_supportMsgTypeList);
                p44 p44Var = q44Var.f408002i;
                if (p44Var == null) {
                    p44 p44Var2 = new p44();
                    p44Var2.f407069e = fVar.field_productType;
                    q44Var.f408002i = p44Var2;
                } else {
                    p44Var.f407069e = fVar.field_productType;
                }
                arrayList2.add(q44Var);
            } while (all.moveToNext());
        }
        if (all != null) {
            all.close();
        }
        this.f93593y = arrayList2;
        List list = this.f93591w;
        if ((list == null || list.size() <= 0) && arrayList2.size() <= 0) {
            return;
        }
        int size = this.f93591w.size();
        for (int i16 = 0; i16 < size; i16++) {
            if (((zv1.b) this.f93591w.get(i16)).H.contains("internet_to_device") && !((zv1.b) this.f93591w.get(i16)).H.contains("wechat_to_device")) {
                this.f93592x.add((zv1.b) this.f93591w.get(i16));
            }
        }
        this.F = new t0(this);
        this.C = new u0(this);
        this.D = new v0(this);
        this.E = new w0(this);
        rg0.j1.n().f345592b.a(1717, this);
        c2.a().c(14, this.C);
        c2.a().c(12, this.D);
        c2.a().c(13, this.E);
        c2.a().c(15, this.F);
        Java2CExDevice.initWCLanDeviceLibV2();
    }

    public static void a(z0 z0Var, List list) {
        z0Var.getClass();
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            HashMap map = new HashMap();
            map.put("deviceType", ((zv1.b) list.get(i16)).field_deviceType);
            map.put("deviceID", ((zv1.b) list.get(i16)).field_deviceID);
            map.put("displayName", p.c((zv1.b) list.get(i16)));
            map.put("iconUrl", ((zv1.b) list.get(i16)).f248199z);
            map.put("ability", ((zv1.b) list.get(i16)).H);
            map.put("abilityInf", ((zv1.b) list.get(i16)).I);
            arrayList.add(map);
        }
        ExDeviceScanNetworkDeviceResultEvent exDeviceScanNetworkDeviceResultEvent = new ExDeviceScanNetworkDeviceResultEvent();
        exDeviceScanNetworkDeviceResultEvent.f51506g.f214212a = arrayList;
        exDeviceScanNetworkDeviceResultEvent.e();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b(wq4.s44 r21, long r22, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 545
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.exdevice.model.z0.b(wq4.s44, long, java.lang.String):boolean");
    }

    public final q84 c(TimeLineObject timeLineObject, String str) {
        Iterator it = timeLineObject.ContentObj.f408750h.iterator();
        while (it.hasNext()) {
            q84 q84Var = (q84) it.next();
            if (q84Var.f408099d.equals(this.f93583o)) {
                return q84Var;
            }
        }
        return null;
    }

    public final String d(long j16, String str) {
        int i16;
        i8 i8VarCh = sn0.g0.ch(str, j16);
        if (i8VarCh == null || i8VarCh.getMsgId() == 0) {
            return "";
        }
        int type = i8VarCh.getType();
        String strJ = i8VarCh.j();
        if (i8VarCh.n2()) {
            rn0.q qVarU = rn0.q.u(strJ);
            if (qVarU != null && ((i16 = qVarU.f347435i) == 6 || i16 == 2)) {
                com.tencent.mm.pluginsdk.model.app.d dVarO0 = ((com.tencent.mm.pluginsdk.model.app.e) ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).aa()).O0(qVarU.f347459o);
                if (dVarO0 != null) {
                    return dVarO0.field_fileFullPath;
                }
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "getFilePath attInfo is null", null);
                return "";
            }
            if (qVarU == null) {
                return "";
            }
            int i17 = qVarU.f347435i;
            if (i17 != 3 && i17 != 5) {
                return "";
            }
            this.f93576e = true;
            return "";
        }
        if (type != 3) {
            if (type == 62) {
                return ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(i8VarCh, v55.w.f378991s, i8VarCh.I0(), false);
            }
            if (type != 48) {
                return "";
            }
            this.f93576e = true;
            return "";
        }
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        com.tencent.mm.modelimage.e0 e0VarV2 = com.tencent.mm.modelimage.c2.ya().v2(i8VarCh);
        if (e0VarV2 == null) {
            return "";
        }
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        String strK3 = com.tencent.mm.modelimage.c2.ya().k3(i8VarCh, v55.t.f378974a.d(e0VarV2.l()), e0VarV2.f66880e);
        if (!x8.K0(strK3)) {
            return strK3;
        }
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        return com.tencent.mm.modelimage.c2.ya().k3(i8VarCh, v55.w.f378984i, e0VarV2.f66882g);
    }

    public TimeLineObject e() {
        GetSnsTimeLineObjectEvent getSnsTimeLineObjectEvent = new GetSnsTimeLineObjectEvent();
        getSnsTimeLineObjectEvent.f51761g.f213915a = this.f93581m;
        getSnsTimeLineObjectEvent.e();
        return getSnsTimeLineObjectEvent.f51762h.f213993a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(android.graphics.Bitmap r7, java.lang.String r8) {
        /*
            r6 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = "MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice"
            r2 = 0
            r3 = 0
            java.io.OutputStream r8 = com.tencent.mm.vfs.w6.L(r8, r2)     // Catch: java.lang.Throwable -> L24 java.io.IOException -> L26
            android.graphics.Bitmap$CompressFormat r4 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L22
            r5 = 80
            r7.compress(r4, r5, r8)     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L22
            r8.flush()     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L22
            r8.close()     // Catch: java.io.IOException -> L18
            goto L46
        L18:
            r7 = move-exception
            java.lang.Object[] r8 = new java.lang.Object[r2]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r7, r0, r8)
            goto L46
        L1f:
            r7 = move-exception
            r3 = r8
            goto L47
        L22:
            r7 = move-exception
            goto L28
        L24:
            r7 = move-exception
            goto L47
        L26:
            r7 = move-exception
            r8 = r3
        L28:
            java.lang.String r4 = "Exception in saveImageToFile !"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r4, r3)     // Catch: java.lang.Throwable -> L1f
            java.lang.String r3 = r6.L     // Catch: java.lang.Throwable -> L1f
            java.lang.String r4 = "send_data_failed"
            com.tencent.mm.plugin.exdevice.model.p.l(r3, r4)     // Catch: java.lang.Throwable -> L1f
            java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L1f
            com.tencent.mm.sdk.platformtools.m2.n(r1, r7, r0, r3)     // Catch: java.lang.Throwable -> L1f
            if (r8 == 0) goto L46
            r8.close()     // Catch: java.io.IOException -> L40
            goto L46
        L40:
            r7 = move-exception
            java.lang.Object[] r8 = new java.lang.Object[r2]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r7, r0, r8)
        L46:
            return
        L47:
            if (r3 == 0) goto L53
            r3.close()     // Catch: java.io.IOException -> L4d
            goto L53
        L4d:
            r8 = move-exception
            java.lang.Object[] r2 = new java.lang.Object[r2]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r8, r0, r2)
        L53:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.exdevice.model.z0.f(android.graphics.Bitmap, java.lang.String):void");
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.protobuf.f fVar;
        if (n1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "scene is null.", null);
            return;
        }
        if (n1Var instanceof g2) {
            g2 g2Var = (g2) n1Var;
            if (i16 != 0 || i17 != 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "NetSceneGetAppMsgInfo onSceneEnd, errType(%d) errCode(%d) errMsg(%s).", Integer.valueOf(i16), Integer.valueOf(i17), str);
                p.l(g2Var.f93365f, "send_data_failed");
                return;
            }
            com.tencent.mm.modelbase.o oVar = g2Var.f93364e;
            String str2 = ((oVar == null || (fVar = oVar.f66621b.f66604a) == null) ? null : (mb6) fVar).f404828d;
            int i18 = g2Var.f93366g;
            String str3 = g2Var.f93365f;
            if (1 == i18) {
                p.l(str3, "send_data_sucess");
                return;
            }
            String str4 = (String) this.f93594z.get(str3);
            p.l(str3, "send_data_sending");
            String strD = (!this.f93577f || this.f93581m == null) ? d(this.f93579h, this.f93580i) : this.f93582n;
            if (str4 == null || str4.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "mDeviceInfo error", null);
                p.l(str3, "send_data_failed");
                return;
            }
            if (!this.f93575d) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "onItemClick stop scan...", null);
                Java2CExDevice.stopScanWCLanDeviceV2();
                this.f93575d = true;
            }
            HashMap map = this.B;
            if (!map.containsKey(str3) || !((Boolean) map.get(str3)).booleanValue()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "connectWCLanDevice mDeviceInfo: ".concat(str4), null);
                if (Java2CExDevice.connectWCLanDeviceV2(str4.getBytes(), true) != 0) {
                    p.l(str3, "send_data_failed");
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "connectWCLanDevice error!", null);
                }
            }
            boolean z16 = this.f93576e;
            HashMap map2 = this.A;
            HashMap map3 = this.P;
            if (z16) {
                int iUseWCLanDeviceServiceV2 = Java2CExDevice.useWCLanDeviceServiceV2(str4.getBytes(), str2.getBytes());
                if (iUseWCLanDeviceServiceV2 == 0) {
                    p.l(str3, "send_data_failed");
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "useWCLanDeviceService error!", null);
                    return;
                }
                map3.put(Integer.valueOf(iUseWCLanDeviceServiceV2), str3);
                map2.put(str3, Integer.valueOf(iUseWCLanDeviceServiceV2));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "get useWCLanDeviceService mCallBackCmdId: " + iUseWCLanDeviceServiceV2, null);
                return;
            }
            if (strD == null || strD.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "file path is error", null);
                p.l(str3, "send_data_failed");
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "sendDataToNearFieldDevice %s", strD);
            int iSendFileToWCLanDeviceV2 = Java2CExDevice.sendFileToWCLanDeviceV2(str4.getBytes(), str2.getBytes(), rj.w.a(strD, false).getBytes());
            if (iSendFileToWCLanDeviceV2 != 0) {
                map3.put(Integer.valueOf(iSendFileToWCLanDeviceV2), str3);
                map2.put(str3, Integer.valueOf(iSendFileToWCLanDeviceV2));
            } else {
                p.l(str3, "send_data_failed");
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "sendFileToWCLanDevice error!", null);
            }
        }
    }
}
