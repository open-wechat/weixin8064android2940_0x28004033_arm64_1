package ni0;

import ah0.v;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.l2;
import com.tencent.mm.app.x;
import com.tencent.mm.live.core.core.model.UserVolumeInfo;
import com.tencent.mm.live.core.view.LivePreviewView;
import com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.nk;
import com.tencent.rtmp.ITXLivePlayListener;
import com.tencent.rtmp.TXLivePlayConfig;
import com.tencent.rtmp.ui.TXCloudVideoView;
import com.tencent.tavkit.component.TAVExporter;
import com.tencent.trtc.TRTCCloudDef;
import ei0.v0;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Iterator;
import ki0.c0;
import org.json.JSONException;
import ri0.r1;
import ri0.u1;
import s00.x0;
import sh0.u;
import v52.a5;
import vi0.g0;
import wd2.e4;
import wq4.rz3;
import x52.nl;
import xh0.w;
import xh0.y;

/* loaded from: classes3.dex */
public abstract class s extends v0 implements d, ITXLivePlayListener {
    public final l2 E1;
    public TXCloudVideoView F1;
    public final u G1;
    public int H1;
    public int I1;
    public int J1;
    public int K1;
    public Bundle L1;
    public float M1;
    public boolean N1;
    public boolean O1;
    public boolean P1;
    public final i Q1;
    public int R1;

