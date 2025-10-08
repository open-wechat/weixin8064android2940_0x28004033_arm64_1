package com.tencent.mapsdk.internal;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.tencent.map.lib.callbacks.TileOverlayCallback;
import com.tencent.map.tools.CallbackRunnable;
import com.tencent.mapsdk.core.utils.cache.DiskCache;
import com.tencent.mapsdk.core.utils.cache.MemoryCache;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.jy;
import com.tencent.mapsdk.internal.lw;
import com.tencent.mapsdk.internal.tk;
import com.tencent.mapsdk.internal.tk.AnonymousClass17;
import com.tencent.tencentmap.mapsdk.maps.model.Tile;
import com.tencent.tencentmap.mapsdk.maps.model.TileOverlayOptions;
import com.tencent.tencentmap.mapsdk.maps.model.TileProvider;
import java.io.File;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes11.dex */
public class qz extends po implements TileOverlayCallback {

    /* renamed from: b */
    static final String f32560b = "%s" + File.separatorChar + "%d-%d-%d";

    /* renamed from: d */
    static final String f32561d = "/tile/";

    /* renamed from: u */
    private static final String f32562u = "GLTileOverlay";

    /* renamed from: v */
    private static final boolean f32563v = false;

    /* renamed from: w */
    private static final long f32564w = 1024;
    private final mb A;

    /* renamed from: p */
    public int f32565p;

    /* renamed from: q */
    public final re f32566q;

    /* renamed from: r */
    public final TileOverlayOptions f32567r;

    /* renamed from: s */
    public jy<rb> f32568s;

    /* renamed from: t */
    final int f32569t;

    /* renamed from: x */
    private final Map<String, Integer> f32570x;

    /* renamed from: y */
    private lw f32571y;

    /* renamed from: z */
    private BlockingQueue<Runnable> f32572z;

    /* renamed from: com.tencent.mapsdk.internal.qz$1 */
    public class AnonymousClass1 extends mb {
        public AnonymousClass1() {
        }

        @Override // com.tencent.mapsdk.internal.mb, com.tencent.mapsdk.internal.lv
        public final void a(String str, byte[] bArr) {
            super.a(str, bArr);
            ne neVar = qz.this.f32566q.f32588h;
            if (neVar == null) {
                return;
            }
            neVar.f31947i.a(str, bArr);
        }

        @Override // com.tencent.mapsdk.internal.mb, com.tencent.mapsdk.internal.lv
        public final void b(String str) {
            lw lwVar = qz.this.f32571y;
            if (lwVar != null) {
                lw.a aVar = lwVar.f31817a.get(str);
                Runnable runnable = aVar != null ? aVar.f31831a : null;
                if (runnable != null) {
                    qz.this.f32572z.remove(runnable);
                }
            }
        }
    }

    public qz(re reVar, TileOverlayOptions tileOverlayOptions) {
        super((az) reVar.f32588h.f30438c);
        this.f32570x = new ConcurrentHashMap();
        this.A = new mb() { // from class: com.tencent.mapsdk.internal.qz.1
            public AnonymousClass1() {
            }

            @Override // com.tencent.mapsdk.internal.mb, com.tencent.mapsdk.internal.lv
            public final void a(String str, byte[] bArr) {
                super.a(str, bArr);
                ne neVar = qz.this.f32566q.f32588h;
                if (neVar == null) {
                    return;
                }
                neVar.f31947i.a(str, bArr);
            }

            @Override // com.tencent.mapsdk.internal.mb, com.tencent.mapsdk.internal.lv
            public final void b(String str) {
                lw lwVar = qz.this.f32571y;
                if (lwVar != null) {
                    lw.a aVar = lwVar.f31817a.get(str);
                    Runnable runnable = aVar != null ? aVar.f31831a : null;
                    if (runnable != null) {
                        qz.this.f32572z.remove(runnable);
                    }
                }
            }
        };
        this.f32569t = reVar.f32588h.N;
        this.f32566q = reVar;
        this.f32567r = tileOverlayOptions;
        int iIntValue = -1;
        if (tileOverlayOptions == null) {
            this.f32565p = -1;
            return;
        }
        this.f32568s = f();
        boolean zIsDisplayHD = tileOverlayOptions.isDisplayHD();
        boolean zIsReuseTile = tileOverlayOptions.isReuseTile();
        int levelOffset = tileOverlayOptions.getLevelOffset();
        if (reVar.f32586f != null) {
            lb.b(kx.f31640c, reVar.f32588h.N);
            tk tkVar = reVar.f32586f;
            iIntValue = ((Integer) tkVar.a((CallbackRunnable<tk.AnonymousClass17>) tkVar.new AnonymousClass17(this, zIsDisplayHD, zIsReuseTile, levelOffset), (tk.AnonymousClass17) (-1))).intValue();
        }
        this.f32565p = iIntValue;
        if (iIntValue > 0) {
            reVar.a(iIntValue, tileOverlayOptions.getMinDataLevel(), tileOverlayOptions.getMaxDataLevel());
        }
        a(tileOverlayOptions.getZIndex());
    }

