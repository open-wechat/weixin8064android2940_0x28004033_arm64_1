package na0;

import android.content.Context;
import bv4.n0;
import com.tencent.mapsdk.internal.kx;
import com.tencent.mm.app.c5;
import com.tencent.mm.app.e5;
import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.p2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.xlog.app.XLogSetup;
import com.tencent.thumbplayer.api.TPPlayerMgr;
import com.tencent.thumbplayer.api.capability.TPCapability;
import com.tencent.thumbplayer.api.capability.TPHDRVersionRange;
import com.tencent.thumbplayer.core.downloadproxy.jni.TPDownloadProxyNative;
import com.tencent.thumbplayer.datatransport.config.TPProxyConfig;
import com.tencent.thumbplayer.datatransport.config.TPProxyServiceConfig;
import dz0.w6;
import iw1.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import rg0.j1;

@cv4.b
/* loaded from: classes14.dex */
public final class z extends bv4.w implements oa0.s, e5 {

    /* renamed from: d */
    public p2 f309518d;

    /* renamed from: e */
    public int f309519e;

    /* renamed from: h */
    public volatile xu4.a0 f309522h;

    /* renamed from: m */
    public jt0.b f309524m;

    /* renamed from: n */
    public Boolean f309525n;

    /* renamed from: f */
    public final oh5.g f309520f = oh5.h.a(v.f309514d);

    /* renamed from: g */
    public final oh5.g f309521g = oh5.h.a(x.f309516d);

    /* renamed from: i */
    public final byte[] f309523i = new byte[0];

    public static final boolean aa(z zVar, int i16) {
        zVar.getClass();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return i16 == 0 && zVar.f309518d != null;
    }

    @Override // com.tencent.mm.app.e5
    public void S0(String str) {
        if (TPDownloadProxyNative.getInstance().isReadyForWork()) {
            try {
                TPDownloadProxyNative.getInstance().pushEvent(13);
            } catch (Throwable th6) {
                m2.e("MicroMsg.ThumbPlayerService", "pushEvent failed, error: " + th6, null);
            }
        }
    }

    @Override // com.tencent.mm.app.e5
    public void d6(String str) {
        if (TPDownloadProxyNative.getInstance().isReadyForWork()) {
            try {
                TPDownloadProxyNative.getInstance().pushEvent(14);
            } catch (Throwable th6) {
                m2.e("MicroMsg.ThumbPlayerService", "pushEvent failed, error: " + th6, null);
            }
        }
    }

    public final void da() {
        if (this.f309522h == null && j1.a()) {
            synchronized (this.f309523i) {
                m2.j("MicroMsg.ThumbPlayerService", "checkResetDb  need reset DB now " + Thread.currentThread().getName() + ' ' + Thread.currentThread().getId() + ' ' + hashCode(), null);
                if (this.f309522h == null) {
                    sa();
                    m2.j("MicroMsg.ThumbPlayerService", "resetDB done", null);
                }
            }
        }
    }

    public i63.a fa(j63.p onePlayContext, o63.b mediaSource, String originMediaId, String playMediaId) {
        kotlin.jvm.internal.o.g(onePlayContext, "onePlayContext");
        kotlin.jvm.internal.o.g(mediaSource, "mediaSource");
        kotlin.jvm.internal.o.g(originMediaId, "originMediaId");
        kotlin.jvm.internal.o.g(playMediaId, "playMediaId");
        return new i63.b(onePlayContext, mediaSource, originMediaId, playMediaId);
    }

    public final s64.r ga() {
        return (s64.r) ((oh5.n) this.f309520f).getValue();
    }

