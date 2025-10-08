package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.jsapi.errno.AppBrandErrorInfoParcelable;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import wq4.es3;
import wq4.gs3;
import wq4.j17;
import wq4.vi5;

/* loaded from: classes8.dex */
class JsApiLogin$LoginTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiLogin$LoginTask> CREATOR = new k2();
    public int A;
    public int B;
    public int C;
    public String D;
    public AppBrandErrorInfoParcelable E;

    /* renamed from: f, reason: collision with root package name */
    public n0 f74893f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.plugin.appbrand.jsapi.l f74894g;

    /* renamed from: h, reason: collision with root package name */
    public o f74895h;

    /* renamed from: i, reason: collision with root package name */
    public int f74896i;

    /* renamed from: m, reason: collision with root package name */
    public String f74897m;

    /* renamed from: n, reason: collision with root package name */
    public ArrayList f74898n;

    /* renamed from: o, reason: collision with root package name */
    public String f74899o;

    /* renamed from: p, reason: collision with root package name */
    public String f74900p;

    /* renamed from: q, reason: collision with root package name */
    public String f74901q;

    /* renamed from: r, reason: collision with root package name */
    public String f74902r;

    /* renamed from: s, reason: collision with root package name */
    public int f74903s;

    /* renamed from: t, reason: collision with root package name */
    public int f74904t;

    /* renamed from: u, reason: collision with root package name */
    public int f74905u;

    /* renamed from: v, reason: collision with root package name */
    public String f74906v;

    /* renamed from: w, reason: collision with root package name */
    public String f74907w;

    /* renamed from: x, reason: collision with root package name */
    public String f74908x;

    /* renamed from: y, reason: collision with root package name */
    public int f74909y;

    /* renamed from: z, reason: collision with root package name */
    public Bundle f74910z;

    public JsApiLogin$LoginTask() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f74897m = parcel.readString();
        this.f74896i = parcel.readInt();
        this.f74899o = parcel.readString();
        this.f74900p = parcel.readString();
        this.f74901q = parcel.readString();
        this.f74902r = parcel.readString();
        this.f74906v = parcel.readString();
        this.f74903s = parcel.readInt();
        this.f74907w = parcel.readString();
        this.f74908x = parcel.readString();
        this.f74909y = parcel.readInt();
        this.f74910z = parcel.readBundle(o2.class.getClassLoader());
        this.f74898n = parcel.createStringArrayList();
        this.f74904t = parcel.readInt();
        this.f74905u = parcel.readInt();
        this.A = parcel.readInt();
        this.B = parcel.readInt();
        this.C = parcel.readInt();
        this.D = parcel.readString();
        this.E = (AppBrandErrorInfoParcelable) parcel.readParcelable(o2.class.getClassLoader());
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        if (!this.f74894g.isRunning()) {
            ((g2) this.f74895h).a();
            return;
        }
        if (this.f74902r.equals("ok")) {
            HashMap map = new HashMap();
            map.put("code", this.f74901q);
            n0 n0Var = this.f74893f;
            n0Var.getClass();
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            map.put("errno", 0);
            this.f74894g.a(this.f74896i, n0Var.t("ok", map));
            ((g2) this.f74895h).a();
            return;
        }
        if (this.f74902r.equals("fail")) {
            String str2 = x8.K0(this.D) ? String.format("fail:login error %s", Integer.valueOf(this.C)) : !this.D.startsWith("fail:") ? String.format("fail:%s", this.D) : this.D;
            n0 n0Var2 = this.f74893f;
            com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f74894g;
            int i16 = this.f74896i;
            AppBrandErrorInfoParcelable appBrandErrorInfoParcelable = this.E;
            n0Var2.D(lVar, i16, str2, new f51.d(appBrandErrorInfoParcelable.f76093d, appBrandErrorInfoParcelable.f76094e));
            ((g2) this.f74895h).a();
            return;
        }
        if (this.f74902r.equals("needConfirm")) {
            LinkedList linkedList = new LinkedList();
            for (int i17 = 0; i17 < this.f74909y; i17++) {
                byte[] byteArray = this.f74910z.getByteArray(i17 + "");
                vi5 vi5Var = new vi5();
                try {
                    vi5Var.parseFrom(byteArray);
                    linkedList.add(vi5Var);
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLogin", "parse scope info error %s", e16.getMessage());
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiLogin", e16, "", new Object[0]);
                    this.f74893f.D(this.f74894g, this.f74896i, "fail:internal error scope error", f51.b.f225909a);
                    ((g2) this.f74895h).a();
                    return;
                }
            }
            if (linkedList.size() > 0) {
                com.tencent.mm.sdk.platformtools.x3.h(new j2(this, linkedList));
            } else {
                this.f74893f.D(this.f74894g, this.f74896i, "fail:internal error scope empty", f51.f.f225959n);
                ((g2) this.f74895h).a();
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        LinkedList linkedList;
        h2 h2Var = new h2(this);
        if (this.f74899o.equals("login")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLogin", "start login", null);
            LinkedList linkedList2 = new LinkedList();
            this.f74903s = 1;
            this.f74906v = "";
            String str = this.f74900p;
            int i16 = this.f74904t;
            c40.e eVar = (c40.e) bv4.n0.c(c40.e.class);
            int i17 = this.A;
            l2 l2Var = new l2(this, h2Var);
            ((b40.e) eVar).getClass();
            kf0.c cVar = new kf0.c(str, linkedList2, 1, "", "", i16, i17, l2Var);
            com.tencent.mm.modelbase.o oVar = cVar.f288996d;
            if ((oVar == null ? null : (gs3) oVar.f66620a.f66594a).f400248m == null) {
                (oVar == null ? null : (gs3) oVar.f66620a.f66594a).f400248m = new j17();
            }
            (oVar != null ? (gs3) oVar.f66620a.f66594a : null).f400248m.f402037f = this.B;
            rg0.j1.d().g(cVar);
            return;
        }
        if (this.f74899o.equals("loginConfirm")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLogin", "start loginConfirm", null);
            String str2 = this.f74900p;
            ArrayList arrayList = this.f74898n;
            int i18 = this.f74903s;
            String str3 = this.f74906v;
            int i19 = this.f74904t;
            int i26 = this.f74905u;
            c40.e eVar2 = (c40.e) bv4.n0.c(c40.e.class);
            if (arrayList == null) {
                linkedList = null;
            } else {
                LinkedList linkedList3 = new LinkedList();
                linkedList3.addAll(arrayList);
                linkedList = linkedList3;
            }
            int i27 = this.A;
            m2 m2Var = new m2(this, h2Var, i26);
            ((b40.e) eVar2).getClass();
            kf0.d dVar = new kf0.d(str2, linkedList, i18, str3, i19, i26, i27, m2Var);
            com.tencent.mm.modelbase.o oVar2 = dVar.f288999d;
            if ((oVar2 == null ? null : (es3) oVar2.f66620a.f66594a).f398474m == null) {
                (oVar2 == null ? null : (es3) oVar2.f66620a.f66594a).f398474m = new j17();
            }
            (oVar2 != null ? (es3) oVar2.f66620a.f66594a : null).f398474m.f402037f = this.B;
            rg0.j1.d().g(dVar);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f74897m);
        parcel.writeInt(this.f74896i);
        parcel.writeString(this.f74899o);
        parcel.writeString(this.f74900p);
        parcel.writeString(this.f74901q);
        parcel.writeString(this.f74902r);
        parcel.writeString(this.f74906v);
        parcel.writeInt(this.f74903s);
        parcel.writeString(this.f74907w);
        parcel.writeString(this.f74908x);
        parcel.writeInt(this.f74909y);
        parcel.writeBundle(this.f74910z);
        parcel.writeStringList(this.f74898n);
        parcel.writeInt(this.f74904t);
        parcel.writeInt(this.f74905u);
        parcel.writeInt(this.A);
        parcel.writeInt(this.B);
        parcel.writeInt(this.C);
        parcel.writeString(this.D);
        parcel.writeParcelable(this.E, i16);
    }

    public JsApiLogin$LoginTask(Parcel parcel) {
        q(parcel);
    }
}