    public s(boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        super(false, (i16 & 1) != 0 ? false : z16);
        this.G1 = new u();
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_finder_live_seireport_interval, 5);
        if (iSa > 0) {
            this.K = iSa;
        }
        h hVar = new h(this);
        this.E1 = hVar;
        x.INSTANCE.a(hVar);
        if (this instanceof di0.b) {
            if (wh0.p.W == null) {
                wh0.p.W = new wh0.p();
            }
            wh0.p pVar = wh0.p.W;
            kotlin.jvm.internal.o.d(pVar);
            wh0.p.X = false;
            pVar.e();
            m2.j("MicroMsg.MMXp2pWrapper", "xp2p Wrapper disableP2P", null);
        }
        m2.j("MicroMsg.LiveCoreVisitor", "get sei report interval:" + iSa + ", final:" + this.K, null);
        this.Q1 = new i(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void X0(ni0.s r7, boolean r8) {
        /*
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            int r0 = com.tencent.mm.sdk.platformtools.w4.i(r0)
            r1 = -1
            r2 = 15
            r3 = 2
            r4 = 0
            if (r0 != r1) goto L15
            sh0.i r7 = r7.A
            if (r7 == 0) goto L4f
            sh0.i.a(r7, r2, r4, r3, r4)
            goto L4f
        L15:
            r0 = 0
            if (r8 == 0) goto L3c
            sh0.u r8 = r7.G1
            java.lang.String r8 = r8.d()
            sh0.u r1 = r7.G1
            int r5 = r1.f356137l
            r6 = 1
            if (r5 != 0) goto L35
            int r5 = r8.length()
            if (r5 != 0) goto L2d
            r5 = r6
            goto L2e
        L2d:
            r5 = r0
        L2e:
            if (r5 != 0) goto L38
            r1.n(r8)
            r8 = r6
            goto L39
        L35:
            r1.i(r0)
        L38:
            r8 = r0
        L39:
            if (r8 == 0) goto L3c
            r0 = r6
        L3c:
            if (r0 == 0) goto L48
            sh0.i r7 = r7.A
            if (r7 == 0) goto L4f
            r8 = 26
            sh0.i.a(r7, r8, r4, r3, r4)
            goto L4f
        L48:
            sh0.i r7 = r7.A
            if (r7 == 0) goto L4f
            sh0.i.a(r7, r2, r4, r3, r4)
        L4f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ni0.s.X0(ni0.s, boolean):void");
    }

    @Override // ei0.v0
    public void C(sh0.i callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        super.C(callback);
        Drawable drawable = a3.f181960a.getResources().getDrawable(R.raw.mic_user_leave);
        kotlin.jvm.internal.o.f(drawable, "getDrawable(...)");
        I0(v.o(drawable, TAVExporter.VIDEO_EXPORT_WIDTH, 1280, Bitmap.Config.ARGB_8888), 5);
        gi0.c cVar = gi0.b.f247236a;
        cVar.d().getClass();
        cVar.a().getClass();
    }

    @Override // ei0.v0
    public int E(uh0.a params) {
        kotlin.jvm.internal.o.g(params, "params");
        StringBuilder sb6 = new StringBuilder("floatMode isAudioMode:");
        vh0.p pVar = this.D;
        sb6.append(pVar.e());
        sb6.append(" inVideoMic:");
        sb6.append(pVar.f381729c == vh0.j.f381710f);
        sb6.append(" inAudioMic:");
        sb6.append(pVar.f381729c == vh0.j.f381709e);
        sb6.append(" isCdnMode:");
        sb6.append(V0());
        m2.j("MicroMsg.LiveCoreVisitor", sb6.toString(), null);
        if (pVar.f()) {
            return 0;
        }
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        pVar.f381730d = vh0.m.f381720e;
        m2.j("MicroMsg.LiveStatus", "liveStatusModeChange changeToFloatMode", null);
        d1(params.f372960f, jElapsedRealtime, params.f372961g, params.f372962h);
        w wVar = this.G1.f356126a;
        if (wVar != null) {
            ((xh0.t) wVar).a(this.f221494p);
        }
        super.E(params);
        return 0;
    }

    @Override // ei0.v0
    public qi0.n M() {
        return this.f221494p;
    }

    public void N0(int i16, TXCloudVideoView tXCloudVideoView, di5.l lVar) {
        w wVar;
        String str;
        w wVar2;
        u uVar = this.G1;
        vh0.g gVar = uVar.f356127b;
        String strE = gVar != null ? gVar.e(uVar.f356130e) : null;
        StringBuilder sb6 = new StringBuilder("startPlay: liveId=");
        vh0.g gVar2 = uVar.f356127b;
        sb6.append(gVar2 != null ? Long.valueOf(gVar2.f381682b) : null);
        sb6.append(",player=");
        sb6.append(uVar.f356126a);
        sb6.append(", playerView=");
        sb6.append(tXCloudVideoView);
        sb6.append(",url is null:");
        sb6.append(strE == null);
        m2.j("MicroMsg.LiveCdnPlayerManager", sb6.toString(), null);
        if (strE != null && (wVar = uVar.f356126a) != null) {
            if (tXCloudVideoView != null && !kotlin.jvm.internal.o.b(((xh0.t) wVar).l(), tXCloudVideoView) && (wVar2 = uVar.f356126a) != null) {
                w.L(wVar2, tXCloudVideoView, null, 2, null);
            }
            w wVar3 = uVar.f356126a;
            if ((wVar3 == null || ((xh0.t) wVar3).u()) ? false : true) {
                StringBuilder sb7 = new StringBuilder("startPlay liveId:");
                vh0.g gVar3 = uVar.f356127b;
                sb7.append(gVar3 != null ? Long.valueOf(gVar3.f381682b) : null);
                sb7.append(", player:");
                sb7.append(uVar.f356126a);
                sb7.append(", url:");
                sb7.append(strE);
                m2.j("MicroMsg.LiveCdnPlayerManager", sb7.toString(), null);
                w wVar4 = uVar.f356126a;
                if (wVar4 != null) {
                    String strD = g0.f381988a.d(strE);
                    if (strD == null) {
                        strD = "";
                    }
                    String str2 = strD;
                    vh0.g gVar4 = uVar.f356127b;
                    if (gVar4 == null || (str = gVar4.f381696p) == null) {
                        str = "NULL";
                    }
                    ((xh0.t) wVar4).H(new xh0.g0(str2, str, gVar4 != null ? gVar4.f381682b : 0L, uVar.f356146u, 0L, uVar.f356148w));
                }
                w wVar5 = uVar.f356126a;
                if (wVar5 != null) {
                    vh0.g gVar5 = uVar.f356127b;
                    w.A(wVar5, strE, i16, gVar5 != null ? gVar5.f381695o : null, uVar.e(), false, 16, null);
                }
                if (lVar != null) {
                    lVar.invoke(Boolean.TRUE);
                }
            } else {
                StringBuilder sb8 = new StringBuilder("refresh palyView liveId:");
                vh0.g gVar6 = uVar.f356127b;
                sb8.append(gVar6 != null ? Long.valueOf(gVar6.f381682b) : null);
                m2.j("MicroMsg.LiveCdnPlayerManager", sb8.toString(), null);
                if (lVar != null) {
                    lVar.invoke(Boolean.TRUE);
                }
            }
        } else if (lVar != null) {
            lVar.invoke(Boolean.FALSE);
        }
        this.I1 = i16;
    }

    public void O0(boolean z16) {
        this.G1.i(z16);
    }

    public final boolean P0() {
        u uVar = this.G1;
        if (uVar.f356137l == 0) {
            String strD = uVar.d();
            if (strD.length() == 0) {
                return false;
            }
            uVar.n(strD);
        }
        return true;
    }

    public final w Q0() {
        return this.G1.f356126a;
    }

    public final void R0() {
        StringBuilder sb6 = new StringBuilder("force restart play, streamType:");
        sb6.append(this.I1);
        sb6.append(", isP2PEnabled:");
        if (wh0.p.W == null) {
            wh0.p.W = new wh0.p();
        }
        kotlin.jvm.internal.o.d(wh0.p.W);
        sb6.append(wh0.p.X);
        m2.j("MicroMsg.LiveCoreVisitor", sb6.toString(), null);
        u.p(this.G1, this.I1, null, 2, null);
    }

    public final Activity S0(View view) {
        if (view == null) {
            return null;
        }
        if (!(view.getContext() instanceof Activity)) {
            ViewParent parent = view.getParent();
            return S0(parent instanceof ViewGroup ? (ViewGroup) parent : null);
        }
        Context context = view.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        return (Activity) context;
    }

    public w T0(Context context, TXLivePlayConfig tXLivePlayConfig, c cVar, boolean z16) {
        rz3 rz3Var;
        kotlin.jvm.internal.o.g(context, "context");
        u uVar = this.G1;
        uVar.getClass();
        if (uVar.f356126a == null) {
            int i16 = 0;
            uVar.f356142q = 0;
            if (z16) {
                uVar.f356143r = 2;
                uVar.f356142q = 1;
                i16 = 1;
            } else {
                vh0.g gVar = uVar.f356127b;
                int iR = ((gVar == null || (rz3Var = gVar.f381695o) == null) ? 0 : rz3Var.Y) > 0 ? yh0.c.R(true) : 0;
                uVar.f356143r = iR;
                if (iR == 5 || iR == 6) {
                    uVar.f356142q = 1;
                    i16 = 2;
                } else {
                    uVar.f356142q = 1;
                }
            }
            m2.j("MicroMsg.LiveCdnPlayerManager", "customRenderInfo:" + uVar.f356143r + ",bUseTXLivePlayerCustomRender:" + uVar.f356142q + ",customRenderMode:" + i16, null);
            vh0.g gVar2 = uVar.f356127b;
            if (gVar2 != null) {
                gVar2.f381697q = uVar.f356142q;
                gVar2.f381698r = uVar.f356143r;
            }
            w wVarA3 = uVar.f356142q > 0 ? ((e4) ((a5) d05.u.f207372a.e(x0.class).c(a5.class))).A3(context, i16) : new xh0.u(context);
            uVar.f356126a = wVarA3;
            uVar.f356138m = tXLivePlayConfig;
            uVar.f356141p = cVar;
            ((xh0.t) wVarA3).G(y.f423696f, 1);
            w wVar = uVar.f356126a;
            if (wVar != null) {
                ((xh0.t) wVar).E(this);
            }
            w wVar2 = uVar.f356126a;
            if (wVar2 != null) {
                ((xh0.t) wVar2).d(true);
            }
            if (sh0.x.f356157a.a("txLivePlayer")) {
                uVar.f356139n = 1;
            }
            m2.j("MicroMsg.LiveCdnPlayerManager", "set HEVC soft dec, vcodec2DecSupport:" + uVar.f356139n, null);
            uVar.s();
            w wVar3 = uVar.f356126a;
            if (wVar3 != null) {
                ((xh0.t) wVar3).K(1);
            }
        }
        return uVar.f356126a;
    }

    public abstract boolean U0();

    @Override // ei0.v0
    public boolean V() {
        gi0.e eVar = this.f221491m;
        return eVar != null && eVar.f247247c == 20;
    }

    public final boolean V0() {
        vh0.g gVar;
        Integer num = this.Z;
        if (num == null) {
            vh0.i iVar = this.C;
            if (iVar == null || (gVar = iVar.f381704b) == null || gVar.f381683c != 1) {
                return false;
            }
        } else if (num == null || num.intValue() != 1) {
            return false;
        }
        return true;
    }

    public final void W0(long j16, w wVar, TXCloudVideoView tXCloudVideoView) {
        m2.j("MicroMsg.LiveCoreVisitor", "cdnPlayAvailable liveId:" + j16 + ",player:" + wVar, null);
        this.F1 = tXCloudVideoView;
    }

    @Override // ei0.v0
    public void X() {
        super.X();
        w wVar = this.G1.f356126a;
        if (wVar != null) {
            ((xh0.t) wVar).z(this.f221494p);
        }
    }

    public void Y0() {
        m2.o("MicroMsg.LiveCoreVisitor", "pauseRender", new Object[0]);
        c0 c0VarS = S();
        vh0.p pVar = this.D;
        String str = pVar.f381732f;
        if (c0VarS.f289584c) {
            c0VarS.m(str);
        } else if (!str.equals(c0VarS.f289587f)) {
            c0VarS.f289583b.stopRemoteView(str);
        }
        ki0.w wVar = ki0.v.f289678a;
        boolean z16 = x8.f182599a;
        wVar.h(str == null ? "" : str);
        c0VarS.l(str, 0);
        S().f289583b.muteRemoteAudio(pVar.f381732f, true);
    }

    public abstract void Z0(boolean z16);

    public void a1(boolean z16) {
        this.N1 = z16;
        if (this.O1 && b1()) {
            Z0(true);
        } else {
            Z0(z16);
        }
    }

    public abstract boolean b1();

    public void c1(vh0.g gVar) {
        boolean z16;
        rz3 rz3Var;
        rz3 rz3Var2;
        rz3 rz3Var3;
        rz3 rz3Var4;
        rz3 rz3Var5;
        rz3 rz3Var6;
        rz3 rz3Var7;
        rz3 rz3Var8;
        rz3 rz3Var9;
        rz3 rz3Var10;
        rz3 rz3Var11;
        rz3 rz3Var12;
        rz3 rz3Var13;
        u uVar = this.G1;
        uVar.f356127b = gVar;
        sh0.a[] aVarArr = sh0.a.f356094d;
        uVar.f356130e = 0;
        Integer numValueOf = gVar != null ? Integer.valueOf(gVar.f381688h) : null;
        if (numValueOf != null) {
            uVar.f356130e = numValueOf.intValue();
        }
        if (gVar == null) {
            z16 = false;
        } else if (gVar.b()) {
            uVar.f356130e = gVar.i(gVar.f381690j);
            z16 = true;
        } else {
            gVar.f381690j = -1;
            z16 = false;
        }
        StringBuilder sb6 = new StringBuilder("setupLiveRoomInfo cdnQualitySvrcfg:");
        sb6.append(gVar != null ? Integer.valueOf(gVar.f381688h) : null);
        sb6.append(",CDN_QUALITY_HD:0, lastCdnQuality:");
        sb6.append(uVar.f356130e);
        sb6.append(",cdnCustomerSwitchCfg:");
        sb6.append(gVar != null ? Integer.valueOf(gVar.f381690j) : null);
        sb6.append(",cdnCustomerSwitchCfgEnable:");
        sb6.append(z16);
        m2.j("MicroMsg.LiveCdnPlayerManager", sb6.toString(), null);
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
            Long lValueOf = gVar != null ? Long.valueOf(gVar.f381682b) : null;
            String str = gVar != null ? gVar.f381681a : null;
            if (lValueOf != null) {
                pVar.P = lValueOf.longValue();
            }
            if (str != null) {
                pVar.Q = str;
            }
            if (wh0.p.W == null) {
                wh0.p.W = new wh0.p();
            }
            wh0.p pVar2 = wh0.p.W;
            kotlin.jvm.internal.o.d(pVar2);
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            int i16 = (gVar == null || (rz3Var13 = gVar.f381695o) == null) ? 0 : rz3Var13.D;
            int i17 = (gVar == null || (rz3Var12 = gVar.f381695o) == null) ? 0 : rz3Var12.E;
            int i18 = (gVar == null || (rz3Var11 = gVar.f381695o) == null) ? 0 : rz3Var11.F;
            int i19 = (gVar == null || (rz3Var10 = gVar.f381695o) == null) ? 0 : rz3Var10.G;
            int i26 = (gVar == null || (rz3Var9 = gVar.f381695o) == null) ? 0 : rz3Var9.H;
            int i27 = (gVar == null || (rz3Var8 = gVar.f381695o) == null) ? 0 : rz3Var8.I;
            int i28 = (gVar == null || (rz3Var7 = gVar.f381695o) == null) ? 0 : rz3Var7.f409423J;
            String str2 = (gVar == null || (rz3Var6 = gVar.f381695o) == null) ? null : rz3Var6.K;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = (gVar == null || (rz3Var5 = gVar.f381695o) == null) ? null : rz3Var5.L;
            String str4 = str3 == null ? "" : str3;
            String str5 = (gVar == null || (rz3Var4 = gVar.f381695o) == null) ? null : rz3Var4.M;
            String str6 = str5 == null ? "" : str5;
            int i29 = (gVar == null || (rz3Var3 = gVar.f381695o) == null) ? 0 : rz3Var3.P;
            String str7 = (gVar == null || (rz3Var2 = gVar.f381695o) == null) ? null : rz3Var2.C1;
            pVar2.i(context, 1, i16, i17, i18, i19, i26, i27, i28, str2, str4, str6, i29, str7 == null ? "" : str7);
        }
        int iR = ((gVar == null || (rz3Var = gVar.f381695o) == null) ? 0 : rz3Var.Y) > 0 ? yh0.c.R(true) : 0;
        uVar.f356143r = iR;
        uVar.f356142q = 1;
        if (gVar != null) {
            gVar.f381697q = 1;
            gVar.f381698r = iR;
        }
        m2.j("MicroMsg.LiveCdnPlayerManager", "liveRoomInfo setupLiveRoomInfo", null);
    }

    public final void d1(Bitmap bitmap, long j16, boolean z16, MMVideoFrameLayout mMVideoFrameLayout) {
        vh0.p pVar = this.D;
        vh0.j jVar = pVar.f381729c;
        boolean z17 = true;
        if (!(jVar == vh0.j.f381710f)) {
            if (!(jVar == vh0.j.f381709e) && V0() && !pVar.h()) {
                z17 = false;
            }
        }
        TXCloudVideoView tXCloudVideoView = this.F1;
        u uVar = this.G1;
        w wVar = uVar.f356126a;
        sb5.d dVar = wVar != null ? ((xh0.t) wVar).f423677f : null;
        qi0.n nVar = this.f221494p;
        if (tXCloudVideoView != null && dVar != null) {
            dVar.b(nVar.f337209e);
            Activity activityS0 = S0(tXCloudVideoView);
            if (activityS0 != null) {
                tb5.f fVar = tb5.f.f363403a;
                String key = activityS0.getClass().getSimpleName() + '_' + activityS0.hashCode();
                kotlin.jvm.internal.o.g(key, "key");
                dVar.f354643e = key;
            }
        }
        if (pVar.e() && z17) {
            ImageView imageView = new ImageView(a3.f181960a);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imageView.setImageBitmap(bitmap);
            nVar.e(imageView);
            return;
        }
        if (z17) {
            u1 u1VarE = S().e(pVar.f381732f);
            if (u1VarE == null || W() || qh0.g.f336979a.f()) {
                return;
            }
            LivePreviewView livePreviewView = this.f221505u;
            TXCloudVideoView tXCloudVideoViewC = livePreviewView != null ? livePreviewView.c(u1VarE.f346235d, u1VarE.f346236e) : null;
            if (tXCloudVideoViewC != null) {
                tXCloudVideoViewC.removeVideoView();
            }
            m2.j("MicroMsg.LiveCoreVisitor", "enter float mode", null);
            u1VarE.c(new r1(u1VarE));
            u1VarE.e(2);
            TextureView textureView = new TextureView(a3.f181960a);
            textureView.setSurfaceTextureListener(new p(this, u1VarE, j16));
            nVar.e(textureView);
            return;
        }
        w wVar2 = uVar.f356126a;
        m2.j("MicroMsg.LiveCoreVisitor", "setupMiniWindowRenderView player:" + wVar2 + ", isFluentFloatShow:" + z16 + " adVideoView:" + mMVideoFrameLayout, null);
        if (z16) {
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            nVar.e(new wi0.a(context));
        } else {
            TXCloudVideoView tXCloudVideoView2 = new TXCloudVideoView(a3.f181960a);
            if (wVar2 != null) {
                ((xh0.t) wVar2).K(0);
            }
            nVar.e(tXCloudVideoView2);
            if (wVar2 != null) {
                w.L(wVar2, tXCloudVideoView2, null, 2, null);
            }
        }
        if (mMVideoFrameLayout != null) {
            nVar.d(mMVideoFrameLayout);
        }
    }

    @Override // ei0.v0, gi0.f
    public void e(long j16) {
        super.e(j16);
        this.f221486f.post(this.Q1);
    }

    @Override // ei0.v0
    public void e0() {
        LivePreviewView livePreviewView;
        w wVar;
        vh0.g gVar;
        vh0.p pVar = this.D;
        if (pVar.i()) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("normalMode playerView is empty:");
        sb6.append(this.F1 == null);
        sb6.append(", liveId:");
        vh0.i iVar = this.C;
        sb6.append((iVar == null || (gVar = iVar.f381704b) == null) ? null : Long.valueOf(gVar.f381682b));
        m2.j("MicroMsg.LiveCoreVisitor", sb6.toString(), null);
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        TXCloudVideoView tXCloudVideoView = this.F1;
        u uVar = this.G1;
        if (tXCloudVideoView != null && !pVar.k()) {
            w wVar2 = uVar.f356126a;
            if (wVar2 != null) {
                w.L(wVar2, this.F1, null, 2, null);
            }
            TXCloudVideoView tXCloudVideoView2 = this.F1;
            w wVar3 = uVar.f356126a;
            sb5.d dVar = wVar3 != null ? ((xh0.t) wVar3).f423677f : null;
            if (tXCloudVideoView2 != null && dVar != null) {
                dVar.b(null);
                dVar.f354643e = "";
            }
        }
        w wVar4 = uVar.f356126a;
        if (((wVar4 == null || ((xh0.t) wVar4).u()) ? false : true) && (wVar = uVar.f356126a) != null) {
            ((xh0.t) wVar).B();
        }
        pVar.a();
        u1 u1VarE = S().e(pVar.f381732f);
        if (u1VarE != null) {
            m2.j("MicroMsg.LiveCoreVisitor", "normalMode, find renderSurface for userId:" + pVar.f381732f, null);
            LivePreviewView livePreviewView2 = this.f221505u;
            TXCloudVideoView tXCloudVideoViewC = livePreviewView2 != null ? livePreviewView2.c(u1VarE.f346235d, u1VarE.f346236e) : null;
            if (tXCloudVideoViewC != null) {
                TextureView textureView = new TextureView(a3.f181960a);
                tXCloudVideoViewC.addVideoView(textureView);
                textureView.setSurfaceTextureListener(new k(u1VarE, jElapsedRealtime));
            }
        }
        if ((pVar.f381729c == vh0.j.f381710f) && (livePreviewView = this.f221505u) != null) {
            livePreviewView.f(new l(this), new m(this));
        }
        pVar.a();
        if (pVar.f381735i) {
            return;
        }
        O().f221426b = null;
    }

    public void e1() {
        a0(true);
        Z(false);
        sh0.h.b(this, null, 0, 2, null);
        this.f221499r.i(null);
        B(false);
        this.E = false;
        C0();
        vh0.p pVar = this.D;
        pVar.getClass();
        pVar.f381729c = vh0.j.f381709e;
    }

    @Override // ei0.v0, gi0.f
    public void f(String str, int i16, int i17, int i18) {
        super.f(str, i16, i17, i18);
        if (this.T != 1) {
            if ((nk.b(a3.f181960a).x > nk.b(a3.f181960a).y) == (i17 > i18)) {
                m2.j("MicroMsg.LiveCoreVisitor", "updateFillMode to SCALE_TYPE_CENTER_CROP", null);
                u1 u1VarE = S().e(str);
                if (u1VarE != null) {
                    u1VarE.e(2);
                    return;
                }
                return;
            }
            m2.j("MicroMsg.LiveCoreVisitor", "updateFillMode to SCALE_TYPE_FIT_MODE", null);
            u1 u1VarE2 = S().e(str);
            if (u1VarE2 != null) {
                u1VarE2.e(5);
            }
        }
    }

    @Override // ei0.v0, qi0.a
    public qi0.b h() {
        return new j(this);
    }

    @Override // ei0.v0
    public void j0() {
        super.j0();
        this.f221486f.removeCallbacks(this.Q1);
        x.INSTANCE.p(this.E1);
    }

    @Override // ei0.v0, gi0.f
    public void k(String str, int i16) throws JSONException {
        super.k(str, i16);
    }

    @Override // sh0.h
    public int l() {
        this.f221499r.i(q.f311570d);
        B(true);
        this.E = true;
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x00dc A[PHI: r2
  0x00dc: PHI (r2v29 int) = (r2v22 int), (r2v23 int), (r2v22 int) binds: [B:163:0x00cc, B:168:0x00d8, B:160:0x00c7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x015f  */
    @Override // com.tencent.rtmp.ITXLivePlayListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onNetStatus(android.os.Bundle r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 640
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ni0.s.onNetStatus(android.os.Bundle):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:444:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:529:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:582:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:690:0x0640  */
    /* JADX WARN: Removed duplicated region for block: B:698:0x066f  */
    /* JADX WARN: Removed duplicated region for block: B:700:0x0672  */
    /* JADX WARN: Removed duplicated region for block: B:706:0x067f  */
    /* JADX WARN: Removed duplicated region for block: B:714:0x068d  */
    /* JADX WARN: Removed duplicated region for block: B:737:0x073f  */
    /* JADX WARN: Removed duplicated region for block: B:756:0x0791  */
    /* JADX WARN: Removed duplicated region for block: B:773:0x07d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onPlayEvent(int r28, android.os.Bundle r29) {
        /*
            Method dump skipped, instructions count: 2028
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ni0.s.onPlayEvent(int, android.os.Bundle):void");
    }

    @Override // ei0.v0, gi0.f
    public void p(ArrayList arrayList, int i16) {
        super.p(arrayList, i16);
        ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TRTCCloudDef.TRTCVolumeInfo tRTCVolumeInfo = (TRTCCloudDef.TRTCVolumeInfo) it.next();
                String userId = tRTCVolumeInfo.userId;
                kotlin.jvm.internal.o.f(userId, "userId");
                arrayList2.add(new UserVolumeInfo(userId, tRTCVolumeInfo.volume, tRTCVolumeInfo.vad));
            }
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("live_user_volume_info", arrayList2);
        sh0.i iVar = this.A;
        if (iVar != null) {
            iVar.callback(19, bundle);
        }
    }

    @Override // ei0.v0
    public void t0(int i16) {
        super.t0(i16);
        if (v.y(i16, 4)) {
            O0(false);
        }
    }

    @Override // ei0.v0
    public void u0(sh0.i iVar) {
        Bundle bundle;
        this.A = iVar;
        if (iVar == null || (bundle = this.L1) == null) {
            return;
        }
        w wVar = this.G1.f356126a;
        boolean z16 = false;
        if (wVar != null && ((xh0.t) wVar).u()) {
            z16 = true;
        }
        if (z16) {
            m2.j("MicroMsg.LiveCoreVisitor", "setLiveStatusCallback: notify tmp resolution, param=" + bundle, null);
            v.V(new o(this, bundle));
        }
        this.L1 = null;
    }

    @Override // ei0.v0
    public void z(Boolean bool) {
        boolean z16 = false;
        if (!kotlin.jvm.internal.o.b(bool, Boolean.TRUE)) {
            gi0.e eVar = this.f221491m;
            if (eVar != null) {
                eVar.f247245a.setVideoEncoderMirror(false);
                return;
            }
            return;
        }
        gi0.e eVar2 = this.f221491m;
        if (eVar2 != null) {
            if (qh0.g.f336980b != null) {
                if (((Number) ((o32.g) ((oh5.n) nl.K).getValue()).p()).intValue() == 1) {
                    z16 = true;
                }
            }
            eVar2.f247245a.setVideoEncoderMirror(!z16);
        }
    }
}
