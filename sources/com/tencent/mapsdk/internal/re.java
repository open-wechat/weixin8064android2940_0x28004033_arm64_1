package com.tencent.mapsdk.internal;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.tencent.map.lib.callbacks.TileOverlayCallback;
import com.tencent.map.tools.CallbackRunnable;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.tk;
import com.tencent.mapsdk.internal.tk.AnonymousClass17;
import com.tencent.tencentmap.mapsdk.maps.TencentMapOptions;
import com.tencent.tencentmap.mapsdk.maps.model.Tile;
import com.tencent.tencentmap.mapsdk.maps.model.TileOverlayOptions;
import java.io.File;
import java.util.Hashtable;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public final class re {

    /* renamed from: a, reason: collision with root package name */
    public static final String f32578a = "tileOverlay";

    /* renamed from: b, reason: collision with root package name */
    public static final String f32579b = "getTile";

    /* renamed from: c, reason: collision with root package name */
    public static final int f32580c = 1;

    /* renamed from: d, reason: collision with root package name */
    public static final int f32581d = 2;

    /* renamed from: e, reason: collision with root package name */
    public static final int f32582e = 100;

    /* renamed from: j, reason: collision with root package name */
    private static final String f32583j = "x";

    /* renamed from: k, reason: collision with root package name */
    private static final String f32584k = "y";

    /* renamed from: l, reason: collision with root package name */
    private static final String f32585l = "z";

    /* renamed from: f, reason: collision with root package name */
    public tk f32586f;

    /* renamed from: g, reason: collision with root package name */
    public final Map<Integer, qz> f32587g = new Hashtable(4);

    /* renamed from: h, reason: collision with root package name */
    public final ne f32588h;

    /* renamed from: i, reason: collision with root package name */
    final String f32589i;

    /* renamed from: m, reason: collision with root package name */
    private rg f32590m;

    /* renamed from: n, reason: collision with root package name */
    private final Context f32591n;

    public re(Context context, ne neVar) {
        this.f32591n = context;
        this.f32588h = neVar;
        this.f32586f = neVar.f31947i;
        this.f32589i = mz.a(context, (TencentMapOptions) null).b().getPath();
    }

    private ne b() {
        return this.f32588h;
    }

    private boolean c() {
        return this.f32586f.v();
    }

    private void d() {
        Map<Integer, qz> map = this.f32587g;
        if (map == null || map.isEmpty()) {
            return;
        }
        for (qz qzVar : (qz[]) this.f32587g.values().toArray(new qz[this.f32587g.keySet().size()])) {
            qzVar.remove();
        }
    }

    public final qz a(int i16) {
        if (i16 >= 0) {
            return this.f32587g.get(Integer.valueOf(i16));
        }
        return null;
    }

    private Context a() {
        return this.f32591n;
    }

    private void c(int i16) {
        if (this.f32586f == null) {
            return;
        }
        this.f32587g.remove(Integer.valueOf(i16));
        this.f32586f.f(i16);
        lb.c(kx.f31640c, this.f32588h.N);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.tencentmap.mapsdk.maps.model.TileOverlay b(com.tencent.tencentmap.mapsdk.maps.model.TileOverlayOptions r5) {
        /*
            r4 = this;
            com.tencent.mapsdk.internal.qz r0 = r4.a(r5)
            if (r5 == 0) goto L17
            com.tencent.tencentmap.mapsdk.maps.model.TileProvider r1 = r5.getTileProvider()
            if (r1 == 0) goto L17
            boolean r2 = r1 instanceof com.tencent.mapsdk.internal.ro
            r3 = 0
            if (r2 == 0) goto L12
            goto L18
        L12:
            boolean r1 = r1 instanceof com.tencent.mapsdk.internal.sq
            if (r1 == 0) goto L17
            goto L18
        L17:
            r3 = 1
        L18:
            if (r3 == 0) goto L29
            if (r0 == 0) goto L29
            if (r5 == 0) goto L29
            int r1 = r5.getMinVisibleLevel()
            int r5 = r5.getMaxVisibleLevel()
            r0.a(r1, r5)
        L29:
            com.tencent.mapsdk.internal.ne r5 = r4.f32588h
            int r5 = r5.N
            java.lang.String r1 = "TTO"
            com.tencent.mapsdk.internal.lb.a(r1, r5)
            com.tencent.mapsdk.internal.ay r5 = new com.tencent.mapsdk.internal.ay
            r5.<init>(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.re.b(com.tencent.tencentmap.mapsdk.maps.model.TileOverlayOptions):com.tencent.tencentmap.mapsdk.maps.model.TileOverlay");
    }

    public final void a(qz qzVar) {
        int i16;
        if (qzVar == null || (i16 = qzVar.f32565p) <= 0) {
            return;
        }
        this.f32587g.put(Integer.valueOf(i16), qzVar);
    }

    public final qz a(TileOverlayOptions tileOverlayOptions) {
        if (this.f32590m == null) {
            this.f32590m = new rg(this);
        }
        return this.f32590m.a(tileOverlayOptions);
    }

    private void a(boolean z16) {
        this.f32586f.j(z16);
    }

    private int a(TileOverlayCallback tileOverlayCallback, boolean z16, boolean z17, int i16) {
        if (this.f32586f == null) {
            return -1;
        }
        lb.b(kx.f31640c, this.f32588h.N);
        tk tkVar = this.f32586f;
        return ((Integer) tkVar.a((CallbackRunnable<tk.AnonymousClass17>) tkVar.new AnonymousClass17(tileOverlayCallback, z16, z17, i16), (tk.AnonymousClass17) (-1))).intValue();
    }

    public final void b(int i16, int i17, int i18) {
        tk tkVar = this.f32586f;
        if (tkVar == null) {
            return;
        }
        tkVar.b(i16, i17, i18);
    }

    public final void b(int i16) {
        tk tkVar = this.f32586f;
        if (tkVar == null) {
            return;
        }
        tkVar.g(i16);
    }

    public final void a(int i16, int i17) {
        tk tkVar = this.f32586f;
        if (tkVar == null) {
            return;
        }
        tkVar.b(i16, i17);
    }

    public final void a(int i16, int i17, int i18) {
        tk tkVar = this.f32586f;
        if (tkVar == null) {
            return;
        }
        tkVar.a(i16, i17, i18);
    }

    public final byte[] a(String str) {
        int iA;
        qz qzVar;
        try {
            Uri uri = Uri.parse(str);
            if (!hr.a(uri.getAuthority(), f32579b) || (iA = a(uri)) == -1 || (qzVar = this.f32587g.get(Integer.valueOf(iA))) == null) {
                return null;
            }
            int iA2 = a(uri, f32583j);
            int iA3 = a(uri, f32584k);
            int iA4 = a(uri, f32585l);
            TileOverlayOptions tileOverlayOptions = qzVar.f32567r;
            if (tileOverlayOptions != null && tileOverlayOptions.getTileProvider() != null && iA4 >= 0) {
                String str2 = String.format(qz.f32560b, ks.b(qzVar.f32567r.getVersionInfo()), Integer.valueOf(iA2), Integer.valueOf(iA3), Integer.valueOf(iA4));
                Tile tile = qzVar.f32567r.getTileProvider().getTile(iA2, iA3, iA4);
                if (tile != null && tile != Tile.EMPTY_TILE) {
                    byte[] bArr = tile.mData;
                    if (bArr != null && bArr.length > 0) {
                        lb.b(kx.f31640c, "cacheId", (Object) str2, qzVar.f32569t);
                        qzVar.a(str2, bArr);
                    }
                    return bArr;
                }
                LogUtil.d(kx.f31640c, "Provider\u6ca1\u6709\u74e6\u7247\u6570\u636e\uff0c\u8fd4\u56de\u7a7a\u74e6\u5757");
                byte[] bArrA = hl.a();
                qzVar.a(str2, bArrA);
                return bArrA;
            }
            LogUtil.d(kx.f31640c, "\u65e0\u6548\u5750\u6807\uff0c\u8fd4\u56de\u7a7a\u74e6\u5757");
            return hl.a();
        } catch (Exception e16) {
            LogUtil.d(Log.getStackTraceString(e16));
            return null;
        }
    }

    private static int a(Uri uri) {
        String lastPathSegment;
        if (uri == null || (lastPathSegment = uri.getLastPathSegment()) == null) {
            return -1;
        }
        try {
            return Integer.parseInt(lastPathSegment);
        } catch (NumberFormatException e16) {
            LogUtil.d(Log.getStackTraceString(e16));
            return -1;
        }
    }

    private static int a(Uri uri, String str) {
        if (uri == null) {
            return -1;
        }
        try {
            return Integer.parseInt(uri.getQueryParameter(str));
        } catch (NumberFormatException e16) {
            LogUtil.d(Log.getStackTraceString(e16));
            return -1;
        }
    }

    private static void a(Context context) {
        File[] fileArrListFiles;
        if (context == null) {
            return;
        }
        File file = new File(mz.a(context, (TencentMapOptions) null).b().getPath() + "/tile/");
        if (!file.exists() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (File file2 : fileArrListFiles) {
            if (jCurrentTimeMillis - file2.lastModified() > TimeUnit.DAYS.toMillis(7L)) {
                ks.b(file2);
            }
        }
    }
}
