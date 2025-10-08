package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.jsapi.auth.entity.MMUserAvatarInfo;
import com.tencent.mm.plugin.appbrand.jsapi.auth.entity.MMUserPrivacyProtectInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import wq4.hu;
import wq4.is3;
import wq4.j17;
import wq4.vi5;

/* loaded from: classes8.dex */
class JsApiOperateWXData$OperateWXDataTask extends MainProcessTask implements c65.a {
    public int A;
    public String B;
    public String C;
    public String D;
    public int E;
    public Map F;
    public String G;
    public String H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f74912J;
    public String K;
    public MMUserAvatarInfo L;
    public String N;
    public int P;
    public boolean Q;
    public int R;
    public int S;
    public ha1.c T;
    public boolean U;
    public transient int W;
    public transient long X;
    public transient long Y;
    public long Z;

    /* renamed from: f, reason: collision with root package name */
    public transient n0 f74913f;

    /* renamed from: g, reason: collision with root package name */
    public transient com.tencent.mm.plugin.appbrand.y f74914g;

    /* renamed from: h, reason: collision with root package name */
    public transient o f74915h;

    /* renamed from: i, reason: collision with root package name */
    public int f74916i;

    /* renamed from: l1, reason: collision with root package name */
    public hu f74917l1;

    /* renamed from: m, reason: collision with root package name */
    public String f74918m;

    /* renamed from: n, reason: collision with root package name */
    public String f74919n;

    /* renamed from: o, reason: collision with root package name */
    public String f74920o;

    /* renamed from: p, reason: collision with root package name */
    public String f74921p;

    /* renamed from: p0, reason: collision with root package name */
    public long f74922p0;

    /* renamed from: p1, reason: collision with root package name */
    public Map f74923p1;

    /* renamed from: q, reason: collision with root package name */
    public int f74924q;

    /* renamed from: r, reason: collision with root package name */
    public int f74925r;

    /* renamed from: s, reason: collision with root package name */
    public int f74926s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f74927t;

    /* renamed from: y, reason: collision with root package name */
    public String f74933y;

    /* renamed from: z, reason: collision with root package name */
    public String f74935z;

    /* renamed from: q1, reason: collision with root package name */
    public static final com.tencent.mm.sdk.platformtools.r4 f74911q1 = com.tencent.mm.sdk.platformtools.r4.H("MicroMsg.AppBrand.JsApiOperateWXData");
    public static final Parcelable.Creator<JsApiOperateWXData$OperateWXDataTask> CREATOR = new h3();

    /* renamed from: u, reason: collision with root package name */
    public int f74928u = 0;

    /* renamed from: v, reason: collision with root package name */
    public String f74929v = "";

    /* renamed from: w, reason: collision with root package name */
    public String f74930w = "";

    /* renamed from: x, reason: collision with root package name */
    public String f74931x = "";
    public MMUserPrivacyProtectInfo M = MMUserPrivacyProtectInfo.f75014f;
    public boolean V = false;

    /* renamed from: x0, reason: collision with root package name */
    public long f74932x0 = -1;

    /* renamed from: y0, reason: collision with root package name */
    public long f74934y0 = -1;

    public JsApiOperateWXData$OperateWXDataTask() {
    }

