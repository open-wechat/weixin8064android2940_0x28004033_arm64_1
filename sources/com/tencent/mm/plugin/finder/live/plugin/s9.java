package com.tencent.mm.plugin.finder.live.plugin;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.hardware.camera2.CameraAccessException;
import android.os.Bundle;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.live.core.trtc.TRTCVideoRatioLayout;
import com.tencent.mm.live.core.view.LivePreviewView;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONObject;
import wq4.hu1;

/* loaded from: classes3.dex */
public final class s9 extends i implements ti0.a {

    /* renamed from: p */
    public final aj0.c f108230p;

    /* renamed from: q */
    public final Context f108231q;

    /* renamed from: r */
    public final LivePreviewView f108232r;

    /* renamed from: s */
    public kotlinx.coroutines.q2 f108233s;

    /* renamed from: t */
    public final View f108234t;

    /* renamed from: u */
    public final h70 f108235u;

    /* renamed from: v */
    public int f108236v;

    /* renamed from: w */
    public int f108237w;

    /* renamed from: x */
    public boolean f108238x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s9(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f108230p = statusMonitor;
        this.f108231q = root.getContext();
        View viewFindViewById = root.findViewById(R.id.icy);
        ((LivePreviewView) viewFindViewById).setPluginCallback(this);
        kotlin.jvm.internal.o.f(viewFindViewById, "apply(...)");
        LivePreviewView livePreviewView = (LivePreviewView) viewFindViewById;
        this.f108232r = livePreviewView;
        this.f108234t = root.getRootView().findViewById(R.id.ey8);
        View viewFindViewById2 = root.findViewById(R.id.ex3);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f108235u = new h70((ViewGroup) viewFindViewById2, this);
        this.f108236v = 1;
        this.f108237w = -1;
        root.setPadding(0, 0, 0, 0);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorPreviewPlugin", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        f9 f9Var = new f9(this);
        g9 g9Var = new g9(this);
        h9 h9Var = new h9(this);
        livePreviewView.f64614n = f9Var;
        livePreviewView.f64615o = g9Var;
        livePreviewView.f64616p = h9Var;
        livePreviewView.setCameraOptionEnable(this.f108236v == 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void C1(com.tencent.mm.plugin.finder.live.plugin.s9 r18, boolean r19, boolean r20, int r21, java.lang.Object r22) throws android.hardware.camera2.CameraAccessException {
        /*
            Method dump skipped, instructions count: 489
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.s9.C1(com.tencent.mm.plugin.finder.live.plugin.s9, boolean, boolean, int, java.lang.Object):void");
    }

    public static final void s1(s9 s9Var) {
        View view = s9Var.f108234t;
        if (view != null && view.getVisibility() == 0) {
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorPreviewPlugin", "hideFrameScaleTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorPreviewPlugin", "hideFrameScaleTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            md2.k4.f304092a.L0().putBoolean("FRAME_SCALE_TIPS_SHOW_KEY", false);
            kotlinx.coroutines.q2 q2Var = s9Var.f108233s;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
        }
    }

    public static final void t1(s9 s9Var, int i16) {
        vh0.f fVar;
        s9Var.getClass();
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.i4 i4Var = yc2.i4.f434027w1;
        lf0.g gVar = new lf0.g();
        gVar.o("type", i16);
        vh0.i iVar = ((zd2.x0) s9Var.P0(zd2.x0.class)).f444319s;
        gVar.o("camera_status", iVar != null && (fVar = iVar.f381706d) != null && fVar.f381677b ? 1 : 2);
        pp2.qa.L6(qaVar, i4Var, gVar.toString(), null, 4, null);
    }

    @Override // aj0.a
    public void A0(int i16, int i17, Intent intent) {
        ArrayList<String> stringArrayListExtra;
        h70 h70Var = this.f108235u;
        if ((i16 == 1 || i16 == 3) && i17 == -1) {
            if (i16 == 3) {
                h70Var.i();
            }
            ((zd2.v0) P0(zd2.v0.class)).f444136d5 = intent != null ? intent.getStringExtra(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH) : null;
            ((zd2.v0) P0(zd2.v0.class)).f444141e5 = intent != null ? intent.getStringExtra("fileExt") : null;
            ((zd2.v0) P0(zd2.v0.class)).f444147f5 = 1;
            boolean zK = com.tencent.mm.vfs.w6.k(((zd2.v0) P0(zd2.v0.class)).f444136d5);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCoreAnchor", "REQUEST_CODE_SELECT_FILE screenShareFilePath:" + ((zd2.v0) P0(zd2.v0.class)).f444136d5 + " exist:" + zK, null);
            String str = ((zd2.v0) P0(zd2.v0.class)).f444136d5;
            if ((str == null || str.length() == 0) || !zK) {
                ((zd2.v0) P0(zd2.v0.class)).f444136d5 = null;
                ((zd2.v0) P0(zd2.v0.class)).f444147f5 = 0;
            } else {
                h70Var.l(((zd2.v0) P0(zd2.v0.class)).f444147f5);
                h70Var.j();
                x1(true);
                zd2.v0 v0Var = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class);
                h70Var.f(v0Var != null ? v0Var.Y3() : false);
            }
        } else if ((i16 == 2 || i16 == 4) && i17 == -1) {
            if (i16 == 4) {
                h70Var.i();
            }
            ((zd2.v0) P0(zd2.v0.class)).f444136d5 = (intent == null || (stringArrayListExtra = intent.getStringArrayListExtra("CropImage_OutputPath_List")) == null) ? null : (String) ph5.n0.X(stringArrayListExtra);
            ((zd2.v0) P0(zd2.v0.class)).f444147f5 = 2;
            boolean zK2 = com.tencent.mm.vfs.w6.k(((zd2.v0) P0(zd2.v0.class)).f444136d5);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCoreAnchor", "REQUEST_CODE_SELECT_IMAGE screenShareFilePath:" + ((zd2.v0) P0(zd2.v0.class)).f444136d5 + " exist:" + zK2, null);
            String str2 = ((zd2.v0) P0(zd2.v0.class)).f444136d5;
            if ((str2 == null || str2.length() == 0) || !zK2) {
                ((zd2.v0) P0(zd2.v0.class)).f444136d5 = null;
                ((zd2.v0) P0(zd2.v0.class)).f444147f5 = 0;
            } else {
                h70Var.l(((zd2.v0) P0(zd2.v0.class)).f444147f5);
                h70Var.j();
                zd2.v0 v0Var2 = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class);
                h70Var.f(v0Var2 != null ? v0Var2.Y3() : false);
                x1(true);
            }
        } else if (i16 == 5 && i17 == -1) {
            String stringExtra = intent != null ? intent.getStringExtra("finder_biz_live_article_url") : null;
            if (!(stringExtra == null || wk5.n0.K(stringExtra))) {
                ((zd2.v0) P0(zd2.v0.class)).f444165i5 = stringExtra;
                ((zd2.v0) P0(zd2.v0.class)).f444147f5 = 3;
                h70Var.k(stringExtra);
            }
        }
        if (i17 == -1) {
            if (i16 == 5 || i16 == 2 || i16 == 4 || i16 == 1 || i16 == 3) {
                aj0.c.e(this.f108230p, aj0.b.C3, null, 2, null);
            }
        }
    }

    public final th0.q A1() {
        return qb2.nc.f334681a.e();
    }

    public final void B1() {
        String str;
        sh0.f fVar;
        sh0.f fVar2;
        sh0.f fVar3;
        vi0.i1 i1Var = vi0.i1.f382029a;
        Iterator it = ((ArrayList) vi0.i1.f382034f).iterator();
        while (it.hasNext()) {
            vi0.w0 w0Var = (vi0.w0) it.next();
            if (kotlin.jvm.internal.o.b(w0Var.f382101a, qb2.ae.f334170a.d())) {
                th0.q qVarA1 = A1();
                if (qVarA1 != null && (fVar3 = qVarA1.f221503t) != null) {
                    ((sh0.t) fVar3).g(w0Var.f382106f, w0Var.f382107g);
                }
                Iterator it5 = w0Var.f382110j.iterator();
                while (true) {
                    boolean zHasNext = it5.hasNext();
                    str = w0Var.f382101a;
                    if (!zHasNext) {
                        break;
                    }
                    vi0.x0 x0Var = (vi0.x0) it5.next();
                    th0.q qVarA12 = A1();
                    if (qVarA12 != null && (fVar2 = qVarA12.f221503t) != null) {
                        int i16 = x0Var.f382117f;
                        ((sh0.t) fVar2).f(i16, qb2.ae.f334170a.h(str, i16));
                    }
                }
                th0.q qVarA13 = A1();
                if (qVarA13 == null || (fVar = qVarA13.f221503t) == null) {
                    return;
                }
                sh0.f.a(fVar, qb2.ae.f334170a.i(str, 2), false, false, 4, null);
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x007a  */
    @Override // aj0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void D0(java.util.LinkedHashMap r6) {
        /*
            r5 = this;
            java.lang.String r0 = "micUserMap"
            kotlin.jvm.internal.o.g(r6, r0)
            int r0 = r6.size()
            r5.f108236v = r0
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L11
            r0 = r2
            goto L12
        L11:
            r0 = r1
        L12:
            com.tencent.mm.live.core.view.LivePreviewView r3 = r5.f108232r
            r3.setCameraOptionEnable(r0)
            java.lang.Class<zd2.d4> r0 = zd2.d4.class
            androidx.lifecycle.c1 r0 = r5.P0(r0)
            zd2.d4 r0 = (zd2.d4) r0
            com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData r0 = r0.B
            java.lang.Object r0 = r0.getValue()
            l92.c r0 = (l92.c) r0
            if (r0 == 0) goto L2c
            int r0 = r0.f296819c
            goto L2d
        L2c:
            r0 = r1
        L2d:
            com.tencent.mm.plugin.finder.live.plugin.h70 r4 = r5.f108235u
            r4.g(r0, r6)
            r6 = 2
            r4 = 0
            if (r0 == r6) goto L41
            r6 = 3
            if (r0 == r6) goto L41
            com.tencent.mm.live.core.trtc.TRTCVideoRatioLayout r6 = r3.getRenderRatioLayout()
            r6.setBackground(r4)
            goto L59
        L41:
            com.tencent.mm.live.core.trtc.TRTCVideoRatioLayout r6 = r3.getRenderRatioLayout()
            android.view.ViewGroup r0 = r5.f3734d
            android.content.Context r0 = r0.getContext()
            android.content.res.Resources r0 = r0.getResources()
            r3 = 2131101141(0x7f0605d5, float:1.7814683E38)
            int r0 = r0.getColor(r3)
            r6.setBackgroundColor(r0)
        L59:
            int r6 = r5.f108236v
            if (r6 <= r2) goto L7a
            th0.q r6 = r5.A1()
            if (r6 == 0) goto L6c
            vh0.p r6 = r6.D
            if (r6 == 0) goto L6c
            boolean r6 = r6.f381735i
            if (r6 != 0) goto L6c
            r1 = r2
        L6c:
            if (r1 == 0) goto L7a
            com.tencent.mm.plugin.finder.live.view.k0 r6 = r5.R0()
            android.widget.RelativeLayout r6 = r6.getPreviewRoot()
            r6.setBackground(r4)
            goto L88
        L7a:
            com.tencent.mm.plugin.finder.live.view.k0 r6 = r5.R0()
            android.widget.RelativeLayout r6 = r6.getPreviewRoot()
            r0 = 2131100562(0x7f060392, float:1.7813509E38)
            r6.setBackgroundResource(r0)
        L88:
            int r6 = r5.f108236v
            if (r6 != r2) goto L8f
            r5.u1()
        L8f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.s9.D0(java.util.LinkedHashMap):void");
    }

    public final void D1() {
        x1(false);
        h70 h70Var = this.f108235u;
        h70Var.f106821a.setVisibility(8);
        h70Var.f106823c.removeAllViews();
        ei0.v0 v0VarD = h70Var.d();
        if (v0VarD != null) {
            v0VarD.F0(false, h70Var.f106825e, null, null);
        }
        ei0.v0 v0VarD2 = h70Var.d();
        if (v0VarD2 != null) {
            v0VarD2.Y(0, 0);
        }
        h70Var.i();
        if (md2.k4.f304092a.B1()) {
            aj0.c cVar = h70Var.f106822b.f106920g;
            kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.FinderBaseLivePluginLayout");
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = (com.tencent.mm.plugin.finder.live.view.k0) cVar;
            ei0.v0 v0VarD3 = h70Var.d();
            lf0.g gVar = v0VarD3 != null ? ((th0.q) v0VarD3).I1 : null;
            ei0.v0 v0VarD4 = h70Var.d();
            JSONObject jSONObjectH = v0VarD4 != null ? v0VarD4.H() : null;
            ei0.v0 v0VarD5 = h70Var.d();
            com.tencent.mm.plugin.finder.live.view.k0.notifySEIMicUserChange$default(k0Var, gVar, jSONObjectH, v0VarD5 != null ? ((th0.q) v0VarD5).S0() : null, true, null, 16, null);
        }
        TRTCVideoRatioLayout tRTCVideoRatioLayout = this.f108232r.renderRatioLayout;
        tRTCVideoRatioLayout.getClass();
        tRTCVideoRatioLayout.f64578m.d(false);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // aj0.a
    public void I0() {
    }

    @Override // aj0.a
    public void J0() {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) throws CameraAccessException {
        vh0.p pVar;
        sh0.f fVar;
        vh0.p pVar2;
        int i16;
        vh0.p pVar3;
        vh0.p pVar4;
        kotlin.jvm.internal.o.g(status, "status");
        super.M0(status, bundle);
        boolean zR3 = ((zd2.x0) P0(zd2.x0.class)).R3();
        int iOrdinal = status.ordinal();
        int i17 = 3;
        LivePreviewView livePreviewView = this.f108232r;
        boolean z16 = false;
        if (iOrdinal == 5 || iOrdinal == 6 || iOrdinal == 7) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCoreAnchor", "#statusChange status=" + status + " isScreenCaseGameMode=" + zR3, null);
            ((zd2.k4) P0(zd2.k4.class)).f443879m.observe(this, new j9(this));
            ((zd2.d4) P0(zd2.d4.class)).B.observe(this, new l9(this));
            LiveMutableData liveMutableData = ((zd2.d4) P0(zd2.d4.class)).B;
            if (liveMutableData != null && liveMutableData.getValue() == null) {
                ArrayList arrayList = new ArrayList();
                String str = ((zd2.x0) P0(zd2.x0.class)).f444316p.f411178n;
                if (str == null) {
                    str = "DEFAULT_ANCHOR_USER_ID";
                }
                arrayList.add(new ui0.a(str, new b75.b(0.0f, 0.0f, 1.0f, 1.0f), false));
                Rect rect = new Rect(0, 0, com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).x, com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).y);
                th0.q qVarA1 = A1();
                livePreviewView.d(arrayList, rect, (qVarA1 == null || (pVar = qVarA1.D) == null || !pVar.f381735i) ? false : true);
            }
            hu1 hu1Var = (hu1) ((kotlinx.coroutines.flow.g3) ((zd2.z0) P0(zd2.z0.class)).f444362f).getValue();
            if ((hu1Var != null && hu1Var.getInteger(0) == 3) || zR3) {
                livePreviewView.setVisibility(8);
                return;
            } else {
                livePreviewView.setVisibility(0);
                K0(0);
                return;
            }
        }
        if (iOrdinal == 10) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCoreAnchor", "switchCamera", null);
            if (com.tencent.mm.ui.qk.e()) {
                int iZ1 = z1();
                th0.q qVarA12 = A1();
                if (qVarA12 != null) {
                    qVarA12.E0(iZ1, new r9(this, iZ1));
                }
            } else {
                th0.q qVarA13 = A1();
                if (qVarA13 != null) {
                    if (((zd2.v0) P0(zd2.v0.class)).E4()) {
                        th0.q qVarE = qb2.nc.f334681a.e();
                        if (qVarE != null && !qVarE.U()) {
                            z16 = true;
                        }
                        if (z16) {
                            i17 = 1;
                        }
                    } else {
                        i17 = 0;
                    }
                    sh0.h.i(qVarA13, i17, null, 2, null);
                }
            }
            th0.q qVarA14 = A1();
            if (qVarA14 != null && (fVar = qVarA14.f221503t) != null) {
                ((sh0.t) fVar).j(qb2.nc.f334681a.G());
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveAnchorIDKeyStat", "markAnchorSwitchCameraWhileLiveOn", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1380L, 7L, 1L);
            return;
        }
        if (iOrdinal == 27) {
            if (!md2.k4.f304092a.v2()) {
                th0.q qVarA15 = A1();
                if (qVarA15 != null) {
                    qVarA15.C0();
                    return;
                }
                return;
            }
            th0.q qVarA16 = A1();
            if (qVarA16 != null) {
                ITPPlayer iTPPlayer = qVarA16.W;
                if (iTPPlayer != null) {
                    iTPPlayer.stop();
                }
                ITPPlayer iTPPlayer2 = qVarA16.W;
                if (iTPPlayer2 != null) {
                    iTPPlayer2.release();
                }
                qVarA16.W = null;
                return;
            }
            return;
        }
        h70 h70Var = this.f108235u;
        if (iOrdinal == 183) {
            boolean z17 = bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_AUDIO_MODE", false) : false;
            boolean z18 = bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_SWITCH_MODE_FROM_MINIWINDOW", false) : false;
            boolean zR32 = ((zd2.x0) P0(zd2.x0.class)).R3();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCoreAnchor", "#checkAudioMode isAudioMode:" + z17 + ", fromMiniWindow:" + z18 + ", isScreenCaseGameMode=" + zR32 + ", liveData.audioModeHolderBm:" + ((zd2.v0) P0(zd2.v0.class)).A4, null);
            th0.q qVarA17 = A1();
            if (!((qVarA17 == null || (pVar2 = qVarA17.D) == null || pVar2.f381735i) ? false : true)) {
                th0.q qVarA18 = A1();
                if (qVarA18 != null) {
                    qVarA18.f221505u = livePreviewView;
                }
            } else if (z17) {
                th0.q qVarA19 = A1();
                if (qVarA19 != null) {
                    qVarA19.f221505u = livePreviewView;
                }
            } else if (zR32) {
                th0.q qVarA110 = A1();
                if (qVarA110 != null) {
                    qVarA110.C0();
                }
            } else {
                C1(this, z18, false, 2, null);
                TRTCVideoRatioLayout tRTCVideoRatioLayout = livePreviewView.renderRatioLayout;
                tRTCVideoRatioLayout.getClass();
                tRTCVideoRatioLayout.f64578m.d(false);
            }
            h70Var.f(z17);
            return;
        }
        if (iOrdinal == 192 || iOrdinal == 208) {
            th0.q qVarA111 = A1();
            boolean z19 = (qVarA111 == null || (pVar4 = qVarA111.D) == null || !pVar4.e()) ? false : true;
            boolean zR33 = ((zd2.x0) P0(zd2.x0.class)).R3();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCoreAnchor", "#recoveryLive isAudioMode:" + z19 + " isScreenCaseGameMode=" + zR33 + " liveData.audioModeHolderBm:" + ((zd2.v0) P0(zd2.v0.class)).A4, null);
            if (zR33) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCoreAnchor", "#recoveryLive is screen record game. stop preview camera", null);
                th0.q qVarA112 = A1();
                if (qVarA112 != null) {
                    qVarA112.C0();
                    return;
                }
                return;
            }
            if (z19) {
                th0.q qVarA113 = A1();
                if (qVarA113 != null) {
                    qVarA113.f221505u = livePreviewView;
                    return;
                }
                return;
            }
            C1(this, false, false, 2, null);
            TRTCVideoRatioLayout tRTCVideoRatioLayout2 = livePreviewView.renderRatioLayout;
            tRTCVideoRatioLayout2.getClass();
            tRTCVideoRatioLayout2.f64578m.d(false);
            th0.q qVarA114 = A1();
            if (qVarA114 != null && (pVar3 = qVarA114.D) != null && pVar3.f381735i) {
                z16 = true;
            }
            if (!z16 || (i16 = ((zd2.v0) P0(zd2.v0.class)).f444147f5) == 0) {
                return;
            }
            h70Var.l(i16);
            h70Var.j();
            x1(true);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCoreAnchor", "unMount", null);
    }

    @Override // ti0.a
    public String S() {
        String strK5 = ((zd2.v0) P0(zd2.v0.class)).k5();
        return strK5 == null ? "" : strK5;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void u1() {
        String str;
        vh0.p pVar;
        LinkedList linkedList;
        Context context = this.f108231q;
        int iH = com.tencent.mm.ui.nk.h(context);
        ViewGroup viewGroup = this.f3734d;
        float fA = com.tencent.mm.ui.lk.a(viewGroup.getContext(), 16);
        l92.c cVar = (l92.c) ((zd2.d4) P0(zd2.d4.class)).B.getValue();
        boolean z16 = false;
        int i16 = cVar != null ? cVar.f296819c : 0;
        l92.c cVar2 = (l92.c) ((zd2.d4) P0(zd2.d4.class)).B.getValue();
        int i17 = cVar2 != null ? cVar2.f296820d : 0;
        l92.c cVar3 = (l92.c) ((zd2.d4) P0(zd2.d4.class)).B.getValue();
        int i18 = cVar3 != null ? cVar3.f296822f : 0;
        if (this.f108237w == -1) {
            this.f108237w = com.tencent.mm.ui.nk.c(context);
        }
        boolean z17 = (i17 == 0 && i18 == 0) || i17 == 1;
        l92.c cVar4 = (l92.c) ((zd2.d4) P0(zd2.d4.class)).B.getValue();
        if (((cVar4 == null || (linkedList = cVar4.f296817a) == null) ? 1 : linkedList.size()) == 1 && z17 && i16 == 0 && ((zd2.v0) P0(zd2.v0.class)).f444198p2 != 1) {
            md2.k4 k4Var = md2.k4.f304092a;
            md2.k4.h(k4Var, "MicroMsg.LiveCoreAnchor", this.f3734d, false, false, this.f108237w, 8, null);
            str = "getContext(...)";
            i.a1(this, this.f3734d, "MicroMsg.LiveCoreAnchor", false, 4, null);
            v1(true, iH, fA);
            Context context2 = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context2, str);
            d05.z zVar = d05.z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            com.tencent.mm.plugin.finder.live.viewmodel.w7 w7Var = (com.tencent.mm.plugin.finder.live.viewmodel.w7) zVar.a((AppCompatActivity) context2).a(com.tencent.mm.plugin.finder.live.viewmodel.w7.class);
            w7Var.getClass();
            if (!k4Var.Z1(w7Var.getContext())) {
                if (w7Var.H == -1) {
                    w7Var.H = com.tencent.mm.ui.nk.c(w7Var.getActivity());
                }
                ah0.v.T(100L, new com.tencent.mm.plugin.finder.live.viewmodel.i6(w7Var));
            }
        } else {
            str = "getContext(...)";
            md2.k4 k4Var2 = md2.k4.f304092a;
            md2.k4.h(k4Var2, "MicroMsg.LiveCoreAnchor", this.f3734d, true, false, this.f108237w, 8, null);
            th0.q qVarA1 = A1();
            if (qVarA1 != null && (pVar = qVarA1.D) != null && !pVar.f381735i) {
                z16 = true;
            }
            v1(z16, iH, fA);
            Context context3 = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context3, str);
            d05.z zVar2 = d05.z.f207384a;
            if (!(context3 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            com.tencent.mm.plugin.finder.live.viewmodel.w7 w7Var2 = (com.tencent.mm.plugin.finder.live.viewmodel.w7) zVar2.a((AppCompatActivity) context3).a(com.tencent.mm.plugin.finder.live.viewmodel.w7.class);
            w7Var2.getClass();
            if (k4Var2.Z1(w7Var2.getContext())) {
                ah0.v.T(100L, new com.tencent.mm.plugin.finder.live.viewmodel.j6(w7Var2));
            }
        }
        md2.k4 k4Var3 = md2.k4.f304092a;
        Context context4 = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context4, str);
        if (k4Var3.Z1(context4)) {
            RoundCornerRelativeLayout roundCornerRelativeLayout = viewGroup instanceof RoundCornerRelativeLayout ? (RoundCornerRelativeLayout) viewGroup : null;
            if (roundCornerRelativeLayout != null) {
                roundCornerRelativeLayout.c(fA, fA, fA, fA);
            }
        }
        viewGroup.requestLayout();
    }

    public final void v1(boolean z16, int i16, float f16) {
        RoundCornerRelativeLayout roundCornerRelativeLayout;
        h70 h70Var = this.f108235u;
        if (z16) {
            ViewGroup.LayoutParams layoutParams = h70Var.f106821a.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.topMargin = 0;
                layoutParams2.bottomMargin = 0;
            }
            ViewGroup viewGroup = h70Var.f106821a;
            roundCornerRelativeLayout = viewGroup instanceof RoundCornerRelativeLayout ? (RoundCornerRelativeLayout) viewGroup : null;
            if (roundCornerRelativeLayout != null) {
                roundCornerRelativeLayout.c(0.0f, 0.0f, 0.0f, 0.0f);
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = this.f3734d;
        float f17 = com.tencent.mm.ui.nk.b(viewGroup2.getContext()).y - (com.tencent.mm.ui.nk.b(viewGroup2.getContext()).x * 1.7777778f);
        ViewGroup.LayoutParams layoutParams3 = h70Var.f106821a.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams4 = layoutParams3 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams3 : null;
        if (layoutParams4 != null) {
            md2.k4 k4Var = md2.k4.f304092a;
            Context context = h70Var.f106821a.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            if (k4Var.Z1(context)) {
                layoutParams4.topMargin = 0;
                layoutParams4.bottomMargin = 0;
            } else {
                layoutParams4.topMargin = i16;
                layoutParams4.bottomMargin = ((int) f17) - i16;
            }
        }
        ViewGroup viewGroup3 = h70Var.f106821a;
        roundCornerRelativeLayout = viewGroup3 instanceof RoundCornerRelativeLayout ? (RoundCornerRelativeLayout) viewGroup3 : null;
        if (roundCornerRelativeLayout != null) {
            roundCornerRelativeLayout.c(f16, f16, f16, f16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int w1(int r6) {
        /*
            r5 = this;
            boolean r0 = com.tencent.mm.ui.qk.e()
            r1 = 1
            r2 = 2
            r3 = 0
            if (r0 == 0) goto L20
            if (r6 == 0) goto L1e
            r0 = 90
            if (r6 == r0) goto L1c
            r0 = 180(0xb4, float:2.52E-43)
            if (r6 == r0) goto L1a
            r0 = 270(0x10e, float:3.78E-43)
            if (r6 == r0) goto L18
            goto L1e
        L18:
            r6 = 3
            goto L21
        L1a:
            r6 = r2
            goto L21
        L1c:
            r6 = r1
            goto L21
        L1e:
            r6 = r3
            goto L21
        L20:
            r6 = -1
        L21:
            qb2.nc r0 = qb2.nc.f334681a
            th0.q r4 = r0.e()
            if (r4 == 0) goto L31
            boolean r4 = r4.U()
            if (r4 != 0) goto L31
            r4 = r1
            goto L32
        L31:
            r4 = r3
        L32:
            if (r4 == 0) goto L3b
            if (r6 < 0) goto L40
            if (r6 == 0) goto L40
            if (r6 == r2) goto L3f
            goto L3d
        L3b:
            if (r6 < 0) goto L3f
        L3d:
            r2 = r6
            goto L40
        L3f:
            r2 = r3
        L40:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "calcCameraRotation foldPhoneRotation:"
            r3.<init>(r4)
            r3.append(r6)
            java.lang.String r6 = ", isback:"
            r3.append(r6)
            th0.q r6 = r0.e()
            r0 = 0
            if (r6 == 0) goto L5f
            boolean r6 = r6.U()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            goto L60
        L5f:
            r6 = r0
        L60:
            r3.append(r6)
            java.lang.String r6 = ", portRotation:"
            r3.append(r6)
            r3.append(r2)
            java.lang.String r6 = r3.toString()
            java.lang.String r3 = "MicroMsg.LiveCoreAnchor"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r6, r0)
            java.lang.Class<zd2.v0> r6 = zd2.v0.class
            androidx.lifecycle.c1 r6 = r5.P0(r6)
            zd2.v0 r6 = (zd2.v0) r6
            boolean r6 = r6.E4()
            if (r6 == 0) goto L83
            goto L84
        L83:
            r1 = r2
        L84:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.s9.w1(int):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void x1(boolean r4) {
        /*
            r3 = this;
            java.lang.Class<com.tencent.mm.plugin.finder.live.plugin.ka> r0 = com.tencent.mm.plugin.finder.live.plugin.ka.class
            if (r4 == 0) goto L12
            com.tencent.mm.plugin.finder.live.plugin.i r4 = r3.W0(r0)
            com.tencent.mm.plugin.finder.live.plugin.ka r4 = (com.tencent.mm.plugin.finder.live.plugin.ka) r4
            if (r4 == 0) goto L33
            r0 = 8
            r4.K0(r0)
            goto L33
        L12:
            th0.q r4 = r3.A1()
            r1 = 0
            if (r4 == 0) goto L25
            vh0.p r4 = r4.D
            if (r4 == 0) goto L25
            boolean r4 = r4.e()
            r2 = 1
            if (r4 != r2) goto L25
            goto L26
        L25:
            r2 = r1
        L26:
            if (r2 == 0) goto L33
            com.tencent.mm.plugin.finder.live.plugin.i r4 = r3.W0(r0)
            com.tencent.mm.plugin.finder.live.plugin.ka r4 = (com.tencent.mm.plugin.finder.live.plugin.ka) r4
            if (r4 == 0) goto L33
            r4.K0(r1)
        L33:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.s9.x1(boolean):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
        ld2.u.n(this, null, null, new o9(this, null), 3, null);
    }

    public final TextureView y1() {
        TextureView cameraView;
        vh0.p pVar;
        StringBuilder sb6 = new StringBuilder("getCameraView ");
        th0.q qVarA1 = A1();
        boolean z16 = false;
        if (qVarA1 != null && (pVar = qVarA1.D) != null && pVar.f381735i) {
            z16 = true;
        }
        if (z16) {
            sb6.append("from screenShare");
            cameraView = this.f108235u.f106825e;
        } else {
            sb6.append("from cameraView");
            cameraView = this.f108232r.getCameraView();
        }
        sb6.append(String.valueOf(cameraView.hashCode()));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCoreAnchor", sb6.toString(), null);
        return cameraView;
    }

    public final int z1() {
        Context context = this.f108231q;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        int rotation = ((Activity) context).getWindowManager().getDefaultDisplay().getRotation();
        if (rotation == 0) {
            return 0;
        }
        if (rotation == 1) {
            return 90;
        }
        if (rotation != 2) {
            return rotation != 3 ? 0 : 270;
        }
        return 180;
    }
}
