package sh0;

import ah0.z;
import android.content.Context;
import android.os.SystemClock;
import com.tencent.mm.live.core.core.trtc.sdkadapter.feature.WeixinAudioJitterBufferControllerFactory;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLivePlayConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import nt0.kc;
import wq4.b02;
import wq4.jp1;
import wq4.rz3;
import xh0.d0;

/* loaded from: classes3.dex */
public final class u {

    /* renamed from: a */
    public xh0.w f356126a;

    /* renamed from: b */
    public vh0.g f356127b;

    /* renamed from: c */
    public long f356128c;

    /* renamed from: d */
    public int f356129d;

    /* renamed from: e */
    public int f356130e;

    /* renamed from: f */
    public int f356131f;

    /* renamed from: g */
    public final ArrayList f356132g;

    /* renamed from: h */
    public long f356133h;

    /* renamed from: i */
    public long f356134i;

    /* renamed from: j */
    public long f356135j;

    /* renamed from: k */
    public final int f356136k;

    /* renamed from: l */
    public int f356137l;

    /* renamed from: m */
    public TXLivePlayConfig f356138m;

    /* renamed from: n */
    public int f356139n;

    /* renamed from: o */
    public int f356140o;

    /* renamed from: p */
    public ni0.c f356141p;

    /* renamed from: q */
    public int f356142q;

    /* renamed from: r */
    public int f356143r;

    /* renamed from: s */
    public int f356144s;

    /* renamed from: t */
    public ni0.g f356145t;

    /* renamed from: u */
    public long f356146u;

    /* renamed from: v */
    public String f356147v;

    /* renamed from: w */
    public jp1 f356148w;

    /* renamed from: x */
    public long f356149x;

    /* renamed from: y */
    public long f356150y;

    public u() {
        a[] aVarArr = a.f356094d;
        this.f356130e = 0;
        this.f356131f = 0;
        this.f356132g = new ArrayList(100);
        this.f356135j = 5 * 10000;
        this.f356136k = 3;
        this.f356147v = "";
    }

