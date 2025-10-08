package com.tencent.mapsdk.internal;

import android.content.Context;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.ko;
import com.tencent.mapsdk.internal.so.AnonymousClass2;
import com.tencent.mapsdk.vector.VectorMap;
import com.tencent.tencentmap.mapsdk.maps.TencentMapOptions;
import com.tencent.tencentmap.mapsdk.maps.model.Language;
import com.tencent.tencentmap.mapsdk.maps.model.OverSeaSource;
import com.tencent.tencentmap.mapsdk.maps.model.OverSeaTileProvider;
import com.tencent.tencentmap.mapsdk.maps.model.TileOverlay;
import com.tencent.tencentmap.mapsdk.maps.model.TileOverlayOptions;
import java.util.List;

/* loaded from: classes11.dex */
public final class sp {

    /* renamed from: f */
    private static final int f32933f = 7;

    /* renamed from: a */
    public tr f32934a;

    /* renamed from: b */
    public so f32935b;

    /* renamed from: c */
    public OverSeaTileProvider f32936c;

    /* renamed from: e */
    public boolean f32938e;

    /* renamed from: h */
    private TileOverlayOptions f32940h;

    /* renamed from: g */
    private TileOverlay f32939g = null;

    /* renamed from: d */
    public volatile boolean f32937d = false;

    public sp(tr trVar) {
        this.f32934a = null;
        this.f32934a = trVar;
        if (kk.a("5.8.3", "4.0.9")) {
            kt.c(mz.a(this.f32934a.I(), (TencentMapOptions) null).a() + "/tencentmapsdk/rastermap/unmainland");
            kt.c(mz.a(this.f32934a.I(), (TencentMapOptions) null).b().getPath() + "/rastermap/taiwan");
        }
    }

    private void a(Context context, OverSeaSource overSeaSource) {
        so soVar = new so();
        this.f32935b = soVar;
        if (context != null) {
            soVar.f32923i = overSeaSource;
            ko.a((ko.g) soVar.new AnonymousClass2(context, overSeaSource)).a((ko.b.a) Boolean.FALSE, (ko.a<ko.b.a>) null);
        }
    }

    private boolean c() {
        return this.f32937d;
    }

    private void d() {
        this.f32937d = true;
    }

    private void e() {
        TileOverlay tileOverlay = this.f32939g;
        if (tileOverlay == null) {
            return;
        }
        tileOverlay.clearTileCache();
    }

    private void f() {
        if (kk.a("5.8.3", "4.0.9")) {
            kt.c(mz.a(this.f32934a.I(), (TencentMapOptions) null).a() + "/tencentmapsdk/rastermap/unmainland");
            kt.c(mz.a(this.f32934a.I(), (TencentMapOptions) null).b().getPath() + "/rastermap/taiwan");
        }
    }

    private void g() {
        M m16;
        ne neVar;
        tr trVar = this.f32934a;
        TileOverlay tileOverlay = this.f32939g;
        if (trVar == null || (m16 = trVar.e_) == 0 || (neVar = trVar.f33689as) == null || tileOverlay == null) {
            return;
        }
        neVar.j(((VectorMap) m16).f33929p);
        neVar.k(true);
        tileOverlay.remove();
        this.f32939g = null;
        this.f32940h = null;
    }

    private void h() {
        tr trVar;
        sx sxVarB;
        if (this.f32939g != null || (trVar = this.f32934a) == null || trVar.e_ == 0 || trVar.f33689as == null || (sxVarB = this.f32935b.b()) == null) {
            return;
        }
        LogUtil.c(kx.f31646i, "\u83b7\u53d6\u6d77\u5916\u56fe\u56fe\u6e90\uff1a".concat(String.valueOf(sxVarB)));
        ne neVar = this.f32934a.f33689as;
        neVar.j(false);
        neVar.k(false);
        this.f32936c = new sq(sxVarB, this.f32935b.f32923i, neVar.f30440e);
        String strD = this.f32935b.d();
        String strA = this.f32935b.a();
        LogUtil.c(kx.f31646i, "\u6d77\u5916\u74e6\u7247\u7f13\u5b58\u76ee\u5f55\uff1a".concat(String.valueOf(strA)));
        TileOverlayOptions tileOverlayOptionsDataLevelRange = new TileOverlayOptions().tileProvider(this.f32936c).displayHD(false).levelOffset(0).versionInfo(strD).zIndex(1).diskCacheDir(strA).dataLevelRange(3, 18);
        this.f32940h = tileOverlayOptionsDataLevelRange;
        this.f32939g = neVar.K.b(tileOverlayOptionsDataLevelRange);
        LogUtil.c(kx.f31646i, "\u5f00\u542f\u6d77\u5916\u56fe");
    }

