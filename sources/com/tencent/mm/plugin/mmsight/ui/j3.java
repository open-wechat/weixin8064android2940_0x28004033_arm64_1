package com.tencent.mm.plugin.mmsight.ui;

import android.graphics.Point;
import android.hardware.Camera;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import java.util.List;

/* loaded from: classes13.dex */
public class j3 implements h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SightCaptureUI f140554a;

    public j3(SightCaptureUI sightCaptureUI) {
        this.f140554a = sightCaptureUI;
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.h0
    public void a() {
        v63.n nVar;
        SightCaptureUI sightCaptureUI = this.f140554a;
        if (sightCaptureUI.f140428h == 0 || (nVar = sightCaptureUI.f140431m) == null || !nVar.f379411i) {
            return;
        }
        TextView textView = sightCaptureUI.F;
        if (textView != null && sightCaptureUI.f140427g) {
            textView.animate().alpha(0.0f).setDuration(100L).setListener(new n2(sightCaptureUI)).start();
        }
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TestCaptureUiEvent", "onLongPress %s", c4.b(true));
        w63.m mVar = sightCaptureUI.f140432n;
        if (mVar == null) {
            return;
        }
        mVar.t();
        c4.b(true);
        sightCaptureUI.Z6(6);
        if (sightCaptureUI.f140432n.t() == w63.l.Stop) {
            int iV6 = sightCaptureUI.V6();
            sightCaptureUI.f140438q1 = iV6;
            if (iV6 < 0) {
                sightCaptureUI.S6();
                return;
            }
        } else if (sightCaptureUI.f140438q1 < 0) {
            sightCaptureUI.S6();
            return;
        }
        sightCaptureUI.Z6(2);
        v63.n nVar2 = sightCaptureUI.f140431m;
        if (nVar2 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightCamera", "switchToVideoFocusMode", null);
            vn.d1 d1Var = nVar2.f379410h;
            if (d1Var != null && nVar2.f379411i) {
                try {
                    Camera.Parameters parametersC = d1Var.c();
                    List<String> supportedFocusModes = parametersC.getSupportedFocusModes();
                    if (supportedFocusModes != null && supportedFocusModes.contains("continuous-video")) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightCameraSetting", "support continuous video", null);
                        parametersC.setFocusMode("continuous-video");
                    }
                    nVar2.f379410h.f(parametersC);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightCamera", "switchToVideoFocusMode error: %s", e16.getMessage());
                }
            }
        }
        if (sightCaptureUI.W.f140026s) {
            sightCaptureUI.K.c(sightCaptureUI.f140429i.f66757h);
        }
        sightCaptureUI.f140434p.i(0, 100, (sightCaptureUI.f140429i.f66757h * 1000) - 500, 0, new p2(sightCaptureUI));
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.h0
    public void b() {
        v63.n nVar;
        SightCaptureUI sightCaptureUI = this.f140554a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "onPressDown, currentStatus: %s", Integer.valueOf(sightCaptureUI.f140428h));
        if (sightCaptureUI.f140428h == 0 || (nVar = sightCaptureUI.f140431m) == null || !nVar.f379411i) {
            return;
        }
        int[] iArr = new int[2];
        sightCaptureUI.f140434p.getLocationOnScreen(iArr);
        v63.n nVar2 = sightCaptureUI.f140431m;
        int i16 = iArr[1];
        if (nVar2.f379407e <= 0) {
            Point pointH = oj.h(com.tencent.mm.sdk.platformtools.a3.f181960a);
            int i17 = pointH.y;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightCamera", "calcScrollZoomStep, recordButtonTopLocation: %s, screenSize: %s", Integer.valueOf(i16), pointH);
            if (i17 / 2 < i16) {
                try {
                    vn.d1 d1Var = nVar2.f379410h;
                    if (d1Var != null) {
                        int maxZoom = d1Var.c().getMaxZoom();
                        int i18 = ((int) (maxZoom / ((i16 / 3.0d) / 10))) + 1;
                        nVar2.f379407e = i18;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightCamera", "scrollSmallZoomStep: %s, maxZoom: %s", Integer.valueOf(i18), Integer.valueOf(maxZoom));
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMSightCamera", "calcScrollZoomStep error: %s", e16.getMessage());
                }
            }
        }
        if (sightCaptureUI.f140425e == 0) {
            sightCaptureUI.f140438q1 = sightCaptureUI.V6();
        }
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.h0
    public void c() {
        Object[] objArr = new Object[3];
        boolean z16 = x8.f182599a;
        objArr[0] = c4.b(true);
        SightCaptureUI sightCaptureUI = this.f140554a;
        w63.m mVar = sightCaptureUI.f140432n;
        objArr[1] = mVar;
        objArr[2] = Long.valueOf(mVar != null ? mVar.n() : 0L);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TestCaptureUiEvent", "onLongPressFinish %s, recorder: %s, recordTime: %s", objArr);
        int i16 = sightCaptureUI.f140425e;
        if (i16 == 0) {
            w63.m mVar2 = sightCaptureUI.f140432n;
            if (mVar2 == null || mVar2.n() > 1000 || sightCaptureUI.f140432n.t() != w63.l.Start) {
                sightCaptureUI.W6();
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "video record too short, cancel and convert to takepicture", null);
            sightCaptureUI.f140432n.cancel();
            if (sightCaptureUI.f140425e == 0) {
                SightCaptureUI.K6(sightCaptureUI);
                return;
            }
            return;
        }
        if (i16 == 1) {
            Object[] objArr2 = new Object[2];
            w63.m mVar3 = sightCaptureUI.f140432n;
            objArr2[0] = mVar3 == null ? "null" : mVar3.getClass().getSimpleName();
            w63.m mVar4 = sightCaptureUI.f140432n;
            objArr2[1] = Long.valueOf(mVar4 == null ? -1L : mVar4.n());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TestCaptureUiEvent", "onLongPressFinish, MODE_SIGHT, recorder=%s, recordTime=%d", objArr2);
            w63.m mVar5 = sightCaptureUI.f140432n;
            if ((mVar5 == null || mVar5.n() > 1000) && sightCaptureUI.f140432n != null) {
                sightCaptureUI.W6();
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "video record too short", null);
            co.a.makeText(sightCaptureUI, R.string.gw8, 1).show();
            sightCaptureUI.T6();
        }
    }
}