    private int h() {
        return this.f32565p;
    }

    private re i() {
        return this.f32566q;
    }

    private TileProvider j() {
        return this.f32567r.getTileProvider();
    }

    private rd k() {
        return new rd(this.f32566q);
    }

    private void l() {
        a(true);
    }

    private void m() throws SecurityException {
        jy<rb> jyVar = this.f32568s;
        if (jyVar == null) {
            return;
        }
        if (jyVar instanceof kb) {
            jy jyVarA = ((kb) jyVar).a(0);
            if (jyVarA instanceof MemoryCache) {
                jyVarA.b();
            }
            jy jyVarA2 = ((kb) this.f32568s).a(1);
            if (jyVarA2 instanceof DiskCache) {
                ((DiskCache) jyVarA2).f();
            }
        } else if (jyVar instanceof MemoryCache) {
            jyVar.b();
        }
        this.f32570x.clear();
    }

    public int b(int i16) {
        return i16 + 100;
    }

    public final synchronized lw d() {
        if (this.f32571y == null) {
            lw lwVar = new lw();
            this.f32571y = lwVar;
            lwVar.a(this.A);
            ThreadPoolExecutor threadPoolExecutorC = ht.c();
            this.f32572z = threadPoolExecutorC.getQueue();
            this.f32571y.f31818b = threadPoolExecutorC;
        }
        return this.f32571y;
    }