    @Override // c65.a
    public void dead() {
        r();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        ha1.c cVar;
        hu huVar;
        this.f74933y = parcel.readString();
        this.f74935z = parcel.readString();
        this.B = parcel.readString();
        this.C = parcel.readString();
        this.f74919n = parcel.readString();
        this.f74920o = parcel.readString();
        this.f74921p = parcel.readString();
        this.f74916i = parcel.readInt();
        this.f74918m = parcel.readString();
        this.D = parcel.readString();
        this.E = parcel.readInt();
        this.F = parcel.readHashMap(HashMap.class.getClassLoader());
        this.f74924q = parcel.readInt();
        this.f74925r = parcel.readInt();
        this.R = parcel.readInt();
        this.S = parcel.readInt();
        this.f74930w = parcel.readString();
        this.f74931x = parcel.readString();
        this.I = parcel.readString();
        this.H = parcel.readString();
        this.G = parcel.readString();
        this.L = (MMUserAvatarInfo) parcel.readParcelable(MMUserAvatarInfo.class.getClassLoader());
        this.P = parcel.readInt();
        this.Q = parcel.readInt() == 1;
        this.f74926s = parcel.readInt();
        this.f74928u = parcel.readInt();
        this.f74929v = parcel.readString();
        this.f74912J = parcel.readInt() == 1;
        this.K = parcel.readString();
        this.N = parcel.readString();
        this.A = parcel.readInt();
        this.Z = parcel.readLong();
        this.f74922p0 = parcel.readLong();
        this.f74932x0 = parcel.readLong();
        this.f74934y0 = parcel.readLong();
        this.V = parcel.readInt() == 1;
        this.M = (MMUserPrivacyProtectInfo) parcel.readParcelable(MMUserPrivacyProtectInfo.class.getClassLoader());
        this.f74927t = parcel.readInt() == 1;
        this.U = parcel.readInt() == 1;
        ha1.c.f260219g.getClass();
        if (parcel.dataAvail() > 0) {
            int i16 = parcel.readInt();
            Iterator it = ((ph5.h) ha1.c.f260223n).iterator();
            while (it.hasNext()) {
                cVar = (ha1.c) it.next();
                if (cVar.ordinal() == i16) {
                    break;
                }
            }
            cVar = ha1.c.f260220h;
        } else {
            cVar = ha1.c.f260220h;
        }
        this.T = cVar;
        byte[] bArrCreateByteArray = parcel.createByteArray();
        if (bArrCreateByteArray == null) {
            huVar = null;
        } else {
            try {
                huVar = (hu) new hu().parseFrom(bArrCreateByteArray);
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.JsApiOperateWXData", "parse cgiProfile IOException %s", e16.getMessage());
                huVar = new hu();
            }
        }
        this.f74917l1 = huVar;
        this.f74923p1 = parcel.readHashMap(HashMap.class.getClassLoader());
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        if (!this.f74914g.isRunning()) {
            ((x2) this.f74915h).a();
            return;
        }
        if (!this.f74935z.equals("ok")) {
            if (this.f74935z.contains("fail")) {
                HashMap map = new HashMap();
                map.put("err_code", String.valueOf(this.A));
                this.f74914g.a(this.f74916i, this.f74913f.r(this.f74935z, map));
                ((x2) this.f74915h).a();
                return;
            }
            if (this.f74935z.equals("needConfirm")) {
                LinkedList linkedList = new LinkedList();
                for (int i16 = 0; i16 < this.E; i16++) {
                    byte[] bArr = (byte[]) this.F.get(i16 + "");
                    vi5 vi5Var = new vi5();
                    try {
                        vi5Var.parseFrom(bArr);
                        linkedList.add(vi5Var);
                    } catch (IOException e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.JsApiOperateWXData", "IOException %s", e16.getMessage());
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.JsApiOperateWXData", e16, "", new Object[0]);
                        this.f74914g.a(this.f74916i, this.f74913f.o("fail"));
                        ((x2) this.f74915h).a();
                        return;
                    }
                }
                if (linkedList.size() > 0) {
                    this.f74914g.p(new f3(this, linkedList));
                    return;
                }
                this.f74914g.a(this.f74916i, this.f74913f.o("fail"));
                ((x2) this.f74915h).a();
                return;
            }
            return;
        }
        HashMap map2 = new HashMap();
        String string = this.f74920o;
        if (!TextUtils.isEmpty(this.f74921p)) {
            try {
                com.tencent.mm.sdk.platformtools.r4 r4Var = f74911q1;
                string = r4Var.getString(this.f74921p, "");
                r4Var.remove(this.f74921p);
                ql3.f.INSTANCE.idkeyStat(1063L, 2L, 1L, false);
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.JsApiOperateWXData", "runInClientProcess loginResult ok, get data from XProcessStore failed, appId[%s], callbackId[%d], e=%s", this.f74933y, Integer.valueOf(this.f74916i), th6);
                ql3.f.INSTANCE.idkeyStat(1063L, 3L, 1L, false);
            }
        }
        map2.put("data", string);
        HashMap map3 = new HashMap();
        map3.put("isConfirm", Boolean.valueOf(this.V));
        map3.put("queueLength", Integer.valueOf(this.W));
        map3.put("wxdataQueueTimestamp", Long.valueOf(this.X));
        map3.put("wxdataDequeueTimestamp", Long.valueOf(this.Y));
        map3.put("beginCGITimestamp", Long.valueOf(this.Z));
        map3.put("CGICallbackTimestamp", Long.valueOf(this.f74922p0));
        map3.put("beginCGITimestampAfterConfirm", Long.valueOf(this.f74932x0));
        map3.put("CGICallbackTimestampAfterConfirm", Long.valueOf(this.f74934y0));
        boolean z16 = x8.f182599a;
        map3.put("wxlibCallbackTimestamp", Long.valueOf(System.currentTimeMillis()));
        hu huVar = this.f74917l1;
        if (huVar != null) {
            map3.put("taskStartTime", Long.valueOf(huVar.f401048q));
            map3.put("startConnectTime", Long.valueOf(this.f74917l1.f401038d));
            map3.put("connectSuccessfulTime", Long.valueOf(this.f74917l1.f401039e));
            map3.put("startHandshakeTime", Long.valueOf(this.f74917l1.f401040f));
            map3.put("handshakeSuccessfulTime", Long.valueOf(this.f74917l1.f401041g));
            map3.put("startSendPacketTime", Long.valueOf(this.f74917l1.f401042h));
            map3.put("startReadPacketTime", Long.valueOf(this.f74917l1.f401044m));
            map3.put("readPacketFinishedTime", Long.valueOf(this.f74917l1.f401045n));
            map3.put("rtt", Long.valueOf(this.f74917l1.f401049r));
            map3.put("channelType", Long.valueOf(this.f74917l1.f401050s));
            map3.put("protocolType", Long.valueOf(this.f74917l1.f401051t));
            map3.put(DownloadInfo.NETTYPE, this.f74917l1.f401052u);
        }
        Map map4 = this.f74923p1;
        if (map4 != null) {
            map3.put("MMNetStartTaskBegin", Long.valueOf(x8.E1((String) map4.get("startTaskBegin"))));
            map3.put("MMNetMarsStartTaskBegin", Long.valueOf(x8.E1((String) this.f74923p1.get("marsStartTaskBegin"))));
            map3.put("MMNetStartTaskEnd", Long.valueOf(x8.E1((String) this.f74923p1.get("startTaskEnd"))));
            map3.put("MMNetReq2BufBegin", Long.valueOf(x8.E1((String) this.f74923p1.get("req2BufBegin"))));
            map3.put("MMNetReq2BufEnd", Long.valueOf(x8.E1((String) this.f74923p1.get("req2BufEnd"))));
            map3.put("MMNetBuf2RespBegin", Long.valueOf(x8.E1((String) this.f74923p1.get("buf2RespBegin"))));
            map3.put("MMNetBuf2RespEnd", Long.valueOf(x8.E1((String) this.f74923p1.get("buf2RespEnd"))));
            map3.put("MMNetOnTaskEndBegin", Long.valueOf(x8.E1((String) this.f74923p1.get("onTaskEndBegin"))));
            map3.put("MMNetOnTaskEndEnd", Long.valueOf(x8.E1((String) this.f74923p1.get("onTaskEndEnd"))));
        }
        map2.put("clientInfo", map3);
        this.f74914g.a(this.f74916i, this.f74913f.r("ok", map2));
        ((x2) this.f74915h).a();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        if (this.V) {
            this.f74932x0 = System.currentTimeMillis();
        } else {
            this.Z = System.currentTimeMillis();
        }
        z2 z2Var = new z2(this);
        if (this.f74918m.equals("operateWXData")) {
            x(this.f74933y, this.f74919n, "", this.f74924q, this.f74925r, 0, z2Var, this.T, this.f74927t, this.U);
        } else if (this.f74918m.equals("operateWXDataConfirm")) {
            x(this.f74933y, this.f74919n, this.D, this.f74924q, this.f74925r, this.f74926s, z2Var, this.T, this.f74927t, this.U);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f74933y);
        parcel.writeString(this.f74935z);
        parcel.writeString(this.B);
        parcel.writeString(this.C);
        parcel.writeString(this.f74919n);
        parcel.writeString(this.f74920o);
        parcel.writeString(this.f74921p);
        parcel.writeInt(this.f74916i);
        parcel.writeString(this.f74918m);
        parcel.writeString(this.D);
        parcel.writeInt(this.E);
        parcel.writeMap(this.F);
        parcel.writeInt(this.f74924q);
        parcel.writeInt(this.f74925r);
        parcel.writeInt(this.R);
        parcel.writeInt(this.S);
        parcel.writeString(this.f74930w);
        parcel.writeString(this.f74931x);
        parcel.writeString(this.I);
        parcel.writeString(this.H);
        parcel.writeString(this.G);
        parcel.writeParcelable(this.L, i16);
        parcel.writeInt(this.P);
        parcel.writeInt(this.Q ? 1 : 0);
        parcel.writeInt(this.f74926s);
        parcel.writeInt(this.f74928u);
        parcel.writeString(this.f74929v);
        parcel.writeInt(this.f74912J ? 1 : 0);
        parcel.writeString(this.K);
        parcel.writeString(this.N);
        parcel.writeInt(this.A);
        parcel.writeLong(this.Z);
        parcel.writeLong(this.f74922p0);
        parcel.writeLong(this.f74932x0);
        parcel.writeLong(this.f74934y0);
        parcel.writeInt(this.V ? 1 : 0);
        parcel.writeParcelable(this.M, i16);
        parcel.writeInt(this.f74927t ? 1 : 0);
        parcel.writeInt(this.U ? 1 : 0);
        ha1.c cVar = this.T;
        ha1.c.f260219g.getClass();
        kotlin.jvm.internal.o.g(cVar, "<this>");
        parcel.writeInt(cVar.ordinal());
        hu huVar = this.f74917l1;
        if (huVar == null) {
            parcel.writeByteArray(null);
        } else {
            try {
                parcel.writeByteArray(huVar.toByteArray());
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.JsApiOperateWXData", "write cgiProfile IOException %s", e16.getMessage());
            }
        }
        parcel.writeMap(this.f74923p1);
    }

    public void x(String str, String str2, String str3, int i16, int i17, int i18, j3 j3Var, ha1.c cVar, boolean z16, boolean z17) {
        ha1.g gVar = new ha1.g(str, str2, str3, i16, i18, i17, this.R, cVar, this.f74929v, this.f74928u, z16, z17, new i3(this, str2, j3Var));
        int i19 = this.S;
        is3 is3Var = (is3) gVar.f260230d.f66620a.f66594a;
        if (is3Var.f401848i == null) {
            is3Var.f401848i = new j17();
        }
        is3Var.f401848i.f402037f = i19;
        rg0.j1.d().g(gVar);
    }

    public JsApiOperateWXData$OperateWXDataTask(Parcel parcel) {
        q(parcel);
    }
}