    public boolean ma() {
        if (this.f309525n == null) {
            this.f309525n = Boolean.valueOf(((oy1.e) ((e0) n0.c(e0.class))).sa(iw1.d0.clicfg_open_tp_play_flag, 1) == 1);
        }
        Boolean bool = this.f309525n;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        da();
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(iw1.d0.clicfg_xlog_open_multi, 0);
        this.f309519e = iSa;
        if (iSa == 0 && this.f309518d == null) {
            p2 p2VarL = m2.l(2, 0, XLogSetup.cachePath, XLogSetup.logPath, kx.f31648k, 0);
            kotlin.jvm.internal.o.f(p2VarL, "openLogInstance(...)");
            this.f309518d = p2VarL;
        }
        TPPlayerMgr.setOnLogListener(new w(this));
        long jT = j1.u().d().t(y2.USERINFO_TP_PLAYER_LOCAL_SERVER_BUFFER_SIZE_LONG_SYNC, -1L);
        long jT2 = j1.u().d().t(y2.USERINFO_TP_PLAYER_LOCAL_SERVER_SEND_SOCKET_BUFFER_SIZE_LONG_SYNC, -1L);
        TPProxyServiceConfig tPProxyServiceConfig = new TPProxyServiceConfig();
        tPProxyServiceConfig.serviceType = 100;
        ((w6) ((f5) n0.c(f5.class))).getClass();
        tPProxyServiceConfig.dataDir = j9.f96804e;
        JSONObject jSONObject = new JSONObject();
        if (jT > 0) {
            jSONObject.put("key_localserver_buffer_size", jT);
        }
        if (jT2 > 0) {
            jSONObject.put("key_localserver_send_socket_buffer_size", jT2);
        }
        tPProxyServiceConfig.initConfig = jSONObject.toString();
        TPProxyConfig.setProxyConfig(tPProxyServiceConfig);
        TPPlayerMgr.initSdk(a3.f181960a, "60303", 1);
        TPPlayerMgr.setProxyEnable(true);
        TPPlayerMgr.setProxyServiceType(100);
        boolean z16 = ((oy1.e) ((e0) n0.c(e0.class))).sa(iw1.d0.clicfg_finder_is_enable_mediacodec_stuck_check, 1) == 1;
        boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(iw1.d0.clicfg_enable_tp_local_server_checker, false);
        m2.j("MicroMsg.ThumbPlayerService", " enableLocalServerCheck: " + zNa + " mediaCodecStuckCheck: " + z16 + " localserver_buffer_size:" + jT + " localserver_send_socket_buffer_size:" + jT2, null);
        if (zNa) {
            TPPlayerMgr.setHost(new JSONObject().put("EnableCheckLocalServer", true).toString());
        }
        c5.b().a(this);
        TPCapability.addHDRWhiteList(4, new TPHDRVersionRange(9999999, 0, 99, 0));
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        s64.r rVarGa = ga();
        rVarGa.getClass();
        m2.j("MicroMsg.TP.CdnTaskController", "release cdn task controller", null);
        rVarGa.f352325c.clear();
        rVarGa.f352326d.clear();
        rVarGa.f352323a.clear();
        rVarGa.f352324b.clear();
        rVarGa.f352327e.clear();
        ((wv.a) ((xv.w) n0.c(xv.w.class))).sa(null);
        ((wv.a) ((xv.w) n0.c(xv.w.class))).ya(null);
        p63.h hVar = (p63.h) ((oh5.n) this.f309521g).getValue();
        hVar.getClass();
        m2.j("MMMarsTaskDistributor", "release", null);
        StringBuilder sb6 = new StringBuilder("cancelAllTask downloadTaskListSize:");
        CopyOnWriteArrayList copyOnWriteArrayList = hVar.f325293c;
        sb6.append(copyOnWriteArrayList.size());
        sb6.append(" downloadTaskList:");
        ArrayList arrayList = new ArrayList(ph5.d0.q(copyOnWriteArrayList, 10));
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            arrayList.add("taskId:" + ((q63.d) it.next()));
        }
        sb6.append(arrayList);
        sb6.append(" preloadTaskListSize:");
        CopyOnWriteArrayList copyOnWriteArrayList2 = hVar.f325292b;
        sb6.append(copyOnWriteArrayList2.size());
        sb6.append(" preloadTaskList:");
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(copyOnWriteArrayList2, 10));
        Iterator it5 = copyOnWriteArrayList2.iterator();
        while (it5.hasNext()) {
            s.e.a(it5.next());
            arrayList2.add("taskId:null");
        }
        sb6.append(arrayList2);
        m2.j("MMMarsTaskDistributor", sb6.toString(), null);
        Iterator it6 = copyOnWriteArrayList.iterator();
        while (it6.hasNext()) {
            q63.d dVar = (q63.d) it6.next();
            kotlin.jvm.internal.o.d(dVar);
            hVar.b(dVar);
        }
        Iterator it7 = copyOnWriteArrayList2.iterator();
        if (it7.hasNext()) {
            s.e.a(it7.next());
            kotlin.jvm.internal.o.d(null);
            throw null;
        }
        p63.d dVar2 = hVar.f325291a;
        if (dVar2 != null) {
            com.tencent.mm.plugin.appbrand.video.player.thumb.a0 a0Var = (com.tencent.mm.plugin.appbrand.video.player.thumb.a0) dVar2;
            a0Var.f85613e = null;
            a0Var.f85612d = null;
        } else {
            ((wv.a) ((xv.w) n0.c(xv.w.class))).ga(null);
            ((wv.a) ((xv.w) n0.c(xv.w.class))).ma(null);
        }
        if (this.f309522h != null) {
            xu4.a0 a0Var2 = this.f309522h;
            if (a0Var2 != null) {
                a0Var2.o();
            }
            this.f309522h = null;
        }
        c5.b().d(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x00b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void sa() {
        /*
            r8 = this;
            xu4.a0 r0 = r8.f309522h
            if (r0 != 0) goto Lf6
            xu4.a0 r0 = new xu4.a0
            r0.<init>()
            r8.f309522h = r0
            rg0.b0 r0 = rg0.j1.u()
            java.lang.String r0 = r0.h()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "MMPlayerMediaInfo.db"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r2 = 1926226259(0x72cfe153, float:8.234982E30)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            na0.y r3 = na0.y.f309517a
            r1.put(r2, r3)
            xu4.a0 r2 = r8.f309522h
            kotlin.jvm.internal.o.d(r2)
            r3 = 1
            boolean r2 = r2.x(r0, r1, r3, r3)
            if (r2 != 0) goto Lf6
            java.lang.String r2 = "-wal"
            xu4.a0 r4 = new xu4.a0
            r4.<init>()
            kotlin.Result$Companion r5 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> Le8
            boolean r5 = r4.x(r0, r1, r3, r3)     // Catch: java.lang.Throwable -> L57
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)     // Catch: java.lang.Throwable -> L57
            java.lang.Object r5 = kotlin.Result.m311constructorimpl(r5)     // Catch: java.lang.Throwable -> L57
            goto L62
        L57:
            r5 = move-exception
            kotlin.Result$Companion r6 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> Le8
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)     // Catch: java.lang.Throwable -> Le8
            java.lang.Object r5 = kotlin.Result.m311constructorimpl(r5)     // Catch: java.lang.Throwable -> Le8
        L62:
            java.lang.Boolean r6 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> Le8
            boolean r7 = kotlin.Result.m317isFailureimpl(r5)     // Catch: java.lang.Throwable -> Le8
            if (r7 == 0) goto L6b
            r5 = r6
        L6b:
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch: java.lang.Throwable -> Le8
            boolean r5 = r5.booleanValue()     // Catch: java.lang.Throwable -> Le8
            if (r5 != 0) goto Le2
            java.lang.String r2 = r0.concat(r2)     // Catch: java.lang.Throwable -> Le8
            boolean r2 = com.tencent.mm.vfs.w6.h(r2)     // Catch: java.lang.Throwable -> Le8
            xu4.a0 r5 = new xu4.a0     // Catch: java.lang.Throwable -> Le8
            r5.<init>()     // Catch: java.lang.Throwable -> Le8
            if (r2 == 0) goto Lae
            boolean r2 = r5.x(r0, r1, r3, r3)     // Catch: java.lang.Throwable -> L8f
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Throwable -> L8f
            java.lang.Object r2 = kotlin.Result.m311constructorimpl(r2)     // Catch: java.lang.Throwable -> L8f
            goto L9a
        L8f:
            r2 = move-exception
            kotlin.Result$Companion r4 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> Le0
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r2)     // Catch: java.lang.Throwable -> Le0
            java.lang.Object r2 = kotlin.Result.m311constructorimpl(r2)     // Catch: java.lang.Throwable -> Le0
        L9a:
            java.lang.Boolean r4 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> Le0
            boolean r6 = kotlin.Result.m317isFailureimpl(r2)     // Catch: java.lang.Throwable -> Le0
            if (r6 == 0) goto La3
            r2 = r4
        La3:
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Throwable -> Le0
            boolean r2 = r2.booleanValue()     // Catch: java.lang.Throwable -> Le0
            if (r2 != 0) goto Lac
            goto Lae
        Lac:
            r4 = r5
            goto Le2
        Lae:
            boolean r2 = com.tencent.mm.vfs.w6.h(r0)     // Catch: java.lang.Throwable -> Le0
            xu4.a0 r4 = new xu4.a0     // Catch: java.lang.Throwable -> Le0
            r4.<init>()     // Catch: java.lang.Throwable -> Le0
            if (r2 == 0) goto Le2
            boolean r0 = r4.x(r0, r1, r3, r3)     // Catch: java.lang.Throwable -> Lc6
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> Lc6
            java.lang.Object r0 = kotlin.Result.m311constructorimpl(r0)     // Catch: java.lang.Throwable -> Lc6
            goto Ld1
        Lc6:
            r0 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> Le8
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)     // Catch: java.lang.Throwable -> Le8
            java.lang.Object r0 = kotlin.Result.m311constructorimpl(r0)     // Catch: java.lang.Throwable -> Le8
        Ld1:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> Le8
            boolean r2 = kotlin.Result.m317isFailureimpl(r0)     // Catch: java.lang.Throwable -> Le8
            if (r2 == 0) goto Lda
            r0 = r1
        Lda:
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> Le8
            r0.booleanValue()     // Catch: java.lang.Throwable -> Le8
            goto Le2
        Le0:
            r0 = move-exception
            goto Lea
        Le2:
            oh5.f0 r0 = oh5.f0.f319900a     // Catch: java.lang.Throwable -> Le8
            kotlin.Result.m311constructorimpl(r0)     // Catch: java.lang.Throwable -> Le8
            goto Lf4
        Le8:
            r0 = move-exception
            r5 = r4
        Lea:
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m311constructorimpl(r0)
            r4 = r5
        Lf4:
            r8.f309522h = r4
        Lf6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: na0.z.sa():void");
    }
}