    public final void e() {
        jy<rb> jyVar = this.f32568s;
        if (jyVar == null) {
            return;
        }
        jyVar.b();
        this.f32570x.clear();
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof qz) && this.f32565p == ((qz) obj).f32565p;
    }

    public final jy<rb> f() {
        TileOverlayOptions tileOverlayOptions;
        if (this.f32566q == null) {
            return null;
        }
        MemoryCache.a aVar = new MemoryCache.a(this.f32569t);
        aVar.f30181d = false;
        aVar.f30179b = this.f32567r.getMaxMemoryCacheSize(this.f32566q.f32588h);
        aVar.f30180c = new a((byte) 0);
        if (TextUtils.isEmpty(this.f32566q.f32589i) || (tileOverlayOptions = this.f32567r) == null || TextUtils.isEmpty(tileOverlayOptions.getDiskCacheDir())) {
            return kc.a(this.f32569t, rb.class, aVar);
        }
        DiskCache.c cVar = new DiskCache.c(this.f32569t);
        if (!TextUtils.isEmpty(g())) {
            cVar.c();
        }
        String str = g() + this.f32567r.getDiskCacheDir();
        cVar.f30165c = new File(this.f32566q.f32589i);
        cVar.f30166d = str;
        cVar.f31512k = -1;
        cVar.f31513l = new ra();
        cVar.f30167e = new rc(this.f32566q.f32589i + File.separator + str);
        return kc.a(this.f32569t, rb.class, aVar, cVar);
    }

    @Override // com.tencent.mapsdk.internal.au
    public final ao f_() {
        return null;
    }

    public String g() {
        return f32561d;
    }

    @Override // com.tencent.mapsdk.internal.po
    public final void h_() throws SecurityException {
        if (this.f32566q == null || this.f32565p < 0) {
            return;
        }
        m();
        synchronized (this) {
            lw lwVar = this.f32571y;
            if (lwVar != null) {
                lwVar.a();
                this.f32571y = null;
            }
        }
        re reVar = this.f32566q;
        int i16 = this.f32565p;
        if (reVar.f32586f != null) {
            reVar.f32587g.remove(Integer.valueOf(i16));
            reVar.f32586f.f(i16);
            lb.c(kx.f31640c, reVar.f32588h.N);
        }
    }

    public int hashCode() {
        return y().hashCode();
    }

    @Override // com.tencent.map.lib.callbacks.TileOverlayCallback
    public Bitmap onLoadTile(int i16, int i17, int i18, byte[] bArr) throws SecurityException {
        int i19;
        TileOverlayOptions tileOverlayOptions = this.f32567r;
        if (tileOverlayOptions == null || tileOverlayOptions.getTileProvider() == null) {
            return null;
        }
        String str = String.format(f32560b, ks.b(this.f32567r.getVersionInfo()), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
        int iE = lb.e(kx.f31640c, "load-count", this.f32569t);
        int iD = lb.d(kx.f31640c, "cache-count", this.f32569t);
        int iD2 = lb.d(kx.f31640c, "data-count", this.f32569t);
        int iD3 = lb.d(kx.f31640c, "req-count", this.f32569t);
        int iD4 = lb.d(kx.f31640c, "cancel-count", this.f32569t);
        rb rbVar = (rb) kc.a(this.f32568s).b(str, rb.class);
        if (rbVar != null) {
            iD = lb.e(kx.f31640c, "cache-count", this.f32569t);
            i19 = rbVar.f31521e;
            if (iE == iD3 + iD2 + iD + iD4) {
                lb.d(kx.f31640c, this.f32569t);
            }
        } else {
            i19 = 0;
        }
        lb.a("get from cache of cacheId:".concat(String.valueOf(str)), "dataLength:".concat(String.valueOf(i19)), "loadCount:".concat(String.valueOf(iE)), "reqCount:".concat(String.valueOf(iD3)), "dataCount:".concat(String.valueOf(iD2)), "cacheCount:".concat(String.valueOf(iD)), "cancelCount:".concat(String.valueOf(iD4)));
        if (rbVar != null) {
            this.f32570x.remove(str);
            rbVar.e();
            return rbVar.c();
        }
        Integer num = this.f32570x.get(str);
        if (num == null || num.intValue() <= 10) {
            this.f32570x.put(str, Integer.valueOf(num == null ? 0 : num.intValue() + 1));
            StringBuilder sb6 = new StringBuilder(128);
            sb6.append("tileOverlay://getTile/");
            sb6.append(this.f32565p);
            sb6.append("?x=");
            sb6.append(i16);
            sb6.append("&y=");
            sb6.append(i17);
            sb6.append("&z=");
            sb6.append(i18);
            byte[] bytes = sb6.toString().getBytes();
            System.arraycopy(bytes, 0, bArr, 0, bytes.length);
            return null;
        }
        Iterator<Map.Entry<String, Integer>> it = this.f32570x.entrySet().iterator();
        int i26 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (it.next().getValue().intValue() > 10) {
                i26++;
            }
            if (i26 > 50) {
                LogUtil.d("\u8d85\u8fc750\u4e2a\u74e6\u7247\u8bf7\u6c42\u5927\u4e8e10\u6b21\uff0c\u91cd\u65b0\u52a0\u8f7dTileOverlay");
                a(true);
                break;
            }
        }
        StringBuilder sb7 = new StringBuilder(128);
        sb7.append("tileOverlay://getTile/");
        sb7.append(this.f32565p);
        sb7.append("?x=");
        sb7.append(i16);
        sb7.append("&y=");
        sb7.append(i17);
        sb7.append("&z=");
        sb7.append(i18);
        byte[] bytes2 = sb7.toString().getBytes();
        System.arraycopy(bytes2, 0, bArr, 0, bytes2.length);
        return null;
    }

    @Override // com.tencent.map.lib.callbacks.TileOverlayCallback
    public void onLoadTileFinish(int i16, int i17, int i18) throws SecurityException {
        rb rbVar = (rb) kc.a(this.f32568s).b(String.format(f32560b, ks.b(this.f32567r.getVersionInfo()), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18)), rb.class);
        if (rbVar != null) {
            rbVar.d();
        }
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Tappable
    public boolean onTap(float f16, float f17) {
        return false;
    }

    @Override // com.tencent.map.lib.callbacks.TileOverlayCallback
    public void onWriteTile(int i16, int i17, int i18, String str, byte[] bArr) {
    }

    public static class a implements jy.b<rb> {
        private a() {
        }

        public /* synthetic */ a(byte b16) {
            this();
        }

        @Override // com.tencent.mapsdk.internal.jy.b
        public final /* synthetic */ boolean a(rb rbVar) throws SecurityException {
            rb rbVar2 = rbVar;
            if (rbVar2 == null) {
                return true;
            }
            rbVar2.f();
            return true;
        }

        /* renamed from: a */
        private static boolean a2(rb rbVar) throws SecurityException {
            if (rbVar == null) {
                return true;
            }
            rbVar.f();
            return true;
        }
    }

    public final void a(boolean z16) {
        BlockingQueue<Runnable> blockingQueue;
        if (this.f32566q == null || this.f32565p < 0) {
            return;
        }
        m();
        this.f32566q.b(this.f32565p);
        if (z16 && (blockingQueue = this.f32572z) != null) {
            blockingQueue.clear();
        }
    }

    private void b(int i16, int i17) {
        int i18;
        re reVar = this.f32566q;
        if (reVar == null || (i18 = this.f32565p) < 0) {
            return;
        }
        reVar.a(i18, i16, i17);
    }

    public final void a(int i16) {
        if (this.f32566q == null || this.f32565p < 0) {
            return;
        }
        if (i16 < 0) {
            i16 = 0;
        }
        this.f32566q.a(this.f32565p, b(i16));
    }

    public final void a(int i16, int i17) {
        int i18;
        re reVar = this.f32566q;
        if (reVar == null || (i18 = this.f32565p) < 0) {
            return;
        }
        reVar.b(i18, i16, i17);
    }

    private void a(String str) {
        if (this.f32567r == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f32567r.diskCacheDir(str);
        this.f32568s = f();
    }

    private byte[] a(int i16, int i17, int i18) {
        TileOverlayOptions tileOverlayOptions = this.f32567r;
        if (tileOverlayOptions != null && tileOverlayOptions.getTileProvider() != null && i18 >= 0) {
            String str = String.format(f32560b, ks.b(this.f32567r.getVersionInfo()), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
            Tile tile = this.f32567r.getTileProvider().getTile(i16, i17, i18);
            if (tile != null && tile != Tile.EMPTY_TILE) {
                byte[] bArr = tile.mData;
                if (bArr != null && bArr.length > 0) {
                    lb.b(kx.f31640c, "cacheId", (Object) str, this.f32569t);
                    a(str, bArr);
                }
                return bArr;
            }
            LogUtil.d(kx.f31640c, "Provider\u6ca1\u6709\u74e6\u7247\u6570\u636e\uff0c\u8fd4\u56de\u7a7a\u74e6\u5757");
            byte[] bArrA = hl.a();
            a(str, bArrA);
            return bArrA;
        }
        LogUtil.d(kx.f31640c, "\u65e0\u6548\u5750\u6807\uff0c\u8fd4\u56de\u7a7a\u74e6\u5757");
        return hl.a();
    }

    public final void a(String str, byte[] bArr) {
        rb rbVar = new rb(bArr);
        jy<rb> jyVar = this.f32568s;
        if (jyVar != null) {
            kf kfVarA = kc.a(jyVar);
            if (kfVarA != null) {
                kfVarA.b(str, (String) rbVar);
            } else {
                this.f32568s.a(str, (String) rbVar);
            }
        }
    }
}