    private so i() {
        return this.f32935b;
    }

    private boolean j() {
        return this.f32935b.f32919e;
    }

    private boolean k() {
        return this.f32939g != null;
    }

    public final void b() {
        M m16;
        C c16;
        LogUtil.c(kx.f31646i, "\u68c0\u67e5\u6d77\u5916\u56fe\u72b6\u6001");
        tr trVar = this.f32934a;
        if (trVar == null || (m16 = trVar.e_) == 0 || (c16 = trVar.d_) == 0) {
            return;
        }
        if (((VectorMap) m16).s() < 7) {
            g();
            LogUtil.c(kx.f31646i, "\u7ea7\u522b\u65e0\u6548");
            return;
        }
        LogUtil.c(kx.f31646i, "\u7ea7\u522b\u6709\u6548");
        if (!this.f32935b.f32919e || !c16.f30443h) {
            if (this.f32939g != null) {
                g();
            }
            LogUtil.c(kx.f31646i, "\u6743\u9650\u65e0\u6548");
            return;
        }
        LogUtil.c(kx.f31646i, "\u6743\u9650\u6709\u6548");
        if (!c16.f30442g) {
            if (this.f32939g != null) {
                g();
            }
            LogUtil.c(kx.f31646i, "\u8fb9\u754c\u7ebf\u65e0\u6548");
            return;
        }
        LogUtil.c(kx.f31646i, "\u8fb9\u754c\u7ebf\u6709\u6548");
        boolean z16 = this.f32935b.f32922h;
        LogUtil.c(kx.f31646i, "\u6570\u636e\u914d\u7f6e\u6a21\u5f0f\uff1a".concat(z16 ? "\u6697\u8272" : "\u4eae\u8272"));
        boolean zO = ((ne) this.f32934a.d_).o();
        LogUtil.c(kx.f31646i, "\u5f53\u524d\u5730\u56fe\u6a21\u5f0f\uff1a".concat(zO ? "\u6697\u8272" : "\u4eae\u8272"));
        if (zO != z16) {
            LogUtil.c(kx.f31646i, "\u66f4\u65b0\u6697\u8272\u6a21\u5f0f\uff1a".concat(String.valueOf(zO)));
            this.f32935b.a(zO);
            g();
            OverSeaTileProvider overSeaTileProvider = this.f32936c;
            if (overSeaTileProvider != null) {
                overSeaTileProvider.onDayNightChange(z16);
            }
        }
        if (this.f32938e) {
            this.f32938e = false;
            g();
        }
        if (this.f32939g == null) {
            h();
        }
    }

    public final void a() {
        b();
        TileOverlayOptions tileOverlayOptions = this.f32940h;
        if (tileOverlayOptions != null) {
            tileOverlayOptions.versionInfo(this.f32935b.d()).diskCacheDir(this.f32935b.a());
        }
        TileOverlay tileOverlay = this.f32939g;
        if (tileOverlay != null) {
            tileOverlay.reload();
        }
    }

    private void a(Language language) {
        if (language == null) {
            return;
        }
        so soVar = this.f32935b;
        if (soVar.f32924j != language) {
            soVar.f32924j = language;
            OverSeaTileProvider overSeaTileProvider = this.f32936c;
            if (overSeaTileProvider != null) {
                overSeaTileProvider.onLanguageChange(language);
            }
            a();
        }
    }

    private boolean a(gc[] gcVarArr) {
        tr trVar = this.f32934a;
        if (trVar == null) {
            return true;
        }
        gc[] gcVarArrAh = trVar.ah();
        if (gcVarArr == null) {
            return true;
        }
        return sm.a(gcVarArrAh, gcVarArr);
    }

    private void a(OverSeaTileProvider overSeaTileProvider) {
        if (this.f32936c != overSeaTileProvider) {
            LogUtil.c(kx.f31646i, "\u8bbe\u7f6e\u81ea\u5b9a\u4e49\u6d77\u5916\u56fe\u6e90\uff0cold[" + this.f32936c + "] to new[" + overSeaTileProvider + "]");
            this.f32936c = overSeaTileProvider;
            this.f32938e = true;
            so soVar = this.f32935b;
            soVar.f32925k = overSeaTileProvider;
            List<ss> listC = soVar.c();
            tr trVar = this.f32934a;
            if (trVar != null) {
                trVar.a(false, listC);
            }
            a();
        }
    }
}
