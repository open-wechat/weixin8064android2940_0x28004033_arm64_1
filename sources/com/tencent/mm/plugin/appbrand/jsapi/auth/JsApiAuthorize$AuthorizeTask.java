package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.jsapi.auth.entity.MMAuthScopeRiskInfo;
import com.tencent.mm.plugin.appbrand.jsapi.auth.entity.MMUserPrivacyProtectInfo;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.as3;
import wq4.bs3;
import wq4.cs3;
import wq4.fr3;
import wq4.h27;
import wq4.j17;
import wq4.vi5;
import wq4.xi5;

/* loaded from: classes8.dex */
class JsApiAuthorize$AuthorizeTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiAuthorize$AuthorizeTask> CREATOR = new b1();
    public boolean A;
    public String B;
    public String C;
    public String D;
    public int E;
    public Bundle F;
    public String G;
    public MMAuthScopeRiskInfo H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f74866J;
    public int K;
    public String L;
    public String M;
    public String N;
    public boolean Q;

    /* renamed from: f, reason: collision with root package name */
    public transient n0 f74867f;

    /* renamed from: g, reason: collision with root package name */
    public transient com.tencent.mm.plugin.appbrand.y f74868g;

    /* renamed from: h, reason: collision with root package name */
    public transient o f74869h;

    /* renamed from: i, reason: collision with root package name */
    public int f74870i;

    /* renamed from: m, reason: collision with root package name */
    public String f74871m;

    /* renamed from: n, reason: collision with root package name */
    public ArrayList f74872n;

    /* renamed from: o, reason: collision with root package name */
    public String f74873o;

    /* renamed from: p, reason: collision with root package name */
    public String f74874p;

    /* renamed from: q, reason: collision with root package name */
    public h27 f74875q;

    /* renamed from: r, reason: collision with root package name */
    public String f74876r;

    /* renamed from: s, reason: collision with root package name */
    public int f74877s;

    /* renamed from: t, reason: collision with root package name */
    public int f74878t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f74879u;

    /* renamed from: v, reason: collision with root package name */
    public String f74880v;

    /* renamed from: w, reason: collision with root package name */
    public String f74881w;

    /* renamed from: x, reason: collision with root package name */
    public String f74882x;

    /* renamed from: y, reason: collision with root package name */
    public String f74883y;

    /* renamed from: z, reason: collision with root package name */
    public String f74884z;
    public MMUserPrivacyProtectInfo P = MMUserPrivacyProtectInfo.f75014f;
    public boolean R = false;

    public JsApiAuthorize$AuthorizeTask() {
    }

    public static void x(JsApiAuthorize$AuthorizeTask jsApiAuthorize$AuthorizeTask, int i16, ArrayList arrayList, boolean z16) {
        jsApiAuthorize$AuthorizeTask.f74873o = "authorizeConfirm";
        jsApiAuthorize$AuthorizeTask.f74872n = arrayList;
        jsApiAuthorize$AuthorizeTask.f74878t = i16;
        jsApiAuthorize$AuthorizeTask.f74879u = z16;
        jsApiAuthorize$AuthorizeTask.d();
        if (i16 == 2) {
            jsApiAuthorize$AuthorizeTask.f74867f.F(jsApiAuthorize$AuthorizeTask.f74868g, jsApiAuthorize$AuthorizeTask.f74870i, "fail auth deny", jsApiAuthorize$AuthorizeTask.z());
            ((s0) jsApiAuthorize$AuthorizeTask.f74869h).a();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f74871m = parcel.readString();
        this.f74870i = parcel.readInt();
        this.f74874p = parcel.readString();
        int i16 = parcel.readInt();
        if (i16 > 0) {
            this.f74875q = new h27();
            byte[] bArr = new byte[i16];
            parcel.readByteArray(bArr);
            try {
                this.f74875q.parseFrom(bArr);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiAuthorize", "AuthorizeTask parse wxaPluginAppInfo get exception:%s", e16);
                this.f74875q = null;
            }
        } else {
            this.f74875q = null;
        }
        this.f74876r = parcel.readString();
        this.f74873o = parcel.readString();
        this.f74880v = parcel.readString();
        this.f74881w = parcel.readString();
        this.E = parcel.readInt();
        this.F = parcel.readBundle(r0.class.getClassLoader());
        this.f74872n = parcel.createStringArrayList();
        this.f74877s = parcel.readInt();
        this.f74878t = parcel.readInt();
        this.I = parcel.readInt();
        this.f74866J = parcel.readInt();
        this.K = parcel.readInt();
        this.L = parcel.readString();
        this.f74884z = parcel.readString();
        this.f74883y = parcel.readString();
        this.f74882x = parcel.readString();
        this.C = parcel.readString();
        this.D = parcel.readString();
        this.A = parcel.readInt() == 1;
        this.B = parcel.readString();
        this.G = parcel.readString();
        this.H = (MMAuthScopeRiskInfo) parcel.readParcelable(MMAuthScopeRiskInfo.class.getClassLoader());
        this.M = parcel.readString();
        this.N = parcel.readString();
        this.P = (MMUserPrivacyProtectInfo) parcel.readParcelable(MMUserPrivacyProtectInfo.class.getClassLoader());
        this.f74879u = parcel.readInt() == 1;
        this.Q = parcel.readInt() == 1;
        this.R = parcel.readInt() == 1;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        if (!this.f74868g.isRunning()) {
            ((s0) this.f74869h).a();
            return;
        }
        if (this.f74876r.equals("ok")) {
            if (this.M == null || x8.K0(this.N) || this.M.equals(this.N)) {
                this.f74867f.F(this.f74868g, this.f74870i, "ok", z());
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAuthorize", "targetScope:%s, selectScope:%s", this.M, this.N);
                this.f74867f.F(this.f74868g, this.f74870i, "fail auth deny", z());
            }
            ((s0) this.f74869h).a();
            return;
        }
        if (this.f74876r.equals("fail")) {
            this.f74867f.F(this.f74868g, this.f74870i, x8.K0(this.L) ? String.format("fail:login error %s", Integer.valueOf(this.K)) : String.format("fail:%s", this.L), z());
            ((s0) this.f74869h).a();
            return;
        }
        if (this.f74876r.equals("risk_intercepted")) {
            if (this.H != null) {
                ((rd5.t0) rd5.t0.f344539d).B(new x0(this));
            }
            ((s0) this.f74869h).a();
            return;
        }
        if (this.f74876r.equals("needConfirm")) {
            LinkedList linkedList = new LinkedList();
            for (int i16 = 0; i16 < this.E; i16++) {
                byte[] byteArray = this.F.getByteArray(i16 + "");
                vi5 vi5Var = new vi5();
                try {
                    vi5Var.parseFrom(byteArray);
                    linkedList.add(vi5Var);
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiAuthorize", "IOException %s", e16.getMessage());
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiAuthorize", e16, "", new Object[0]);
                    this.f74867f.F(this.f74868g, this.f74870i, "fail:internal error scope error", z());
                    ((s0) this.f74869h).a();
                    return;
                }
            }
            if (linkedList.size() > 0) {
                this.f74868g.p(new y0(this, linkedList));
            } else {
                this.f74867f.F(this.f74868g, this.f74870i, "fail:internal error scope empty", z());
                ((s0) this.f74869h).a();
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        LinkedList linkedList;
        final v0 v0Var = new v0(this);
        if (!this.f74873o.equals(o1.NAME)) {
            if (this.f74873o.equals("authorizeConfirm")) {
                String str = this.f74874p;
                ArrayList arrayList = this.f74872n;
                int i16 = this.f74877s;
                final int i17 = this.f74878t;
                boolean z16 = this.f74879u;
                c40.e eVar = (c40.e) bv4.n0.c(c40.e.class);
                if (arrayList == null) {
                    linkedList = null;
                } else {
                    LinkedList linkedList2 = new LinkedList();
                    linkedList2.addAll(arrayList);
                    linkedList = linkedList2;
                }
                int i18 = this.I;
                c40.h hVar = new c40.h() { // from class: com.tencent.mm.plugin.appbrand.jsapi.auth.JsApiAuthorize$AuthorizeTask$$a
                    @Override // c40.h
                    public final void a(int i19, int i26, String str2, c40.i iVar) {
                        d1 d1Var = v0Var;
                        if (i19 != 0 || i26 != 0) {
                            ((v0) d1Var).a(-1, "confirm cgi fail");
                            return;
                        }
                        if (iVar == null || i17 == 2) {
                            return;
                        }
                        bs3 bs3Var = (bs3) ((kf0.b) iVar).f288993d.f66621b.f66604a;
                        fr3 fr3Var = bs3Var.f395897d;
                        int i27 = fr3Var.f399330d;
                        String str3 = fr3Var.f399331e;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAuthorize", "stev NetSceneJSAuthorizeConfirm jsErrcode %d", Integer.valueOf(i27));
                        if (i27 != 0) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiAuthorize", "onSceneEnd NetSceneJSAuthorizeConfirm ERROR %s", str3);
                            ((v0) d1Var).a(i27, str3);
                            return;
                        }
                        LinkedList linkedList3 = bs3Var.f395898e;
                        MMAuthScopeRiskInfo mMAuthScopeRiskInfo = linkedList3 != null && linkedList3.size() > 0 && ((xi5) linkedList3.get(0)).f414366e != null ? new MMAuthScopeRiskInfo(((xi5) linkedList3.get(0)).f414366e) : null;
                        if (mMAuthScopeRiskInfo == null) {
                            JsApiAuthorize$AuthorizeTask jsApiAuthorize$AuthorizeTask = ((v0) d1Var).f75293a;
                            jsApiAuthorize$AuthorizeTask.f74876r = "ok";
                            jsApiAuthorize$AuthorizeTask.c();
                        } else {
                            JsApiAuthorize$AuthorizeTask jsApiAuthorize$AuthorizeTask2 = ((v0) d1Var).f75293a;
                            jsApiAuthorize$AuthorizeTask2.f74876r = "risk_intercepted";
                            jsApiAuthorize$AuthorizeTask2.H = mMAuthScopeRiskInfo;
                            jsApiAuthorize$AuthorizeTask2.c();
                        }
                    }
                };
                ((b40.e) eVar).getClass();
                kf0.b bVar = new kf0.b(str, linkedList, i16, i17, i18, hVar);
                com.tencent.mm.modelbase.o oVar = bVar.f288993d;
                if ((oVar == null ? null : (as3) oVar.f66620a.f66594a).f395082h == null) {
                    (oVar == null ? null : (as3) oVar.f66620a.f66594a).f395082h = new j17();
                }
                (oVar != null ? (as3) oVar.f66620a.f66594a : null).f395082h.f402037f = this.f74866J;
                as3 as3Var = (as3) oVar.f66620a.f66594a;
                if (as3Var != null) {
                    as3Var.f395083i = z16;
                }
                rg0.j1.d().g(bVar);
                return;
            }
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(new JSONObject(this.f74871m).optString("scope"));
            LinkedList linkedList3 = new LinkedList();
            for (int i19 = 0; i19 < jSONArray.length(); i19++) {
                linkedList3.add(jSONArray.optString(i19));
            }
            if (linkedList3.size() > 0) {
                this.M = (String) linkedList3.get(0);
            }
            String str2 = this.f74874p;
            h27 h27Var = this.f74875q;
            int i26 = this.f74877s;
            boolean z17 = this.Q;
            c40.e eVar2 = (c40.e) bv4.n0.c(c40.e.class);
            int i27 = this.I;
            c1 c1Var = new c1(this, v0Var);
            ((b40.e) eVar2).getClass();
            kf0.a aVar = new kf0.a(str2, h27Var, linkedList3, i26, i27, z17, c1Var);
            com.tencent.mm.modelbase.o oVar2 = aVar.f288990d;
            if ((oVar2 == null ? null : (cs3) oVar2.f66620a.f66594a).f396743g == null) {
                (oVar2 == null ? null : (cs3) oVar2.f66620a.f66594a).f396743g = new j17();
            }
            (oVar2 != null ? (cs3) oVar2.f66620a.f66594a : null).f396743g.f402037f = this.f74866J;
            rg0.j1.d().g(aVar);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiAuthorize", "Exception %s", e16.getMessage());
            this.f74876r = "fail";
            c();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        byte[] byteArray;
        parcel.writeString(this.f74871m);
        parcel.writeInt(this.f74870i);
        parcel.writeString(this.f74874p);
        h27 h27Var = this.f74875q;
        if (h27Var != null) {
            try {
                byteArray = h27Var.toByteArray();
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiAuthorize", "AuthorizeTask writeToParcel wxaPluginAppInfo.toByteArray get exception:%s", e16);
                byteArray = new byte[0];
            }
            parcel.writeInt(byteArray.length);
            if (byteArray.length > 0) {
                parcel.writeByteArray(byteArray);
            }
        } else {
            parcel.writeInt(0);
        }
        parcel.writeString(this.f74876r);
        parcel.writeString(this.f74873o);
        parcel.writeString(this.f74880v);
        parcel.writeString(this.f74881w);
        parcel.writeInt(this.E);
        parcel.writeBundle(this.F);
        parcel.writeStringList(this.f74872n);
        parcel.writeInt(this.f74877s);
        parcel.writeInt(this.f74878t);
        parcel.writeInt(this.I);
        parcel.writeInt(this.f74866J);
        parcel.writeInt(this.K);
        parcel.writeString(this.L);
        parcel.writeString(this.f74884z);
        parcel.writeString(this.f74883y);
        parcel.writeString(this.f74882x);
        parcel.writeString(this.C);
        parcel.writeString(this.D);
        parcel.writeInt(this.A ? 1 : 0);
        parcel.writeString(this.B);
        parcel.writeString(this.G);
        parcel.writeParcelable(this.H, i16);
        parcel.writeString(this.M);
        parcel.writeString(this.N);
        parcel.writeParcelable(this.P, i16);
        parcel.writeInt(this.f74879u ? 1 : 0);
        parcel.writeInt(this.Q ? 1 : 0);
        parcel.writeInt(this.R ? 1 : 0);
    }

    public final void y(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f74867f.F(this.f74868g, this.f74870i, "fail auth cancel", z());
        } else {
            this.f74867f.F(this.f74868g, this.f74870i, str, z());
        }
        ((s0) this.f74869h).a();
    }

    public final JSONObject z() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("showedModal", this.R ? 1 : 0);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public JsApiAuthorize$AuthorizeTask(Parcel parcel) {
        q(parcel);
    }
}
