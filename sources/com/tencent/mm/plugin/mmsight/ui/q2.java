package com.tencent.mm.plugin.mmsight.ui;

import android.os.SystemClock;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mmsight.SightParams;
import com.tencent.mm.plugin.mmsight.ui.cameraglview.MMSightCameraGLSurfaceView;
import com.tencent.mm.plugin.video.ObservableTextureView;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;

/* loaded from: classes13.dex */
public class q2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f140609d;

    /* renamed from: e */
    public final /* synthetic */ SightCaptureUI f140610e;

    public q2(SightCaptureUI sightCaptureUI, long j16) {
        this.f140610e = sightCaptureUI;
        this.f140609d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "connect cost %sms", Long.valueOf(SystemClock.elapsedRealtime() - this.f140609d));
        SightCaptureUI sightCaptureUI = this.f140610e;
        v63.w.e(sightCaptureUI.W.f140016f, v63.v.MMSightCameraConfig);
        sightCaptureUI.setSelfNavigationBarColor(-637534208);
        sightCaptureUI.setSelfNavigationBarVisible(8);
        if (sightCaptureUI.W == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SightCaptureUI", "sightParams error!", null);
            return;
        }
        int iC = vn.i.c();
        sightCaptureUI.f140430l1 = iC;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "initOnCreate, numCamera: %s", Integer.valueOf(iC));
        sightCaptureUI.f140455y0 = new eo.e(sightCaptureUI);
        SightParams sightParams = sightCaptureUI.W;
        sightCaptureUI.f140427g = sightParams.f140021n;
        int i16 = sightParams.f140015e;
        sightCaptureUI.f140426f = i16;
        sightCaptureUI.M = i16 == 2;
        w63.y.f389387b.f389388a = sightParams;
        int i17 = sightParams.f140014d;
        sightCaptureUI.f140425e = i17;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "SightCaptureUI onCreate, captureMode: %s, showHint: %s, defaultCamera: %s, scene: %s", Integer.valueOf(i17), Boolean.valueOf(sightCaptureUI.f140427g), Integer.valueOf(sightCaptureUI.f140426f), Integer.valueOf(sightCaptureUI.W.f140022o));
        VideoTransPara videoTransPara = sightCaptureUI.W.f140016f;
        sightCaptureUI.f140429i = videoTransPara;
        if (videoTransPara == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SightCaptureUI", "SightCaptureUI onCreate, cannot get videoParams", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "SightCaptureUI onCreate, videoParams: %s", videoTransPara);
        sightCaptureUI.getWindow().addFlags(2097280);
        if (eo.h.c(19)) {
            sightCaptureUI.getWindow().setFlags(201327616, 201327616);
            s63.d.f352260a = true;
            com.tencent.mm.ui.t0.a(sightCaptureUI, false);
        } else {
            sightCaptureUI.getWindow().setFlags(1024, 1024);
            s63.d.f352260a = false;
        }
        sightCaptureUI.getWindow().addFlags(67108864);
        v63.d dVar = new v63.d(sightCaptureUI, 2);
        sightCaptureUI.Y = dVar;
        dVar.f379358g = sightCaptureUI;
        dVar.enable();
        sightCaptureUI.f140447v = (ViewGroup) sightCaptureUI.findViewById(R.id.chs);
        sightCaptureUI.f140449w = (ViewGroup) sightCaptureUI.findViewById(R.id.cij);
        sightCaptureUI.A = (CameraFrontSightView) sightCaptureUI.findViewById(R.id.gfh);
        sightCaptureUI.f140433o = (ObservableTextureView) sightCaptureUI.findViewById(R.id.l4r);
        sightCaptureUI.f140434p = (MMSightRecordButton) sightCaptureUI.findViewById(R.id.los);
        sightCaptureUI.f140441s = sightCaptureUI.findViewById(R.id.mwp);
        sightCaptureUI.f140443t = sightCaptureUI.findViewById(R.id.mwn);
        sightCaptureUI.f140437q = (ImageView) sightCaptureUI.findViewById(R.id.mwg);
        sightCaptureUI.f140439r = (ImageView) sightCaptureUI.findViewById(R.id.mwh);
        sightCaptureUI.f140445u = sightCaptureUI.findViewById(R.id.bz7);
        sightCaptureUI.B = (ViewGroup) sightCaptureUI.findViewById(R.id.p02);
        TextView textView = (TextView) sightCaptureUI.findViewById(R.id.b6r);
        sightCaptureUI.F = textView;
        int i18 = sightCaptureUI.f140425e;
        if (i18 == 2) {
            textView.setText(R.string.gw5);
        } else if (i18 == 1) {
            textView.setText(R.string.gw6);
        } else if (i18 == 0) {
            textView.setText(R.string.gw4);
        }
        sightCaptureUI.I = (VideoPlayerTextureView) sightCaptureUI.findViewById(R.id.l27);
        ImageView imageView = (ImageView) sightCaptureUI.findViewById(R.id.ntp);
        sightCaptureUI.f140451x = imageView;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        int iP = layoutParams.topMargin;
        if (oj.u(sightCaptureUI.getContext(), false)) {
            iP += oj.p(sightCaptureUI.getContext());
        }
        layoutParams.setMargins(layoutParams.leftMargin, iP, layoutParams.rightMargin, layoutParams.bottomMargin);
        sightCaptureUI.f140451x.setLayoutParams(layoutParams);
        ImageView imageView2 = (ImageView) sightCaptureUI.findViewById(R.id.d6l);
        sightCaptureUI.f140454y = imageView2;
        imageView2.setOnClickListener(new i3(sightCaptureUI));
        if (!sightCaptureUI.W.f140025r) {
            sightCaptureUI.f140454y.setVisibility(8);
        }
        sightCaptureUI.C = (ImageView) sightCaptureUI.findViewById(R.id.nxo);
        sightCaptureUI.D = (MMSightCameraGLSurfaceView) sightCaptureUI.findViewById(R.id.d4k);
        sightCaptureUI.G = (MMSightCaptureTouchView) sightCaptureUI.findViewById(R.id.j98);
        sightCaptureUI.H = sightCaptureUI.findViewById(R.id.lq0);
        sightCaptureUI.K = (MMSightTopCountdownCoverView) sightCaptureUI.findViewById(R.id.ofi);
        if (oj.u(sightCaptureUI.getContext(), false)) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) sightCaptureUI.K.getLayoutParams();
            layoutParams2.height = oj.p(sightCaptureUI.getContext()) + sightCaptureUI.getContext().getResources().getDimensionPixelSize(R.dimen.a62);
            sightCaptureUI.K.setLayoutParams(layoutParams2);
        }
        sightCaptureUI.E = new z63.b(sightCaptureUI.D);
        if (sightCaptureUI.f140427g) {
            sightCaptureUI.F.setVisibility(0);
        } else {
            sightCaptureUI.F.setVisibility(8);
        }
        int iB = is4.a.b(sightCaptureUI.getContext(), 120);
        sightCaptureUI.A.b(iB, iB);
        if (eo.h.c(19)) {
            int iMax = Math.max(nk.c(sightCaptureUI), nk.g(sightCaptureUI));
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) sightCaptureUI.f140434p.getLayoutParams();
            marginLayoutParams.bottomMargin += iMax;
            sightCaptureUI.f140434p.setLayoutParams(marginLayoutParams);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) sightCaptureUI.f140445u.getLayoutParams();
            marginLayoutParams2.bottomMargin += iMax;
            sightCaptureUI.f140445u.setLayoutParams(marginLayoutParams2);
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) sightCaptureUI.f140437q.getLayoutParams();
            marginLayoutParams3.bottomMargin += iMax;
            sightCaptureUI.f140437q.setLayoutParams(marginLayoutParams3);
            ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) sightCaptureUI.f140454y.getLayoutParams();
            marginLayoutParams4.bottomMargin += iMax;
            sightCaptureUI.f140454y.setLayoutParams(marginLayoutParams4);
            ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) sightCaptureUI.f140441s.getLayoutParams();
            marginLayoutParams5.bottomMargin += iMax;
            sightCaptureUI.f140441s.setLayoutParams(marginLayoutParams5);
        }
        int i19 = sightCaptureUI.f140425e;
        if (i19 == 1 || i19 == 0) {
            sightCaptureUI.f140434p.setLongPressCallback(new j3(sightCaptureUI));
            sightCaptureUI.f140434p.setErrorPressCallback(new k3(sightCaptureUI));
            sightCaptureUI.f140434p.setLongPressScrollCallback(new l3(sightCaptureUI));
        }
        int i26 = sightCaptureUI.f140425e;
        if (i26 == 0 || i26 == 2) {
            sightCaptureUI.f140434p.setSimpleTapCallback(new m3(sightCaptureUI));
        }
        if (sightCaptureUI.f140430l1 > 1) {
            sightCaptureUI.f140451x.setOnClickListener(new n3(sightCaptureUI));
        } else {
            sightCaptureUI.f140451x.setVisibility(8);
        }
        sightCaptureUI.f140439r.setOnClickListener(new f2(sightCaptureUI));
        sightCaptureUI.f140437q.setOnClickListener(new g2(sightCaptureUI));
        sightCaptureUI.f140445u.setOnClickListener(new h2(sightCaptureUI));
        sightCaptureUI.G.setTouchCallback(new i2(sightCaptureUI));
        sightCaptureUI.Z6(0);
        sightCaptureUI.T6();
        sightCaptureUI.f140453x1 = Boolean.TRUE;
    }
}
