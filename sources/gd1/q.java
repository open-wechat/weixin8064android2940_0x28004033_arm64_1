package gd1;

import android.content.Context;
import android.os.Looper;
import bv4.n0;
import c71.h1;
import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoTextureView;
import com.tencent.mm.plugin.appbrand.jsapi.video.videoview.AbstractVideoView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.thumbplayer.api.ITPPlayer;
import h21.j2;
import h21.k0;
import rd5.t0;

/* loaded from: classes14.dex */
public final class q extends com.tencent.mm.plugin.appbrand.video.player.thumb.k {
    public static final f N = new f(null);
    public static int O;
    public final dd1.b0 L;
    public i0 M;

    public q(Context context, Looper looper, boolean z16, dd1.b0 b0Var, kotlin.jvm.internal.i iVar) {
        super(context, looper, z16, false, ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_wxa_appbrand_enable_set_thumb_player_min_buffer_duration, false));
        this.L = b0Var;
    }

    public static final void T(q qVar, long j16) {
        qVar.getClass();
        m2.j("MicroMsg.SameLayer.BaseMediaPlayer", "notifyOnVideoPreloadedMetaData, preloadSize:%d", Long.valueOf(j16));
        synchronized (qVar) {
            if (qVar.f302953b) {
                return;
            }
            m71.p pVar = qVar.f302961j;
            if (pVar != null) {
                AbstractVideoTextureView abstractVideoTextureView = ((t71.k) pVar).f361976a;
                try {
                    m71.e eVar = abstractVideoTextureView.f78746g;
                    if (qVar != eVar) {
                        abstractVideoTextureView.g("another player on preloaded meta data, return now.[%s, %s]", qVar, eVar);
                    } else {
                        abstractVideoTextureView.e("on preloaded meta preloadedSize:%d", Long.valueOf(j16));
                        t71.z zVar = abstractVideoTextureView.f78751o;
                        if (zVar != null) {
                            AbstractVideoView abstractVideoView = (AbstractVideoView) zVar;
                            abstractVideoView.k("MicroMsg.Video.AbstractVideoView", "on preloaded meta data preloadSize:%d", Long.valueOf(j16));
                            h1 h1Var = abstractVideoView.f78773q;
                            if (h1Var != null) {
                                h1Var.P(abstractVideoView.getSessionId(), j16);
                            }
                        }
                    }
                } catch (Exception e16) {
                    int i16 = AbstractVideoTextureView.Q;
                    abstractVideoTextureView.f(e16, "on preloaded meta error", new Object[0]);
                }
            }
        }
    }

    @Override // m71.a
    public boolean D(int i16, int i17) {
        boolean zD = super.D(i16, i17);
        i0 i0Var = this.M;
        if (i0Var != null) {
            m2.j(i0Var.f237557g, "onError", null);
            y yVar = y.f237591a;
            u cacheInfoHolder = i0Var.f237558h;
            kotlin.jvm.internal.o.g(cacheInfoHolder, "cacheInfoHolder");
            t tVar = cacheInfoHolder.f237587a;
            m2.j("MicroMsg.AppBrand.ThumbCdnCacheManager", "onCacheError, cacheInfo: " + tVar, null);
            r6 r6VarC = yVar.c();
            String strK = e8.k(tVar.f237584b + ".res", false, true);
            z7 z7Var = r6VarC == null ? z7.f199962i : r6VarC.f199852d;
            if (strK != null && !strK.isEmpty()) {
                String str = z7Var.f199965f;
                z7Var = new z7(z7Var.f199963d, z7Var.f199964e, str + '/' + strK, z7Var.f199966g, z7Var.f199967h);
            }
            b3 b3Var = a3.f199467a;
            z2 z2VarO = b3Var.o(z7Var, null);
            m2.j("MicroMsg.AppBrand.ThumbCdnCacheManager", "onCacheError, cacheDeleted: " + (z2VarO.a() && z2VarO.f199952a.e(z2VarO.f199953b)), null);
            r6 r6VarC2 = yVar.c();
            StringBuilder sb6 = new StringBuilder();
            String str2 = tVar.f237584b;
            sb6.append(str2);
            sb6.append(".mark");
            String strK2 = e8.k(sb6.toString(), false, true);
            z7 z7Var2 = r6VarC2 == null ? z7.f199962i : r6VarC2.f199852d;
            if (strK2 != null && !strK2.isEmpty()) {
                String str3 = z7Var2.f199965f;
                z7Var2 = new z7(z7Var2.f199963d, z7Var2.f199964e, str3 + '/' + strK2, z7Var2.f199966g, z7Var2.f199967h);
            }
            z2 z2VarO2 = b3Var.o(z7Var2, null);
            boolean z16 = z2VarO2.a() && z2VarO2.f199952a.e(z2VarO2.f199953b);
            r6 r6VarC3 = yVar.c();
            String strK3 = e8.k(str2 + ".temp.mark", false, true);
            z7 z7Var3 = r6VarC3 == null ? z7.f199962i : r6VarC3.f199852d;
            if (strK3 != null && !strK3.isEmpty()) {
                String str4 = z7Var3.f199965f;
                z7Var3 = new z7(z7Var3.f199963d, z7Var3.f199964e, str4 + '/' + strK3, z7Var3.f199966g, z7Var3.f199967h);
            }
            z2 z2VarO3 = b3Var.o(z7Var3, null);
            m2.j("MicroMsg.AppBrand.ThumbCdnCacheManager", "clearMark, markDeleted: " + z16 + ", tempMarkDeleted: " + (z2VarO3.a() && z2VarO3.f199952a.e(z2VarO3.f199953b)), null);
            cacheInfoHolder.f237587a = t.a(tVar, null, null, null, false, 7, null);
        }
        return zD;
    }

    @Override // com.tencent.mm.plugin.appbrand.video.player.thumb.k
    public String N() {
        if (com.tencent.mm.plugin.appbrand.utils.p.e()) {
            return j2.a(com.tencent.mm.sdk.platformtools.a3.f181960a, k0.a());
        }
        String str = com.tencent.mm.sdk.platformtools.a3.f181961b;
        kotlin.jvm.internal.o.f(str, "getApplicationId(...)");
        return str;
    }

    public final void V(String str, String str2, di5.a aVar) {
        s sVar;
        s sVar2;
        Long l16;
        r rVar = s.f237578e;
        int iN = r4.H("xweb_abtest_command").n("tp_download_strategy_cmd_value", -1);
        rVar.getClass();
        s[] sVarArrValues = s.values();
        int length = sVarArrValues.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                sVar = null;
                break;
            }
            sVar = sVarArrValues[i16];
            if (sVar.f237582d == iN) {
                break;
            } else {
                i16++;
            }
        }
        m2.j("MicroMsg.AppBrandThumbMediaPlayer", "setDataSource, forceDownloadStrategy: " + sVar, null);
        int i17 = sVar != null ? h.f237550a[sVar.ordinal()] : -1;
        if (i17 == 1) {
            com.tencent.mm.plugin.appbrand.video.player.thumb.k.S(this, str, str2, false, 0, 8, null);
            return;
        }
        if (i17 == 2) {
            com.tencent.mm.plugin.appbrand.video.player.thumb.k.S(this, str, str2, true, 0, 8, null);
            return;
        }
        ITPPlayer iTPPlayer = this.f85633s;
        if (i17 == 3) {
            i0 i0Var = new i0(str, str2, new m(this), new n(this));
            synchronized (this) {
                synchronized (this) {
                    i0 i0Var2 = this.M;
                    if (i0Var2 != null) {
                        i0Var2.a();
                    }
                }
                iTPPlayer.enableTPAssetResourceLoader(i0Var);
                R(str, str2, true, 11);
                return;
            }
            this.M = i0Var;
            iTPPlayer.enableTPAssetResourceLoader(i0Var);
            R(str, str2, true, 11);
            return;
        }
        s sVar3 = s.f237580g;
        iw1.e0 e0Var = (iw1.e0) n0.c(iw1.e0.class);
        int iSa = e0Var != null ? ((oy1.e) e0Var).sa(iw1.d0.clicfg_android_wxa_tp_download_strategy, 2) : 2;
        s[] sVarArrValues2 = s.values();
        int length2 = sVarArrValues2.length;
        int i18 = 0;
        while (true) {
            if (i18 >= length2) {
                sVar2 = null;
                break;
            }
            sVar2 = sVarArrValues2[i18];
            if (iSa == sVar2.f237582d) {
                break;
            } else {
                i18++;
            }
        }
        if (sVar2 != null) {
            sVar3 = sVar2;
        }
        m2.j("MicroMsg.AppBrand.TPDownloadStrategy", "get, strategy: " + sVar3, null);
        if (s.f237579f == sVar3) {
            m2.j("MicroMsg.AppBrandThumbMediaPlayer", "setDataSource, path: " + str + ", not proxy", null);
            com.tencent.mm.plugin.appbrand.video.player.thumb.k.S(this, str, str2, false, 0, 8, null);
            return;
        }
        g gVar = (g) aVar.invoke();
        boolean z16 = gVar.f237547a;
        String str3 = gVar.f237548b;
        m2.j("MicroMsg.AppBrandThumbMediaPlayer", "setDataSource, path: " + str + ", isHls: " + z16 + ", realSrc: " + str3, null);
        if (z16) {
            com.tencent.mm.plugin.appbrand.video.player.thumb.k.S(this, str3, str2, false, 0, 8, null);
            return;
        }
        if (!y.f237591a.c().m()) {
            m2.e("MicroMsg.AppBrandThumbMediaPlayer", "setDataSource, cache not touchable", null);
            com.tencent.mm.plugin.appbrand.video.player.thumb.k.S(this, str3, str2, false, 0, 8, null);
            return;
        }
        dd1.b0 b0Var = this.L;
        long jLongValue = (b0Var == null || (l16 = b0Var.f210206c) == null) ? 0L : l16.longValue();
        m2.j("MicroMsg.AppBrandThumbMediaPlayer", "setDataSource, totalContentLengthHint: " + jLongValue, null);
        if (jLongValue > 2.013266E8f) {
            com.tencent.mm.plugin.appbrand.video.player.thumb.k.S(this, str, str2, true, 0, 8, null);
            return;
        }
        int iOrdinal = sVar3.ordinal();
        if (iOrdinal == 1) {
            com.tencent.mm.plugin.appbrand.video.player.thumb.k.S(this, str3, str2, true, 0, 8, null);
            return;
        }
        if (iOrdinal != 2) {
            return;
        }
        if (!wk5.i0.x(str3, "http", false, 2, null)) {
            com.tencent.mm.plugin.appbrand.video.player.thumb.k.S(this, str3, str2, false, 0, 8, null);
            return;
        }
        i0 i0Var3 = new i0(str3, str2, new o(this), new p(this));
        synchronized (this) {
            synchronized (this) {
                i0 i0Var4 = this.M;
                if (i0Var4 != null) {
                    i0Var4.a();
                }
            }
            iTPPlayer.enableTPAssetResourceLoader(i0Var3);
            R(str3, str2, true, 11);
        }
        this.M = i0Var3;
        iTPPlayer.enableTPAssetResourceLoader(i0Var3);
        R(str3, str2, true, 11);
    }

    @Override // com.tencent.mm.plugin.appbrand.video.player.thumb.k, m71.e
    public void m(String path, String str) {
        kotlin.jvm.internal.o.g(path, "path");
        if (this.f85631q) {
            V(path, str, new i(path));
        } else {
            V(path, str, new j(path));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.video.player.thumb.k, m71.e
    public void pause() {
        super.pause();
        synchronized (this) {
            i0 i0Var = this.M;
            if (i0Var != null) {
                i0Var.c();
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.video.player.thumb.k, m71.e
    public void prepareAsync() {
        super.prepareAsync();
        synchronized (this) {
            i0 i0Var = this.M;
            if (i0Var != null) {
                i0Var.b();
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.video.player.thumb.k, m71.e
    public void release() {
        super.release();
        synchronized (this) {
            i0 i0Var = this.M;
            if (i0Var != null) {
                i0Var.a();
            }
        }
        synchronized (N) {
            O--;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.video.player.thumb.k, m71.e
    public void start() {
        super.start();
        synchronized (this) {
            i0 i0Var = this.M;
            if (i0Var != null) {
                i0Var.b();
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.video.player.thumb.k, m71.e
    public void stop() {
        super.stop();
        synchronized (this) {
            i0 i0Var = this.M;
            if (i0Var != null) {
                i0Var.c();
            }
        }
    }

    @Override // m71.e
    public void u(String path, String str, int i16) {
        kotlin.jvm.internal.o.g(path, "path");
        V(path, str, new k(i16, path));
    }

    @Override // m71.a, m71.e
    public void z(String str, String str2, m71.h hVar) {
        ((t0) t0.f344539d).g(new l(this, str, str2, hVar));
    }
}