    public static /* synthetic */ boolean k(u uVar, int i16, String str, boolean z16, b02 b02Var, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            str = null;
        }
        if ((i17 & 4) != 0) {
            z16 = false;
        }
        return uVar.j(i16, str, z16, b02Var);
    }

    public static final void l(u uVar, rz3 rz3Var, String str, String str2, b02 b02Var) {
        xh0.w wVar = uVar.f356126a;
        if (wVar != null) {
            xh0.w.s(wVar, false, false, false, 6, null);
        }
        xh0.w wVar2 = uVar.f356126a;
        if (wVar2 != null) {
            xh0.w.A(wVar2, str, 1, rz3Var, b02Var, false, 16, null);
        }
        StringBuilder sb6 = new StringBuilder("switchCdnStream ");
        sb6.append(str2);
        sb6.append(" startPlay done, liveId:");
        vh0.g gVar = uVar.f356127b;
        sb6.append(gVar != null ? Long.valueOf(gVar.f381682b) : null);
        sb6.append(',');
        sb6.append(uVar.f356126a);
        sb6.append(", url:");
        sb6.append(str);
        m2.j("MicroMsg.LiveCdnPlayerManager", sb6.toString(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m(sh0.u r7, wq4.rz3 r8, java.lang.String r9, java.lang.String r10, wq4.b02 r11) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sh0.u.m(sh0.u, wq4.rz3, java.lang.String, java.lang.String, wq4.b02):void");
    }

    public static /* synthetic */ void p(u uVar, int i16, String str, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            str = uVar.b();
        }
        uVar.o(i16, str);
    }

    public final void a(b02 b02Var) {
        String str;
        vh0.r rVarG;
        vh0.g gVar = this.f356127b;
        if (gVar == null || (rVarG = gVar.g(this.f356130e)) == null || (str = rVarG.f381742a) == null) {
            str = "";
        }
        xh0.w wVar = this.f356126a;
        if (wVar != null) {
            xh0.w.s(wVar, false, false, false, 6, null);
        }
        xh0.w wVar2 = this.f356126a;
        if (wVar2 != null) {
            vh0.g gVar2 = this.f356127b;
            xh0.w.A(wVar2, str, 1, gVar2 != null ? gVar2.f381695o : null, b02Var, false, 16, null);
        }
        StringBuilder sb6 = new StringBuilder("switchCdnStream startPlay done, liveId:");
        vh0.g gVar3 = this.f356127b;
        sb6.append(gVar3 != null ? Long.valueOf(gVar3.f381682b) : null);
        sb6.append(',');
        sb6.append(this.f356126a);
        sb6.append(", url:");
        sb6.append(str);
        m2.j("MicroMsg.LiveCdnPlayerManager", sb6.toString(), null);
    }

    public final String b() {
        String strE;
        vh0.g gVar = this.f356127b;
        return (gVar == null || (strE = gVar.e(this.f356130e)) == null) ? "" : strE;
    }

    public final boolean c(int i16, vh0.r liveUrlInfo, int i17, b02 b02Var) {
        vh0.r rVar;
        String str;
        int i18;
        String str2;
        Object next;
        kotlin.jvm.internal.o.g(liveUrlInfo, "liveUrlInfo");
        vh0.g gVar = this.f356127b;
        if (gVar != null) {
            Collection collectionValues = gVar.f381691k.values();
            kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
            Iterator it = collectionValues.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((vh0.r) next).f381743b == liveUrlInfo.f381743b) {
                    break;
                }
            }
            rVar = (vh0.r) next;
        } else {
            rVar = null;
        }
        m2.j("MicroMsg.LiveCdnPlayerManager", "customerSwitchCdnStream liveUrlInfo:" + liveUrlInfo + ",mainUrlBlock: " + i17 + ", customerLiveInfo:" + rVar, null);
        if (rVar == null || (str = rVar.f381742a) == null) {
            str = "";
        }
        if (i17 == 1 && rVar != null && (str2 = rVar.f381745d) != null) {
            str = str2;
        }
        k(this, i16, null, false, b02Var, 6, null);
        if (!(str.length() > 0) || (i18 = liveUrlInfo.f381743b) <= 0) {
            return false;
        }
        vh0.g gVar2 = this.f356127b;
        if (gVar2 != null) {
            gVar2.f381690j = i18;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String d() {
        /*
            r6 = this;
            vh0.g r0 = r6.f356127b
            r1 = 0
            if (r0 == 0) goto Lc
            int r2 = r6.f356130e
            java.lang.String r0 = r0.c(r2)
            goto Ld
        Lc:
            r0 = r1
        Ld:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "getBackupUrl lastCdnQuality: "
            r2.<init>(r3)
            int r3 = r6.f356130e
            r2.append(r3)
            java.lang.String r3 = " backUrl: "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "MicroMsg.LiveCdnPlayerManager"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r2, r1)
            if (r0 == 0) goto L3b
            int r2 = r0.length()
            if (r2 <= 0) goto L34
            r2 = 1
            goto L35
        L34:
            r2 = 0
        L35:
            if (r2 == 0) goto L38
            goto L39
        L38:
            r0 = r1
        L39:
            if (r0 != 0) goto L6d
        L3b:
            vh0.g r0 = r6.f356127b
            if (r0 == 0) goto L63
            int r0 = r0.f381689i
            int r2 = r6.f356130e
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            int r5 = r6.f356129d
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r4, r5}
            java.lang.String r4 = "play fail! try backup url, quality change: %d --> %d, switchCnt:%d"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r2)
            vh0.g r2 = r6.f356127b
            if (r2 == 0) goto L63
            java.lang.String r0 = r2.e(r0)
            goto L64
        L63:
            r0 = r1
        L64:
            if (r0 != 0) goto L6d
            java.lang.String r0 = "play fail! backup is null"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r1)
            java.lang.String r0 = ""
        L6d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: sh0.u.d():java.lang.String");
    }

    public final b02 e() {
        b02 b02Var = new b02();
        b02Var.set(0, this.f356147v);
        String string = b02Var.getString(0);
        if (string == null || string.length() == 0) {
            z.a(np2.b.f313277b, "LiveCdnPlayCommentSceneIsEmpty", false, ah0.w.f3299f, null, false, false, null, 120, null);
        }
        b02Var.set(1, "LiveCdn_" + kc.c());
        b02Var.set(3, Long.valueOf(this.f356146u));
        vh0.g gVar = this.f356127b;
        b02Var.set(4, Long.valueOf(gVar != null ? gVar.f381682b : 0L));
        b02Var.set(5, 0);
        return b02Var;
    }

    public final boolean f() {
        xh0.w wVar = this.f356126a;
        if (wVar != null) {
            return ((xh0.t) wVar).u();
        }
        return false;
    }

    public final void g(boolean z16) {
        m2.j("MicroMsg.LiveCdnPlayerManager", "pausePlay isInitiative: " + z16, null);
        xh0.w wVar = this.f356126a;
        if (wVar != null) {
            ((xh0.t) wVar).v(z16);
        }
    }

    public final void h(String commentScene) {
        kotlin.jvm.internal.o.g(commentScene, "commentScene");
        m2.j("MicroMsg.LiveCdnPlayerManager", "setCommentSceneStr: commentScene=" + commentScene + ", oldCommentScene=" + this.f356147v, null);
        this.f356147v = commentScene;
    }

    public final void i(boolean z16) {
        long j16;
        long j17;
        d0 d0VarK;
        long j18;
        d0 d0VarK2;
        d0 d0VarK3;
        long j19;
        StringBuilder sb6 = new StringBuilder("stopPlay liveId:");
        vh0.g gVar = this.f356127b;
        sb6.append(gVar != null ? Long.valueOf(gVar.f381682b) : null);
        sb6.append(",player:");
        sb6.append(this.f356126a);
        sb6.append(',');
        m2.j("MicroMsg.LiveCdnPlayerManager", sb6.toString(), null);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        xh0.w wVar = this.f356126a;
        if (wVar != null) {
            xh0.w.s(wVar, z16, false, false, 6, null);
        }
        xh0.w wVar2 = this.f356126a;
        if (wVar2 != null) {
            ((xh0.t) wVar2).E(null);
        }
        xh0.w wVar3 = this.f356126a;
        if (wVar3 != null) {
            ((xh0.t) wVar3).x();
        }
        xh0.w wVar4 = this.f356126a;
        if (wVar4 != null) {
            d0 d0VarK4 = ((xh0.t) wVar4).k();
            if (d0VarK4 != null) {
                long j26 = d0VarK4.f423619o;
                long j27 = d0VarK4.f423615h;
                j16 = j26 - j27;
                if (d0VarK4.f423612e) {
                    j16 = d0VarK4.f423620p - j27;
                }
            } else {
                j16 = 0;
            }
            this.f356149x = j16;
            xh0.w wVar5 = this.f356126a;
            if (wVar5 == null || (d0VarK3 = ((xh0.t) wVar5).k()) == null) {
                j17 = 0;
            } else {
                long jElapsedRealtime = d0VarK3.f423616i;
                if (jElapsedRealtime == 0) {
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    j19 = d0VarK3.f423620p;
                } else {
                    j19 = d0VarK3.f423620p;
                }
                j17 = jElapsedRealtime - j19;
            }
            this.f356150y = j17;
            StringBuilder sb7 = new StringBuilder("stopPlay save temp data firstFrameRenderTimeCostMs=");
            long j28 = this.f356149x;
            if (j28 <= 0) {
                xh0.w wVar6 = this.f356126a;
                if (wVar6 == null || (d0VarK2 = ((xh0.t) wVar6).k()) == null) {
                    j28 = 0;
                } else {
                    long j29 = d0VarK2.f423619o;
                    long j36 = d0VarK2.f423615h;
                    j28 = j29 - j36;
                    if (d0VarK2.f423612e) {
                        j28 = d0VarK2.f423620p - j36;
                    }
                }
            }
            sb7.append(j28);
            sb7.append(" playTimeMs=");
            long j37 = this.f356150y;
            if (j37 <= 0) {
                xh0.w wVar7 = this.f356126a;
                if (wVar7 == null || (d0VarK = ((xh0.t) wVar7).k()) == null) {
                    j37 = 0;
                } else {
                    long jElapsedRealtime2 = d0VarK.f423616i;
                    if (jElapsedRealtime2 == 0) {
                        jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        j18 = d0VarK.f423620p;
                    } else {
                        j18 = d0VarK.f423620p;
                    }
                    j37 = jElapsedRealtime2 - j18;
                }
            }
            sb7.append(j37);
            m2.j("MicroMsg.LiveCdnPlayerManager", sb7.toString(), null);
        }
        this.f356126a = null;
        this.f356128c = 0L;
        this.f356129d = 0;
        this.f356132g.clear();
        this.f356133h = 0L;
        this.f356134i = 0L;
        this.f356135j = 5 * 10000;
        this.f356144s = 0;
        ni0.g gVar2 = this.f356145t;
        if (gVar2 != null) {
            gVar2.c();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:207:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x031b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean j(int r23, java.lang.String r24, boolean r25, wq4.b02 r26) {
        /*
            Method dump skipped, instructions count: 944
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sh0.u.j(int, java.lang.String, boolean, wq4.b02):boolean");
    }

    public final void n(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        m2.j("MicroMsg.LiveCdnPlayerManager", "tryPlayBackupUrl: ".concat(url), null);
        k(this, this.f356130e, url, false, e(), 4, null);
        this.f356129d++;
        this.f356137l++;
    }

    public final void o(int i16, String url) {
        kotlin.jvm.internal.o.g(url, "url");
        if (url.length() == 0) {
            m2.s("MicroMsg.LiveCdnPlayerManager", "tryRestartPlay fail: url is nullornil", null);
            return;
        }
        xh0.w wVar = this.f356126a;
        if (wVar != null) {
            xh0.w.s(wVar, false, false, false, 6, null);
        }
        xh0.w wVar2 = this.f356126a;
        if (wVar2 != null) {
            vh0.g gVar = this.f356127b;
            ((xh0.t) wVar2).M(url, i16, gVar != null ? gVar.f381695o : null, e(), true);
        }
        StringBuilder sb6 = new StringBuilder("tryRestartPlay liveId:");
        vh0.g gVar2 = this.f356127b;
        sb6.append(gVar2 != null ? Long.valueOf(gVar2.f381682b) : null);
        sb6.append(", player:");
        sb6.append(this.f356126a);
        sb6.append(", lastCdnQuality:");
        sb6.append(this.f356130e);
        sb6.append(", url:");
        sb6.append(url);
        m2.j("MicroMsg.LiveCdnPlayerManager", sb6.toString(), null);
    }

    public final void q(vh0.g gVar, boolean z16, TXLivePlayConfig config, b02 reportInfo) {
        int i16;
        int i17;
        kotlin.jvm.internal.o.g(config, "config");
        kotlin.jvm.internal.o.g(reportInfo, "reportInfo");
        if (gVar == null) {
            m2.j("MicroMsg.LiveCdnPlayerManager", "updateLiveRoomInfo fail liveRoomInfo is null!", null);
            return;
        }
        if (!gVar.b() || z16) {
            m2.j("MicroMsg.LiveCdnPlayerManager", "updateLiveRoomInfo isChargeLive:" + z16 + ", cdnCustomerSwitchCfg:" + gVar.f381690j + " invalid", null);
            gVar.f381690j = -1;
            i16 = gVar.f381688h;
        } else {
            i16 = gVar.i(gVar.f381690j);
            m2.j("MicroMsg.LiveCdnPlayerManager", "updateLiveRoomInfo isChargeLive:" + z16 + ", use cdnCustomerSwitchCfg:" + gVar.f381690j + ",index:" + i16, null);
        }
        this.f356140o = gVar.f381689i;
        int size = gVar.f381691k.size();
        m2.j("MicroMsg.LiveCdnPlayerManager", "updateLiveRoomInfo ,newCdnQuality:" + i16 + ", cdnUrlSize:" + size + " lastCdnQuality: " + this.f356130e + " cdnH265BackCfg: " + this.f356140o, null);
        if (i16 >= size) {
            return;
        }
        int i18 = this.f356130e;
        if (i18 != 0 && (i17 = this.f356140o) != 0 && i17 == i18) {
            m2.j("MicroMsg.LiveCdnPlayerManager", "updateLiveRoomInfo last had retry 265 backout ,still use newCdnQuality:" + i17 + ", cdnUrlSize:" + size + '!', null);
            i16 = i17;
        }
        String strE = gVar.e(i16);
        if (strE == null || strE.length() == 0) {
            m2.s("MicroMsg.LiveCdnPlayerManager", "updateLiveRoomInfo fail: newSwitchUrl is nullornil", null);
            return;
        }
        vh0.g gVar2 = this.f356127b;
        if (gVar2 != null) {
            gVar2.e(this.f356130e);
        }
        gVar.f381697q = this.f356142q;
        gVar.f381698r = this.f356143r;
        this.f356127b = gVar;
        this.f356130e = i16;
        k(this, i16, null, false, reportInfo, 6, null);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (this.f356138m == null) {
            m2.j("MicroMsg.LiveCdnPlayerManager", "updateLiveRoomInfo: mPlayConfig is null, use config:" + config, null);
            this.f356138m = config;
        }
        r();
        s();
        if (wh0.p.W == null) {
            wh0.p.W = new wh0.p();
        }
        kotlin.jvm.internal.o.d(wh0.p.W);
        if (wh0.p.X) {
            if (wh0.p.W == null) {
                wh0.p.W = new wh0.p();
            }
            wh0.p pVar = wh0.p.W;
            kotlin.jvm.internal.o.d(pVar);
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            rz3 rz3Var = gVar.f381695o;
            int i19 = rz3Var != null ? rz3Var.D : 0;
            int i26 = rz3Var != null ? rz3Var.E : 0;
            int i27 = rz3Var != null ? rz3Var.F : 0;
            int i28 = rz3Var != null ? rz3Var.G : 0;
            int i29 = rz3Var != null ? rz3Var.H : 0;
            int i36 = rz3Var != null ? rz3Var.I : 0;
            int i37 = rz3Var != null ? rz3Var.f409423J : 0;
            String str2 = rz3Var != null ? rz3Var.K : null;
            String str3 = str2 == null ? "" : str2;
            String str4 = rz3Var != null ? rz3Var.L : null;
            String str5 = str4 == null ? "" : str4;
            String str6 = rz3Var != null ? rz3Var.M : null;
            String str7 = str6 == null ? "" : str6;
            int i38 = rz3Var != null ? rz3Var.P : 0;
            String str8 = rz3Var != null ? rz3Var.C1 : null;
            pVar.i(context, 1, i19, i26, i27, i28, i29, i36, i37, str3, str5, str7, i38, str8 == null ? "" : str8);
        }
    }

    public final void r() {
        rz3 rz3Var;
        rz3 rz3Var2;
        rz3 rz3Var3;
        rz3 rz3Var4;
        vh0.g gVar = this.f356127b;
        int i16 = 0;
        int i17 = (gVar == null || (rz3Var4 = gVar.f381695o) == null) ? 0 : rz3Var4.Z;
        if (gVar != null && (rz3Var3 = gVar.f381695o) != null) {
            i16 = rz3Var3.f409435p0;
        }
        float f16 = 0.0f;
        float f17 = ((gVar == null || (rz3Var2 = gVar.f381695o) == null) ? 0.0f : rz3Var2.f409452x0) / 100.0f;
        if (gVar != null && (rz3Var = gVar.f381695o) != null) {
            f16 = rz3Var.f409455y0;
        }
        float f18 = f16 / 100.0f;
        if (WeixinAudioJitterBufferControllerFactory.f64566b == null) {
            WeixinAudioJitterBufferControllerFactory.f64566b = new WeixinAudioJitterBufferControllerFactory();
        }
        WeixinAudioJitterBufferControllerFactory weixinAudioJitterBufferControllerFactory = WeixinAudioJitterBufferControllerFactory.f64566b;
        weixinAudioJitterBufferControllerFactory.b(1);
        m2.j("WaveJBM:", "After JoinLive updatePlayerAudioJitterBufferConfig, waveJbmFlag:" + i17 + ", waveJbmMode:" + i16 + ", waveJbmMinSpeed:" + f17 + ", waveJbmMaxSpeed:" + f18 + ", waveJbmFactoryInstance:" + weixinAudioJitterBufferControllerFactory, null);
        xh0.w wVar = this.f356126a;
        if (wVar != null) {
            ((xh0.t) wVar).P(i17, i16, f17, f18);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void s() {
        /*
            Method dump skipped, instructions count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sh0.u.s():void");
    }
}
