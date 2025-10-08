package com.tencent.mapsdk.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.tencent.map.tools.json.JsonUtils;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.ce;
import com.tencent.mapsdk.internal.cg;
import com.tencent.mapsdk.internal.hq;
import com.tencent.mapsdk.internal.ku;
import com.tencent.mapsdk.internal.qa;
import com.tencent.mapsdk.internal.qb;
import com.tencent.mapsdk.vector.VectorMap;
import com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptor;
import com.tencent.tencentmap.mapsdk.maps.model.CameraPosition;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class rk extends bm implements cd, fr, oz, qa.b {

    /* renamed from: c, reason: collision with root package name */
    private static final String f32618c = "PromoteImage";

    /* renamed from: d, reason: collision with root package name */
    private static final String f32619d = "promote-image-enable";

    /* renamed from: e, reason: collision with root package name */
    private static final String f32620e = "promote-image-max-zoom";

    /* renamed from: f, reason: collision with root package name */
    private static final String f32621f = "promote-image-min-zoom";

    /* renamed from: g, reason: collision with root package name */
    private static final int f32622g = 22;

    /* renamed from: h, reason: collision with root package name */
    private static final int f32623h = 15;

    /* renamed from: b, reason: collision with root package name */
    int f32624b = a.f32637a;

    /* renamed from: i, reason: collision with root package name */
    private boolean f32625i;

    /* renamed from: m, reason: collision with root package name */
    private int f32626m;

    /* renamed from: n, reason: collision with root package name */
    private int f32627n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f32628o;

    /* renamed from: p, reason: collision with root package name */
    private SharedPreferences f32629p;

    /* renamed from: q, reason: collision with root package name */
    private CameraPosition f32630q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f32631r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f32632s;

    /* renamed from: t, reason: collision with root package name */
    private cg f32633t;

    /* renamed from: u, reason: collision with root package name */
    private ce f32634u;

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final int f32637a = 1;

        /* renamed from: b, reason: collision with root package name */
        public static final int f32638b = 2;

        /* renamed from: c, reason: collision with root package name */
        public static final int f32639c = 3;

        /* renamed from: d, reason: collision with root package name */
        public static final int f32640d = 4;

        /* renamed from: e, reason: collision with root package name */
        public static final int f32641e = 5;

        /* renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ int[] f32642f = {1, 2, 3, 4, 5};

        private a(String str, int i16) {
        }

        private static int[] a() {
            return (int[]) f32642f.clone();
        }
    }

    private int l() {
        return this.f32624b;
    }

    private void m() {
        if (this.f32634u == null) {
            this.f32634u = new rj(this);
        }
    }

    private void n() {
        if (this.f32633t == null) {
            this.f32633t = new rl(this);
        }
    }

    @Override // com.tencent.mapsdk.internal.bm
    public final synchronized void c_() {
        super.c_();
        h();
        i();
        this.f32632s = true;
        LogUtil.b(f32618c, "onDestroy...");
    }

    @Override // com.tencent.mapsdk.internal.cd
    public final void e() {
        if (this.f32625i) {
            int i16 = this.f32624b;
            if (i16 == a.f32637a || i16 == a.f32641e) {
                LogUtil.b(f32618c, "startWatchingCamera");
                new cg.b();
                n();
                new ce.a();
                m();
                this.f32624b = a.f32638b;
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.cd
    public final void f() {
        az azVar;
        int i16 = this.f32624b;
        if (i16 == a.f32638b || i16 == a.f32640d) {
            LogUtil.b(f32618c, "resumeWatchingCamera");
            bn mapContext = getMapContext();
            if (mapContext == null || (azVar = (az) mapContext.f30438c) == null) {
                return;
            }
            VectorMap map = azVar.getMap();
            if (map == null) {
                LogUtil.e(f32618c, "resumeWatchingCamera tencentMap null.");
            } else {
                if (map.getCameraPosition() == null) {
                    return;
                }
                a(this.f32633t, this.f32634u);
                ((ne) mapContext).a(this);
                map.a((fr) this);
                this.f32624b = a.f32639c;
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.cd
    public final void g() {
        az azVar;
        if (this.f32624b == a.f32639c) {
            LogUtil.b(f32618c, "notifyUpdate");
            bn mapContext = getMapContext();
            if (mapContext == null || (azVar = (az) mapContext.f30438c) == null) {
                return;
            }
            VectorMap map = azVar.getMap();
            if (map == null) {
                LogUtil.e(f32618c, "notifyUpdate tencentMap null.");
                return;
            }
            CameraPosition cameraPosition = map.getCameraPosition();
            if (cameraPosition == null) {
                return;
            }
            float f16 = cameraPosition.zoom;
            if (!(f16 >= ((float) this.f32627n) && f16 <= ((float) this.f32626m)) || (cameraPosition.equals(this.f32630q) && !this.f32631r)) {
                LogUtil.b(f32618c, "the current position level[" + cameraPosition.zoom + "] is not in valid level range");
                return;
            }
            if (this.f32634u != null) {
                LogUtil.b(f32618c, "notifyUpdate to Layer");
                this.f32634u.a(cameraPosition, this.f32628o);
            }
            if (this.f32633t != null) {
                LogUtil.b(f32618c, "notifyUpdate to TileCache");
                this.f32633t.a(cameraPosition, this.f32628o, this.f32627n, this.f32626m);
            }
            this.f32630q = cameraPosition;
        }
    }

    @Override // com.tencent.mapsdk.internal.cd
    public final void h() {
        int i16 = this.f32624b;
        if (i16 == a.f32638b || i16 == a.f32639c) {
            LogUtil.b(f32618c, "pauseWatchingCamera");
            ne neVar = (ne) getMapContext();
            if (neVar != null) {
                neVar.b(this);
            }
            this.f32624b = a.f32640d;
        }
    }

    @Override // com.tencent.mapsdk.internal.cd
    public final void i() {
        int i16 = this.f32624b;
        if (i16 == a.f32638b || i16 == a.f32639c || i16 == a.f32640d) {
            LogUtil.b(f32618c, "stopWatchingCamera");
            this.f32624b = a.f32641e;
            this.f32634u.c();
            this.f32633t.a();
        }
    }

    @Override // com.tencent.mapsdk.internal.oz
    public final void j() {
    }

    @Override // com.tencent.mapsdk.internal.oz
    public final void k() {
        LogUtil.b(f32618c, "onMapCameraChangeStopped");
        g();
    }

    @Override // com.tencent.mapsdk.internal.cd
    public final ce m_() {
        return this.f32634u;
    }

    @Override // com.tencent.mapsdk.internal.bm
    public final void a(Context context) {
        super.a(context);
        LogUtil.b(f32618c, "onCreate");
    }

    @Override // com.tencent.mapsdk.internal.bm
    public final void b(bn bnVar) {
        super.b(bnVar);
        h();
    }

    @Override // com.tencent.mapsdk.internal.bm
    public final void c(bn bnVar) {
        super.c(bnVar);
        f();
    }

    @Override // com.tencent.mapsdk.internal.bm
    public final synchronized void d(bn bnVar) {
        super.d(bnVar);
        LogUtil.b(f32618c, "onUnregistered");
        if (bnVar == null) {
            return;
        }
        az azVar = (az) bnVar.f30438c;
        if (azVar != null) {
            azVar.b(this);
        }
        ((ne) bnVar).b(this);
    }

    @Override // com.tencent.mapsdk.internal.bm
    public final synchronized void a(bn bnVar) {
        super.a(bnVar);
        if (bnVar == null) {
            return;
        }
        this.f32632s = false;
        LogUtil.b(f32618c, "onRegistered");
        SharedPreferences sharedPreferencesA = ku.a(c(), bnVar.F().c());
        this.f32629p = sharedPreferencesA;
        this.f32625i = sharedPreferencesA.getBoolean(f32619d, false);
        this.f32626m = Math.min(22, this.f32629p.getInt(f32620e, 22));
        this.f32627n = Math.max(15, this.f32629p.getInt(f32621f, 15));
        az azVar = (az) bnVar.f30438c;
        if (azVar != null) {
            azVar.a(this);
        }
        if (this.f32625i) {
            e();
        }
    }

    @Override // com.tencent.mapsdk.internal.fr
    public final void i(int i16) {
        boolean zO;
        bn mapContext = getMapContext();
        if (mapContext == null || this.f32628o == (zO = mapContext.o())) {
            return;
        }
        this.f32628o = zO;
        this.f32631r = true;
        LogUtil.b(f32618c, "onStyleChanged isDarkMode ? ".concat(String.valueOf(zO)));
        g();
    }

    @Override // com.tencent.mapsdk.internal.cd
    public final cg d() {
        return this.f32633t;
    }

    @Override // com.tencent.mapsdk.internal.cd
    public final boolean a() {
        return this.f32625i;
    }

    private static void a(cg cgVar, ce ceVar) {
        ceVar.a();
        cgVar.a(ceVar);
    }

    @Override // com.tencent.mapsdk.internal.cd
    public final List<cc> a(String str) {
        try {
            return hq.a((Iterable) JsonUtils.parseToList(new JSONObject(str).optJSONArray("data"), ri.class, new Object[0]), (hq.h) new hq.h<ri, cc>() { // from class: com.tencent.mapsdk.internal.rk.1
                @Override // com.tencent.mapsdk.internal.hq.h
                public final /* synthetic */ cc a(ri riVar) {
                    int i16;
                    int i17;
                    int i18;
                    int i19;
                    ri riVar2 = riVar;
                    if (riVar2.b().latitude != 0.0d && riVar2.b().longitude != 0.0d && Integer.parseInt(riVar2.f32599g) >= Integer.parseInt(riVar2.f32600h) && !hr.a(riVar2.f32593a) && !hr.a(riVar2.f32598f) && (i16 = riVar2.f32596d) > 0 && (i17 = riVar2.f32597e) > 0 && i16 <= 32 && i17 <= 32 && i16 % 4 == 0 && i17 % 4 == 0 && (i18 = riVar2.f32594b) <= (i19 = riVar2.f32595c) && i19 <= rk.this.f32626m && i18 >= rk.this.f32627n) {
                        return riVar2;
                    }
                    return null;
                }

                /* renamed from: a, reason: avoid collision after fix types in other method */
                private cc a2(ri riVar) {
                    int i16;
                    int i17;
                    int i18;
                    int i19;
                    if (riVar.b().latitude != 0.0d && riVar.b().longitude != 0.0d && Integer.parseInt(riVar.f32599g) >= Integer.parseInt(riVar.f32600h) && !hr.a(riVar.f32593a) && !hr.a(riVar.f32598f) && (i16 = riVar.f32596d) > 0 && (i17 = riVar.f32597e) > 0 && i16 <= 32 && i17 <= 32 && i16 % 4 == 0 && i17 % 4 == 0 && (i18 = riVar.f32594b) <= (i19 = riVar.f32595c) && i19 <= rk.this.f32626m && i18 >= rk.this.f32627n) {
                        return riVar;
                    }
                    return null;
                }
            });
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // com.tencent.mapsdk.internal.cd
    public final BitmapDescriptor a(cc ccVar, byte[] bArr, boolean z16, boolean z17) {
        ce ceVar = this.f32634u;
        if (ceVar != null) {
            return ceVar.a(ccVar, bArr, z16, z17);
        }
        return null;
    }

    private void a(int i16) {
        this.f32624b = i16;
    }

    private boolean a(CameraPosition cameraPosition) {
        float f16 = cameraPosition.zoom;
        return f16 >= ((float) this.f32627n) && f16 <= ((float) this.f32626m);
    }

    @Override // com.tencent.mapsdk.internal.qa.b
    public final void a(qb.b bVar) {
        JSONObject jSONObject;
        if (bVar == null || (jSONObject = bVar.f32329g) == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("wechat_logo");
        LogUtil.b(f32618c, "onMapAuthoritySuccess... : ".concat(String.valueOf(jSONObjectOptJSONObject)));
        if (jSONObjectOptJSONObject != null) {
            this.f32625i = jSONObjectOptJSONObject.optInt("enable", 0) == 1;
            ku.a aVarA = ku.a(this.f32629p);
            aVarA.f31629a.putBoolean(f32619d, this.f32625i);
            aVarA.f31629a.commit();
            this.f32626m = jSONObjectOptJSONObject.optInt("zoom_max", 22);
            ku.a(this.f32629p).a(f32620e, this.f32626m);
            this.f32627n = Math.max(jSONObjectOptJSONObject.optInt("zoom_min", 15), 15);
            ku.a(this.f32629p).a(f32621f, this.f32627n);
            LogUtil.b(f32618c, "thisFeatureZoom : [" + this.f32627n + "~" + this.f32626m + "]");
        }
        ko.a(new Runnable() { // from class: com.tencent.mapsdk.internal.rk.2
            @Override // java.lang.Runnable
            public final void run() {
                if (rk.this.f32632s) {
                    return;
                }
                if (!rk.this.f32625i) {
                    rk.this.h();
                    rk.this.i();
                } else {
                    rk.this.e();
                    rk.this.f();
                    rk.this.g();
                }
            }
        });
    }

    @Override // com.tencent.mapsdk.internal.qa.b
    public final void a(int i16, String str) {
        LogUtil.b(f32618c, "onMapAuthorityFail... code:" + i16 + " msg:" + str);
        i();
    }
}
