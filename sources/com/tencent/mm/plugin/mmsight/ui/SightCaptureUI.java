package com.tencent.mm.plugin.mmsight.ui;

import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.HardCoderSystemEvent;
import com.tencent.mm.autogen.events.PhotoEditOperationEvent;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mmsight.SightParams;
import com.tencent.mm.plugin.mmsight.model.CaptureMMProxy;
import com.tencent.mm.plugin.mmsight.ui.cameraglview.MMSightCameraGLSurfaceView;
import com.tencent.mm.plugin.video.ObservableTextureView;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.vfs.w6;
import dl.ih;
import java.util.ArrayList;
import java.util.Collections;
import wq4.e74;

@tw4.a(3)
/* loaded from: classes13.dex */
public class SightCaptureUI extends MMActivity implements f50.j, w63.k {
    public static final /* synthetic */ int H1 = 0;
    public CameraFrontSightView A;
    public ViewGroup B;
    public String B1;
    public ImageView C;
    public String C1;
    public MMSightCameraGLSurfaceView D;
    public boolean D1;
    public z63.b E;
    public Bundle E1;
    public TextView F;
    public MMSightCaptureTouchView G;
    public View H;
    public VideoPlayerTextureView I;

    /* renamed from: J, reason: collision with root package name */
    public VideoSeekBarEditorView f140424J;
    public MMSightTopCountdownCoverView K;
    public a2 L;
    public byte[] P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public byte[] U;
    public int V;
    public SightParams W;
    public v63.d Y;

    /* renamed from: i, reason: collision with root package name */
    public VideoTransPara f140429i;

    /* renamed from: m, reason: collision with root package name */
    public v63.n f140431m;

    /* renamed from: n, reason: collision with root package name */
    public w63.m f140432n;

    /* renamed from: o, reason: collision with root package name */
    public ObservableTextureView f140433o;

    /* renamed from: p, reason: collision with root package name */
    public MMSightRecordButton f140434p;

    /* renamed from: q, reason: collision with root package name */
    public ImageView f140437q;

    /* renamed from: r, reason: collision with root package name */
    public ImageView f140439r;

    /* renamed from: r1, reason: collision with root package name */
    public de5.c f140440r1;

    /* renamed from: s, reason: collision with root package name */
    public View f140441s;

    /* renamed from: t, reason: collision with root package name */
    public View f140443t;

    /* renamed from: u, reason: collision with root package name */
    public View f140445u;

    /* renamed from: v, reason: collision with root package name */
    public ViewGroup f140447v;

    /* renamed from: w, reason: collision with root package name */
    public ViewGroup f140449w;

    /* renamed from: x, reason: collision with root package name */
    public ImageView f140451x;

    /* renamed from: y, reason: collision with root package name */
    public ImageView f140454y;

    /* renamed from: y0, reason: collision with root package name */
    public eo.e f140455y0;

    /* renamed from: y1, reason: collision with root package name */
    public Point f140456y1;

    /* renamed from: z, reason: collision with root package name */
    public SurfaceTexture f140457z;

    /* renamed from: e, reason: collision with root package name */
    public int f140425e = 1;

    /* renamed from: f, reason: collision with root package name */
    public int f140426f = 2;

    /* renamed from: g, reason: collision with root package name */
    public boolean f140427g = true;

    /* renamed from: h, reason: collision with root package name */
    public int f140428h = -1;
    public boolean M = true;
    public e74 N = new e74();
    public final or4.k X = new or4.k(com.tencent.mm.sdk.platformtools.a3.f181960a);
    public boolean Z = false;

    /* renamed from: p0, reason: collision with root package name */
    public boolean f140435p0 = false;

    /* renamed from: x0, reason: collision with root package name */
    public boolean f140452x0 = false;

    /* renamed from: l1, reason: collision with root package name */
    public int f140430l1 = 0;

    /* renamed from: p1, reason: collision with root package name */
    public boolean f140436p1 = false;

    /* renamed from: q1, reason: collision with root package name */
    public int f140438q1 = 0;

    /* renamed from: s1, reason: collision with root package name */
    public long f140442s1 = -1;

    /* renamed from: t1, reason: collision with root package name */
    public long f140444t1 = -1;

    /* renamed from: u1, reason: collision with root package name */
    public boolean f140446u1 = false;

    /* renamed from: v1, reason: collision with root package name */
    public boolean f140448v1 = false;

    /* renamed from: w1, reason: collision with root package name */
    public String f140450w1 = "";

    /* renamed from: x1, reason: collision with root package name */
    public Boolean f140453x1 = Boolean.FALSE;

    /* renamed from: z1, reason: collision with root package name */
    public final IListener f140458z1 = new IListener<HardCoderSystemEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.mmsight.ui.SightCaptureUI.2
        {
            this.__eventId = -637576831;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) throws Throwable {
            ih ihVar;
            HardCoderSystemEvent hardCoderSystemEvent = (HardCoderSystemEvent) iEvent;
            if (hardCoderSystemEvent == null || (ihVar = hardCoderSystemEvent.f51779g) == null) {
                return false;
            }
            Integer numValueOf = Integer.valueOf(ihVar.f213152a);
            SightCaptureUI sightCaptureUI = SightCaptureUI.this;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "summerhardcoder system event [%s] backCamera[%s]", numValueOf, Boolean.valueOf(sightCaptureUI.M));
            if (ihVar.f213152a != 1 || !sightCaptureUI.M) {
                return false;
            }
            sightCaptureUI.X6();
            return false;
        }
    };
    public final Runnable A1 = new c3(this);
    public final Runnable F1 = new d3(this);
    public final com.tencent.mm.pluginsdk.ui.tools.r3 G1 = new g3(this);

    /* JADX WARN: Finally extract failed */
    public static void K6(SightCaptureUI sightCaptureUI) {
        v63.n nVar = sightCaptureUI.f140431m;
        if (nVar == null || !nVar.f379411i || sightCaptureUI.Y == null || sightCaptureUI.f140436p1) {
            return;
        }
        long j16 = sightCaptureUI.f140444t1;
        if (j16 >= 0) {
            boolean z16 = x8.f182599a;
            if (SystemClock.elapsedRealtime() - j16 < 300) {
                return;
            }
        }
        sightCaptureUI.f140436p1 = true;
        TextView textView = sightCaptureUI.F;
        if (textView != null && sightCaptureUI.f140427g) {
            textView.setVisibility(8);
        }
        int i16 = sightCaptureUI.f140428h;
        sightCaptureUI.Z6(7);
        sightCaptureUI.f140434p.setTouchEnable(false);
        boolean zC = sightCaptureUI.Y.c();
        sightCaptureUI.f140452x0 = zC;
        sightCaptureUI.U = null;
        sightCaptureUI.V = -1;
        v63.n nVar2 = sightCaptureUI.f140431m;
        l2 l2Var = new l2(sightCaptureUI, i16);
        int iA = sightCaptureUI.Y.a();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightCamera", "takePicture, callback: %s, currentFrameData: %s, isLandscape: %s, degree: %s", l2Var, nVar2.K, Boolean.valueOf(zC), Integer.valueOf(iA));
        if (nVar2.K != null) {
            try {
                try {
                    nVar2.L = true;
                    Point point = new Point();
                    Point point2 = nVar2.f379422w;
                    if (point2 != null) {
                        point.x = point2.x;
                        point.y = point2.y;
                    } else if (nVar2.f379423x == null || !nVar2.f379424y) {
                        v63.g0 g0Var = nVar2.f379408f;
                        point.x = g0Var.f379380c;
                        point.y = g0Var.f379379b;
                    } else {
                        Point point3 = nVar2.f379421v;
                        point.x = point3.x;
                        point.y = point3.y;
                    }
                    byte[] bArrM = w63.x.f389385d.m(Integer.valueOf(nVar2.K.length));
                    System.arraycopy(nVar2.K, 0, bArrM, 0, nVar2.K.length);
                    l2Var.a(bArrM, point.x, point.y, nVar2.f379413n.f384826b, iA);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMSightCamera", "takePicture error: %s", e16.getMessage());
                    nVar2.L = false;
                    l2Var.a(null, 0, 0, -1, 0);
                }
                nVar2.L = false;
            } catch (Throwable th6) {
                nVar2.L = false;
                throw th6;
            }
        } else {
            l2Var.a(null, 0, 0, -1, 0);
        }
        boolean z17 = x8.f182599a;
        sightCaptureUI.f140444t1 = SystemClock.elapsedRealtime();
    }

    public static void L6(SightCaptureUI sightCaptureUI) throws Resources.NotFoundException {
        sightCaptureUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "setRevertAndSendBtnPos", null);
        if (sightCaptureUI.f140454y.getVisibility() == 8) {
            sightCaptureUI.G.setVisibility(8);
        } else {
            sightCaptureUI.G.setVisibility(0);
        }
        Point pointF = s63.d.f(sightCaptureUI);
        int dimensionPixelSize = sightCaptureUI.getResources().getDimensionPixelSize(R.dimen.a5y);
        int dimensionPixelSize2 = sightCaptureUI.getResources().getDimensionPixelSize(R.dimen.f37380a60);
        sightCaptureUI.f140434p.getX();
        float f16 = dimensionPixelSize2;
        float f17 = dimensionPixelSize / 2.0f;
        sightCaptureUI.f140437q.setTranslationX(((pointF.x / 2.0f) - f16) - f17);
        sightCaptureUI.f140439r.setTranslationX(((-pointF.x) / 2.0f) + f16 + f17);
        sightCaptureUI.f140437q.setEnabled(false);
        sightCaptureUI.f140439r.setEnabled(false);
    }

    public static void M6(SightCaptureUI sightCaptureUI) {
        sightCaptureUI.f140437q.animate().translationX(0.0f).setDuration(200L).setListener(new a3(sightCaptureUI)).start();
        sightCaptureUI.f140439r.animate().translationX(0.0f).setDuration(200L).setListener(new b3(sightCaptureUI)).start();
    }

    public final String N6(String str, boolean z16) {
        boolean z17 = CaptureMMProxy.getInstance().getBoolean(com.tencent.mm.storage.y2.USERINFO_WEIXIN_CAMERASAVEIMAGE_STATE_BOOLEAN, true);
        boolean z18 = CaptureMMProxy.getInstance().getBoolean(com.tencent.mm.storage.y2.USERINFO_WEIXIN_CAMERASAVEVIDEO_STATE_BOOLEAN, true);
        String strG = z16 ? s63.d.g("jpg") : s63.d.h("mp4");
        if ((z17 && z16) || (z18 && !z16)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "auto save src %s dest %s state %s %s", str, strG, Boolean.valueOf(z17), Boolean.valueOf(z18));
            w6.c(str, strG);
            mt4.c.f(strG, this);
        }
        return strG;
    }

    public final void O6() {
        if (CaptureMMProxy.getInstance().getInt(com.tencent.mm.storage.y2.USERINFO_LOCAL_SIGHT_DEBUGINFO_INT_SYNC, 0) == 1) {
            TextView textView = (TextView) findViewById(R.id.oyh);
            textView.setVisibility(8);
            textView.setText("");
        }
    }

    public final void P6(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "[clearPhotoEditCache] isDelete:%s mLastEditPhotoPath:%s mRawEditPhotoPath:%s", Boolean.valueOf(z16), this.C1, this.B1);
        if (!x8.K0(this.C1) && z16) {
            w6.h(this.C1);
        }
        if (!x8.K0(this.B1)) {
            w6.h(this.B1);
        }
        this.C1 = null;
        this.B1 = null;
        PhotoEditOperationEvent photoEditOperationEvent = new PhotoEditOperationEvent();
        photoEditOperationEvent.f51964g.getClass();
        photoEditOperationEvent.e();
    }

    public final void Q6() {
        ObservableTextureView observableTextureView = this.f140433o;
        if (observableTextureView != null) {
            observableTextureView.setTextureChangeCallback(null);
        }
        v63.n nVar = this.f140431m;
        if (nVar != null) {
            this.M = nVar.Q;
            nVar.b();
            this.f140442s1 = -1L;
            this.f140444t1 = -1L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean R6(boolean r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 599
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mmsight.ui.SightCaptureUI.R6(boolean):boolean");
    }

    public final void S6() {
        this.f140448v1 = true;
        Z6(8);
        w63.m mVar = this.f140432n;
        if (mVar != null) {
            try {
                mVar.cancel();
                this.f140432n = null;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SightCaptureUI", e16, "", new Object[0]);
            }
        }
    }

    public final void T6() {
        Z6(0);
        this.f140438q1 = 0;
        this.f140436p1 = false;
        this.f140448v1 = false;
        VideoPlayerTextureView videoPlayerTextureView = this.I;
        if (videoPlayerTextureView != null) {
            videoPlayerTextureView.stop();
            this.I.setVideoCallback(null);
            try {
                ViewGroup.LayoutParams layoutParams = this.I.getLayoutParams();
                this.f140447v.removeView(this.I);
                this.f140447v.addView(this.I, 0, layoutParams);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SightCaptureUI", "clearVideoPlayViewContent, error: %s", e16.getMessage());
            }
        }
        a2 a2Var = this.L;
        if (a2Var != null) {
            a2Var.e();
            this.L = null;
        }
        MMSightCameraGLSurfaceView mMSightCameraGLSurfaceView = this.D;
        if (mMSightCameraGLSurfaceView != null) {
            mMSightCameraGLSurfaceView.setVisibility(0);
        }
        this.C.setImageBitmap(null);
        Q6();
        v63.n nVar = new v63.n(this.f140429i, this.W.f140022o);
        this.f140431m = nVar;
        v63.o oVar = this.E.f442061a;
        if (oVar != null) {
            ((ArrayList) nVar.A).add(oVar);
        }
        this.K.setVisibility(8);
        if (!this.f140431m.f(this, this.M)) {
            Z6(8);
            return;
        }
        if (this.f140433o.isAvailable()) {
            SurfaceTexture surfaceTexture = this.f140433o.getSurfaceTexture();
            this.f140457z = surfaceTexture;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "surface already available, directly set local surface: %s", surfaceTexture);
            if (R6(false)) {
                Z6(1);
            } else {
                Z6(8);
            }
        } else {
            this.f140433o.setTextureChangeCallback(new o2(this));
        }
        TextView textView = this.F;
        if (textView != null && this.f140427g) {
            textView.setAlpha(1.0f);
            this.F.setVisibility(0);
        }
        v63.d dVar = this.Y;
        dVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DeviceOrientationListener", "reset", null);
        dVar.f379356e = -1;
        dVar.f379355d = -1;
        this.Z = false;
        this.f140435p0 = false;
    }

    public final void U6() {
        if (CaptureMMProxy.getInstance().getInt(com.tencent.mm.storage.y2.USERINFO_LOCAL_SIGHT_DEBUGINFO_INT_SYNC, 0) == 1) {
            StringBuilder sb6 = new StringBuilder("test for debug ");
            boolean z16 = x8.f182599a;
            sb6.append(c4.b(true));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", sb6.toString(), null);
            v63.u.f379432a.postDelayed(new w2(this), 2000L);
        }
    }

    public final int V6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "startRecordImpl", null);
        int iY = this.f140432n.y(this.f140431m.c(), this.Y.c(), this.Y.a());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "startRecordImpl ret: %d", Integer.valueOf(iY));
        if (iY >= 0) {
            this.f140431m.m(v63.l.Recording);
        }
        return iY;
    }

    public final void W6() {
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.SightCaptureUI", "stopRecord, currentStatus: %s", Integer.valueOf(this.f140428h));
        if (this.f140428h == 2) {
            Z6(7);
            this.f140434p.setTouchEnable(false);
            if (this.W.f140026s) {
                this.K.b();
            }
            this.f140432n.g(new s2(this, this.f140431m.e(), this.f140431m.d()));
        }
    }

    public final void X6() throws Throwable {
        w63.m mVar;
        long j16 = this.f140442s1;
        if (j16 > 0) {
            boolean z16 = x8.f182599a;
            if (SystemClock.elapsedRealtime() - j16 <= 500) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "switchCameraClick, switch camera too frequently!!! ignore", null);
                return;
            }
        }
        boolean z17 = x8.f182599a;
        c4.b(true);
        O6();
        this.Z = true;
        int i16 = this.f140428h;
        if (i16 == 2) {
            w63.m mVar2 = this.f140432n;
            if (mVar2 == null || !mVar2.j()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "switchCameraClick, not write camera data!", null);
            } else {
                Object[] objArr = new Object[2];
                objArr[0] = Integer.valueOf(this.f140428h);
                w63.m mVar3 = this.f140432n;
                objArr[1] = mVar3 != null ? mVar3.t() : "";
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "switchCameraOnRecord, currentStatus: %s, mediaRecorder.status: %s", objArr);
                if (this.f140428h == 2 && (mVar = this.f140432n) != null && mVar.t() == w63.l.Start) {
                    this.f140432n.pause();
                    this.f140431m.p(this, this.f140457z, false);
                    v63.n nVar = this.f140431m;
                    this.M = nVar.Q;
                    z63.b bVar = this.E;
                    if (bVar != null) {
                        bVar.b(nVar.e(), this.f140431m.d(), this.f140431m.c());
                    }
                    if (this.f140432n.t() != w63.l.Pause) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SightCaptureUI", "switchCameraOnRecord, recorder status error: %s", this.f140432n.t());
                    } else {
                        int iE = this.f140431m.e();
                        int iD = this.f140431m.d();
                        int iC = this.f140431m.c();
                        Point pointM = this.f140432n.m();
                        int iX = this.f140432n.x();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "switchCameraOnRecord, newPreviewSize: [%s, %s], oldPreviewSize: [%s], newOrientation: %s, oldOrientation: %s", Integer.valueOf(iE), Integer.valueOf(iD), pointM, Integer.valueOf(iC), Integer.valueOf(iX));
                        if (iX != iC || pointM.x != iE || pointM.y != iD) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SightCaptureUI", "error oldOrientation! after switch, size or orientation not match", null);
                        }
                        w63.m mVar4 = this.f140432n;
                        int iE2 = this.f140431m.e();
                        int iD2 = this.f140431m.d();
                        Point point = this.f140431m.f379421v;
                        mVar4.r(iE2, iD2, point.x, point.y);
                        w63.m mVar5 = this.f140432n;
                        Point point2 = this.f140431m.f379421v;
                        mVar5.l(iC, point2.x, point2.y);
                    }
                }
                this.f140435p0 = true;
            }
        } else if (i16 == 1) {
            Z6(6);
            if (R6(true)) {
                Z6(1);
            }
        }
        U6();
        this.f140442s1 = SystemClock.elapsedRealtime();
    }

    public final String Y6(int i16) {
        return i16 == -1 ? "CAPTURE_STATE_BINGDING" : i16 == 0 ? "CAPTURE_STATE_INIT" : i16 == 1 ? "CAPTURE_STATE_CAPTURING" : i16 == 2 ? "CAPTURE_STATE_RECORDING" : i16 == 3 ? "CAPTURE_STATE_PREVIEW_PICTURE" : i16 == 4 ? "CAPTURE_STATE_PREVIEW_VIDEO" : i16 == 6 ? "CAPTURE_STATE_SUPERMAN" : i16 == 7 ? "CAPTURE_STATE_WAIT_TO_PREVIEW" : i16 == 8 ? "CAPTURE_STATE_INIT_ERROR" : i16 == 9 ? "CAPTURE_STATE_STOP_ERROR" : "UNKNOW";
    }

    public final void Z6(int i16) {
        MMSightCameraGLSurfaceView mMSightCameraGLSurfaceView;
        z63.c cVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "pre state %s %s update state %s %s", Integer.valueOf(this.f140428h), Y6(this.f140428h), Integer.valueOf(i16), Y6(i16));
        Integer numValueOf = Integer.valueOf(this.f140428h);
        String strY6 = Y6(this.f140428h);
        Integer numValueOf2 = Integer.valueOf(i16);
        String strY62 = Y6(i16);
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TestCaptureUiEvent", "pre state %s %s update state %s %s %s", numValueOf, strY6, numValueOf2, strY62, c4.b(true));
        if (i16 == this.f140428h || this.f140447v == null) {
            return;
        }
        s63.d.x("TIME_RECODER_2_PLAY");
        this.f140428h = i16;
        Runnable runnable = this.A1;
        if (i16 != 7) {
            x3.l(runnable);
        }
        int i17 = this.f140428h;
        if (i17 == 0) {
            this.f140447v.setVisibility(8);
            this.f140454y.setVisibility(8);
            this.f140449w.setVisibility(8);
            this.C.setVisibility(8);
            this.B.setVisibility(0);
            if (this.f140430l1 > 1) {
                this.f140451x.setVisibility(0);
            }
            v63.n nVar = this.f140431m;
            if (nVar != null) {
                nVar.m(v63.l.Preview);
            }
            v63.b.c();
            de5.c cVar2 = this.f140440r1;
            if (cVar2 != null) {
                try {
                    cVar2.cancel(true);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SightCaptureUI", e16, "update to state init, interrupt failed: %s", e16.getMessage());
                }
                this.f140440r1 = null;
                return;
            }
            return;
        }
        if (i17 == 1 || i17 == 2) {
            this.f140447v.setVisibility(0);
            this.f140454y.setVisibility(8);
            this.f140449w.setVisibility(0);
            this.f140449w.setClipChildren(false);
            this.f140437q.setVisibility(8);
            this.f140439r.setVisibility(8);
            View view = this.f140445u;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/mmsight/ui/SightCaptureUI", "updateState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/mmsight/ui/SightCaptureUI", "updateState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f140434p.setVisibility(0);
            this.I.setVisibility(8);
            if (this.f140428h == 1) {
                this.f140434p.f();
            } else {
                this.f140434p.setTouchEnable(true);
                this.f140434p.d();
            }
            View view2 = this.H;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/mmsight/ui/SightCaptureUI", "updateState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/mmsight/ui/SightCaptureUI", "updateState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.C.setVisibility(8);
            this.G.setVisibility(0);
            if (this.f140430l1 > 1) {
                this.f140451x.setVisibility(0);
            }
            this.G.bringToFront();
            this.f140451x.bringToFront();
            O6();
            U6();
            return;
        }
        if (i17 == 4 || i17 == 3) {
            this.f140447v.setVisibility(0);
            this.f140449w.setVisibility(8);
            this.f140449w.setClipChildren(false);
            this.f140437q.setVisibility(0);
            this.f140439r.setVisibility(0);
            View view3 = this.f140445u;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/mmsight/ui/SightCaptureUI", "updateState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/mmsight/ui/SightCaptureUI", "updateState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f140434p.setVisibility(8);
            if (this.f140428h == 3) {
                if (this.W.f140025r) {
                    this.f140454y.setVisibility(0);
                }
                this.C.setVisibility(0);
                this.I.setVisibility(8);
            } else {
                this.C.setVisibility(8);
                this.I.setVisibility(0);
                this.I.setForceScaleFullScreen(true);
                ViewGroup.LayoutParams layoutParams = this.I.getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                this.I.setLayoutParams(layoutParams);
                if (this.f140432n.h() && (mMSightCameraGLSurfaceView = this.E.f442062b) != null && (cVar = mMSightCameraGLSurfaceView.f140505d) != null) {
                    cVar.f442086u = true;
                    mMSightCameraGLSurfaceView.requestRender();
                }
                this.B.setVisibility(8);
            }
            this.G.setVisibility(8);
            return;
        }
        if (i17 == 6) {
            this.f140437q.setVisibility(8);
            this.f140439r.setVisibility(8);
            this.f140454y.setVisibility(8);
            View view4 = this.f140445u;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/mmsight/ui/SightCaptureUI", "updateState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/mmsight/ui/SightCaptureUI", "updateState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f140434p.setVisibility(8);
            return;
        }
        if (i17 == 7) {
            this.f140437q.setVisibility(8);
            this.f140439r.setVisibility(8);
            View view5 = this.f140445u;
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/mmsight/ui/SightCaptureUI", "updateState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/mmsight/ui/SightCaptureUI", "updateState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f140451x.setVisibility(8);
            this.f140454y.setVisibility(8);
            this.f140434p.setTouchEnable(false);
            x3.i(runnable, 1500L);
            this.f140434p.c();
            return;
        }
        if (i17 != 8) {
            if (i17 == 9) {
                this.f140437q.setVisibility(8);
                this.f140439r.setVisibility(8);
                this.f140454y.setVisibility(8);
                View view6 = this.f140445u;
                ArrayList arrayList6 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList6.add(0);
                Collections.reverse(arrayList6);
                ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/mmsight/ui/SightCaptureUI", "updateState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(view6, "com/tencent/mm/plugin/mmsight/ui/SightCaptureUI", "updateState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f140451x.setVisibility(8);
                this.f140434p.f();
                this.f140434p.setTouchEnable(false);
                this.f140434p.setEnabled(false);
                co.a.makeText(this, R.string.f48365gw3, 1).show();
                return;
            }
            return;
        }
        this.f140447v.setVisibility(0);
        this.f140449w.setVisibility(0);
        this.f140449w.setClipChildren(false);
        this.f140437q.setVisibility(8);
        this.f140439r.setVisibility(8);
        this.f140454y.setVisibility(8);
        View view7 = this.f140445u;
        ArrayList arrayList7 = new ArrayList();
        ThreadLocal threadLocal6 = je0.c.f279565a;
        arrayList7.add(0);
        Collections.reverse(arrayList7);
        ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/mmsight/ui/SightCaptureUI", "updateState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
        ie0.a.f(view7, "com/tencent/mm/plugin/mmsight/ui/SightCaptureUI", "updateState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (this.f140430l1 > 1) {
            this.f140451x.setVisibility(0);
        }
        this.f140434p.setVisibility(0);
        this.G.setVisibility(0);
        this.I.setVisibility(8);
        View view8 = this.H;
        ArrayList arrayList8 = new ArrayList();
        arrayList8.add(8);
        Collections.reverse(arrayList8);
        ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/plugin/mmsight/ui/SightCaptureUI", "updateState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
        ie0.a.f(view8, "com/tencent/mm/plugin/mmsight/ui/SightCaptureUI", "updateState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.C.setVisibility(8);
        if (this.f140448v1) {
            co.a.makeText(this, R.string.f48364gw2, 1).show();
        } else {
            co.a.makeText(this, R.string.gw7, 1).show();
        }
        this.f140434p.setTouchEnable(false);
        this.f140434p.setEnabled(false);
    }

    @Override // w63.k
    public void b(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "onError: %s", Integer.valueOf(i16));
        if (i16 != 1) {
            return;
        }
        try {
            w63.m mVar = this.f140432n;
            if (mVar != null) {
                mVar.reset();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SightCaptureUI", "onError, reset mediaRecorder error: %s", e16.getMessage());
        }
        Z6(9);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44297k5;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws Throwable {
        super.onActivityResult(i16, i17, intent);
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(i17);
        objArr[2] = Boolean.valueOf(intent == null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "[onActivityResult] requestCode:%s  resultCode:%s data is null?:", objArr);
        if (i16 != 4369) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "[handlePhotoEditResult] resultCode:%s", Integer.valueOf(i17));
        if (i17 != -1 || intent == null || this.f140432n == null) {
            return;
        }
        this.D1 = true;
        this.E1 = intent.getBundleExtra("report_info");
        this.B1 = intent.getStringExtra("raw_photo_path");
        this.C1 = intent.getStringExtra("after_photo_edit");
        boolean z16 = CaptureMMProxy.getInstance().getBoolean(com.tencent.mm.storage.y2.USERINFO_WEIXIN_CAMERASAVEIMAGE_STATE_BOOLEAN, true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "rawEditPhotoPath:%s lastEditPhotoPath:%s imageState:%s", this.B1, this.C1, Boolean.valueOf(z16));
        if (z16) {
            this.f140432n.s(this.C1);
        } else {
            String strI = w6.i("wcf://temp/photoEdited_" + System.currentTimeMillis(), true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "saveFullPath:%s", strI);
            w6.c(this.C1, strI);
            w6.h(this.C1);
            mt4.c.f(this.C1, this);
            this.f140432n.s(strI);
            this.C1 = strI;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        com.tencent.mm.sdk.platformtools.x.F(this.C1, options);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "rawW:%s rawH:%s", Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight));
        Bitmap bitmapQ = com.tencent.mm.sdk.platformtools.x.q(this.C1, options.outHeight, options.outWidth, true, false);
        this.C.setVisibility(0);
        this.C.setImageBitmap(bitmapQ);
        this.D.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001b  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBackPressed() {
        /*
            r5 = this;
            int r0 = r5.f140428h
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "MicroMsg.SightCaptureUI"
            java.lang.String r2 = "onBackPressed %d"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            com.tencent.mm.plugin.mmsight.ui.a2 r0 = r5.L
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L31
            boolean r3 = r0.C
            if (r3 != 0) goto L1d
        L1b:
            r0 = r2
            goto L2e
        L1d:
            boolean r3 = r0.f140489v
            if (r3 == 0) goto L26
            r0.c()
            r0 = r1
            goto L2e
        L26:
            vj.q9 r0 = r0.f140478k
            if (r0 == 0) goto L1b
            boolean r0 = r0.e()
        L2e:
            if (r0 == 0) goto L31
            return
        L31:
            com.tencent.mm.plugin.mmsight.ui.a2 r0 = r5.L
            r3 = 8
            if (r0 == 0) goto L50
            r0.e()
            r0 = 0
            r5.L = r0
            r5.setSelfNavigationBarVisible(r3)
            android.widget.ImageView r0 = r5.f140437q
            r0.setVisibility(r2)
            android.widget.ImageView r0 = r5.f140439r
            r0.setVisibility(r2)
            android.widget.ImageView r0 = r5.f140454y
            r0.setVisibility(r2)
            return
        L50:
            int r0 = r5.f140428h
            r4 = 4
            if (r0 == r4) goto L60
            r4 = 3
            if (r0 == r4) goto L60
            if (r0 == r1) goto L60
            if (r0 == r3) goto L60
            r3 = 9
            if (r0 != r3) goto L61
        L60:
            r2 = r1
        L61:
            if (r2 == 0) goto L70
            super.onBackPressed()
            r0 = -1
            r2 = 2130772175(0x7f0100cf, float:1.714746E38)
            r5.overridePendingTransition(r0, r2)
            r5.P6(r1)
        L70:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mmsight.ui.SightCaptureUI.onBackPressed():void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f140453x1.booleanValue() && eo.h.c(13)) {
            Point point = new Point(configuration.screenWidthDp, configuration.screenHeightDp);
            Point point2 = this.f140456y1;
            if (point2 == null || !point2.equals(point)) {
                this.f140456y1 = point;
                T6();
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        supportRequestWindowFeature(1);
        super.onCreate(bundle);
        SightParams sightParams = (SightParams) getIntent().getParcelableExtra("KEY_SIGHT_PARAMS");
        this.W = sightParams;
        if (sightParams == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SightCaptureUI", "error!!!! sightParams is null!!", null);
            return;
        }
        or4.k kVar = this.X;
        CaptureMMProxy.createProxy(new CaptureMMProxy(kVar));
        kVar.a(new q2(this, SystemClock.elapsedRealtime()));
        this.f140458z1.alive();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "onDestroy", null);
        this.X.d();
        w63.m mVar = this.f140432n;
        if (mVar != null) {
            mVar.u(null);
            this.f140432n.g(null);
            this.f140432n.clear();
        }
        if (!(this.f140428h == -1)) {
            Q6();
            VideoPlayerTextureView videoPlayerTextureView = this.I;
            if (videoPlayerTextureView != null) {
                videoPlayerTextureView.stop();
                this.I.setVideoCallback(null);
            }
            eo.e eVar = this.f140455y0;
            if (eVar != null) {
                eVar.a();
            }
            a2 a2Var = this.L;
            if (a2Var != null) {
                a2Var.e();
                this.L = null;
            }
        }
        v63.d dVar = this.Y;
        if (dVar != null) {
            dVar.disable();
            this.Y.f379358g = null;
            this.Y = null;
        }
        w63.x.f389385d.c();
        this.f140458z1.dead();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) throws Throwable {
        if (vn.v1.f384934b.f384773f == 1 && i16 == 700 && this.M) {
            X6();
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // f50.j
    public void onOrientationChange(int i16) {
        if (this.f140430l1 > 1 && this.f140428h != 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "onOrientationChange: %s", Integer.valueOf(i16));
            if (i16 < 0) {
                return;
            }
            float f16 = (i16 == 90 || i16 == 270) ? i16 == 270 ? 90.0f : -90.0f : i16;
            if (this.f140451x.getRotation() == f16) {
                return;
            }
            this.f140451x.animate().rotation(f16).setDuration(100L).start();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        VideoPlayerTextureView videoPlayerTextureView;
        super.onPause();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "onPause, currentState: %s", Y6(this.f140428h));
        int i16 = this.f140428h;
        if (i16 == 2) {
            W6();
            return;
        }
        if (i16 == 1) {
            Q6();
        } else {
            if (i16 != 4 || (videoPlayerTextureView = this.I) == null) {
                return;
            }
            videoPlayerTextureView.pause();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        z63.c cVar;
        super.onResume();
        setSelfNavigationBarVisible(8);
        Object[] objArr = new Object[2];
        boolean z16 = false;
        objArr[0] = Y6(this.f140428h);
        ObservableTextureView observableTextureView = this.f140433o;
        if (observableTextureView != null && observableTextureView.isAvailable()) {
            z16 = true;
        }
        objArr[1] = Boolean.valueOf(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "onResume, currentState: %s, textureview available: %s", objArr);
        int i16 = this.f140428h;
        if (i16 == 2 || i16 == 1) {
            T6();
            return;
        }
        if (i16 != 4) {
            if (i16 == 3) {
                ObservableTextureView observableTextureView2 = this.f140433o;
                if (observableTextureView2 != null) {
                    observableTextureView2.setTextureChangeCallback(null);
                }
                this.E.a(this.U, this.f140452x0, this.V);
                return;
            }
            return;
        }
        ObservableTextureView observableTextureView3 = this.f140433o;
        if (observableTextureView3 != null) {
            if (observableTextureView3.isAvailable()) {
                MMSightCameraGLSurfaceView mMSightCameraGLSurfaceView = this.E.f442062b;
                if (mMSightCameraGLSurfaceView != null && (cVar = mMSightCameraGLSurfaceView.f140505d) != null) {
                    cVar.f442086u = true;
                    mMSightCameraGLSurfaceView.requestRender();
                }
            } else {
                this.f140433o.setTextureChangeCallback(new h3(this));
            }
        }
        VideoPlayerTextureView videoPlayerTextureView = this.I;
        if (videoPlayerTextureView != null) {
            videoPlayerTextureView.start();
        }
    }
}
