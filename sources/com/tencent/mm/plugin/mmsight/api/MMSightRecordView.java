package com.tencent.mm.plugin.mmsight.api;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Point;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Size;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import bv4.n0;
import com.tencent.mm.feature.sight.api.m;
import com.tencent.mm.media.widget.camerarecordview.preview.CameraPreviewGLSurfaceView;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.api.recordView.MMSightCameraGLSurfaceView;
import com.tencent.mm.sdk.platformtools.m2;
import dn0.a;
import dn0.j;
import dn0.k;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.o;
import ph5.u;
import ph5.v;
import t63.c;
import t63.d;
import t63.f;
import t63.g;
import t63.h;
import ui3.y;
import ui3.z;
import wh3.e;
import wh3.i;
import wh3.l;
import wh3.n;
import wh3.s;
import wm0.b;

/* loaded from: classes13.dex */
public class MMSightRecordView extends FrameLayout {

    /* renamed from: e */
    public static final d f140028e = ((s) ((m) n0.c(m.class))).f392131e;

    /* renamed from: d */
    public g f140029d;

    public MMSightRecordView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        b(context);
    }

    public void a(MotionEvent motionEvent) {
        float fAbs;
        n nVar = (n) this.f140029d;
        nVar.getClass();
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            if (nVar.f392119g <= 0 || SystemClock.elapsedRealtime() - nVar.f392119g >= 400) {
                nVar.c(motionEvent.getX(), motionEvent.getY());
            }
            nVar.f392119g = SystemClock.elapsedRealtime();
            nVar.f392120h = -1.0f;
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 5) {
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 6) {
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 1) {
            nVar.f392120h = -1.0f;
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 2 && motionEvent.getPointerCount() >= 2) {
            try {
                fAbs = Math.abs(motionEvent.getX(0) - motionEvent.getX(1)) + Math.abs(motionEvent.getY(0) - motionEvent.getY(1));
            } catch (Exception e16) {
                m2.e("MicroMsg.AppRecordViewImpl", "pointerDistance error: %s", e16.getMessage());
                fAbs = 0.0f;
            }
            if (fAbs > 0.0f) {
                float f16 = nVar.f392120h;
                if (f16 <= 0.0f) {
                    nVar.f392120h = fAbs;
                } else if (Math.abs(fAbs - f16) > 15) {
                    if (fAbs > nVar.f392120h) {
                        nVar.e();
                    } else {
                        nVar.d();
                    }
                    nVar.f392120h = fAbs;
                }
            }
        }
    }

    public final void b(Context context) {
        ((wh3.m) f140028e).getClass();
        n nVar = new n();
        this.f140029d = nVar;
        o.g(context, "context");
        l lVar = new l(context);
        nVar.f392116d = lVar;
        lVar.setTouchListener(nVar);
        l lVar2 = nVar.f392116d;
        if (lVar2 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
            CameraPreviewGLSurfaceView cameraPreviewGLSurfaceView = new CameraPreviewGLSurfaceView(context, null);
            lVar2.f392103n = cameraPreviewGLSurfaceView;
            cameraPreviewGLSurfaceView.setOnTouchListener(lVar2.f392112w);
            addView(lVar2.f392103n, marginLayoutParams);
            v63.d dVar = new v63.d(context, 2);
            lVar2.f392106q = dVar;
            dVar.enable();
            MMSightCameraGLSurfaceView mMSightCameraGLSurfaceView = new MMSightCameraGLSurfaceView(context);
            lVar2.A = mMSightCameraGLSurfaceView;
            mMSightCameraGLSurfaceView.setBackgroundColor(Color.argb(0, 0, 0, 0));
            addView(lVar2.A, new ViewGroup.MarginLayoutParams(1, 1));
        }
        nVar.f392118f = new VideoTransPara();
    }

    public void c(ByteBuffer byteBuffer, h hVar) {
        MMSightCameraGLSurfaceView mMSightCameraGLSurfaceView;
        l lVar = ((n) this.f140029d).f392116d;
        if (lVar != null) {
            if (hVar == null && byteBuffer == null) {
                com.tencent.mm.plugin.api.recordView.m mVar = lVar.f392113x;
                if (mVar != null) {
                    mVar.f70426d = null;
                    com.tencent.mm.plugin.api.recordView.l lVar2 = new com.tencent.mm.plugin.api.recordView.l(mVar);
                    if (mVar.f70423a.isAlive()) {
                        mVar.f70424b.post(lVar2);
                    }
                    lVar.f392113x = null;
                    MMSightCameraGLSurfaceView mMSightCameraGLSurfaceView2 = lVar.A;
                    if (mMSightCameraGLSurfaceView2 == null) {
                        return;
                    }
                    mMSightCameraGLSurfaceView2.setVisibility(8);
                    return;
                }
                return;
            }
            if (lVar.f392113x == null) {
                lVar.f392113x = new com.tencent.mm.plugin.api.recordView.m();
                lVar.z();
                com.tencent.mm.plugin.api.recordView.m mVar2 = lVar.f392113x;
                if (mVar2 != null) {
                    mVar2.f70426d = new wh3.h(hVar, byteBuffer);
                }
                j jVar = lVar.f392105p;
                Boolean boolValueOf = jVar != null ? Boolean.valueOf(((b) jVar.f215043b).G()) : null;
                o.d(boolValueOf);
                if (!boolValueOf.booleanValue() || (mMSightCameraGLSurfaceView = lVar.A) == null) {
                    return;
                }
                if (mMSightCameraGLSurfaceView.getEglContext() != null) {
                    com.tencent.mm.plugin.api.recordView.m mVar3 = lVar.f392113x;
                    if (mVar3 != null) {
                        mVar3.b(mMSightCameraGLSurfaceView.getEglContext());
                    }
                } else {
                    MMSightCameraGLSurfaceView mMSightCameraGLSurfaceView3 = lVar.A;
                    if (mMSightCameraGLSurfaceView3 != null) {
                        mMSightCameraGLSurfaceView3.setOnEglEnableListener(new i(lVar, mMSightCameraGLSurfaceView));
                    }
                }
                MMSightCameraGLSurfaceView mMSightCameraGLSurfaceView4 = lVar.A;
                if (mMSightCameraGLSurfaceView4 == null) {
                    return;
                }
                mMSightCameraGLSurfaceView4.setVisibility(0);
            }
        }
    }

    public void d(int i16, int i17, int i18, int i19, int i26) {
        l lVar;
        ei3.b bVar;
        n nVar = (n) this.f140029d;
        VideoTransPara videoTransPara = nVar.f392118f;
        if (videoTransPara != null) {
            videoTransPara.f66757h = i16;
        }
        if (videoTransPara != null) {
            videoTransPara.f66756g = i17;
        }
        if (videoTransPara != null) {
            videoTransPara.f66755f = i18;
        }
        if (videoTransPara != null) {
            videoTransPara.f66760n = i19;
        }
        if (videoTransPara != null) {
            videoTransPara.f66761o = i26;
        }
        if (videoTransPara == null || (lVar = nVar.f392116d) == null || (bVar = lVar.f392104o) == null) {
            return;
        }
        bVar.f221611d = videoTransPara;
    }

    public boolean e(float f16) {
        n nVar = (n) this.f140029d;
        float[] fArr = nVar.f392125p;
        if (fArr == null) {
            return false;
        }
        if (fArr.length == 0) {
            return false;
        }
        Integer numValueOf = Integer.valueOf(((u) v.d(fArr)).indexOf(Float.valueOf(f16)));
        o.d(numValueOf);
        if (numValueOf.intValue() < 0) {
            return false;
        }
        l lVar = nVar.f392116d;
        if (lVar != null) {
            lVar.setForceZoomTargetRatio(f16);
        }
        return true;
    }

    public void f() {
        int i16;
        n nVar = (n) this.f140029d;
        float f16 = nVar.f392121i;
        if (f16 > 0.0f && (i16 = nVar.f392122m) > 0) {
            VideoTransPara videoTransPara = nVar.f392118f;
            if (videoTransPara != null) {
                videoTransPara.f66753d = i16;
            }
            if (videoTransPara != null) {
                videoTransPara.f66754e = (int) (i16 / f16);
            }
        }
        l lVar = nVar.f392116d;
        if (lVar != null) {
            VideoTransPara videoTransPara2 = nVar.f392118f;
            o.d(videoTransPara2);
            String str = nVar.f392117e;
            o.d(str);
            Size size = nVar.f392126q;
            CameraPreviewGLSurfaceView cameraPreviewGLSurfaceView = lVar.f392103n;
            o.d(cameraPreviewGLSurfaceView);
            ei3.b bVar = new ei3.b(videoTransPara2, cameraPreviewGLSurfaceView, str);
            lVar.f392104o = bVar;
            j jVar = new j(bVar);
            lVar.f392105p = jVar;
            if (true != jVar.f215059r) {
                jVar.f215059r = true;
            }
            wm0.o oVar = jVar.f215043b;
            ((b) oVar).f393515q = size;
            wh3.b bVar2 = new wh3.b(lVar);
            ((b) oVar).f393508j = true;
            oVar.i(new a(bVar2));
            j jVar2 = lVar.f392105p;
            o.d(jVar2);
            j.i(jVar2, lVar.f392114y, null, new e(lVar), 2, null);
        }
    }

    public boolean g(boolean z16, boolean z17) {
        n nVar = (n) this.f140029d;
        nVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_RECORD_RESULT_MIRROR_BOOLEAN", z16);
        bundle.putBoolean("PARAM_RECORD_MUTED_BOOLEAN", z17);
        l lVar = nVar.f392116d;
        if (lVar == null) {
            return true;
        }
        lVar.l(y.f373219i, bundle);
        return true;
    }

    public int getCameraRotation() {
        l lVar = ((n) this.f140029d).f392116d;
        if (lVar != null) {
            return lVar.getCameraRotation();
        }
        return 0;
    }

    public Bitmap getCurrentFramePicture() {
        l lVar = ((n) this.f140029d).f392116d;
        if (lVar != null) {
            return lVar.getCurrentFramePicture();
        }
        return null;
    }

    public Point getDrawSizePoint() {
        Point drawSizePoint;
        l lVar = ((n) this.f140029d).f392116d;
        return (lVar == null || (drawSizePoint = lVar.getDrawSizePoint()) == null) ? new Point() : drawSizePoint;
    }

    public int getFlashMode() {
        l lVar = ((n) this.f140029d).f392116d;
        if (lVar != null) {
            return lVar.getFlashMode();
        }
        return 0;
    }

    public Point getPictureSize() {
        Point pictureSize;
        l lVar = ((n) this.f140029d).f392116d;
        return (lVar == null || (pictureSize = lVar.getPictureSize()) == null) ? new Point() : pictureSize;
    }

    public Point getPreviewSize() {
        Point previewSize;
        l lVar = ((n) this.f140029d).f392116d;
        return (lVar == null || (previewSize = lVar.getPreviewSize()) == null) ? new Point() : previewSize;
    }

    public float[] getSupportZoomMultiple() {
        l lVar;
        n nVar = (n) this.f140029d;
        if (nVar.f392125p == null && (lVar = nVar.f392116d) != null) {
            nVar.f392125p = lVar.getSupportZoomRatios();
        }
        return nVar.f392125p;
    }

    public String getVideoFilePath() {
        String str = ((n) this.f140029d).f392117e;
        return str == null ? "" : str;
    }

    public Point getVideoSize() {
        Point videoSize;
        l lVar = ((n) this.f140029d).f392116d;
        return (lVar == null || (videoSize = lVar.getVideoSize()) == null) ? new Point() : videoSize;
    }

    public void h(t63.j jVar) {
        n nVar = (n) this.f140029d;
        l lVar = nVar.f392116d;
        if (lVar != null) {
            lVar.setRecordCallback(jVar);
        }
        l lVar2 = nVar.f392116d;
        if (lVar2 != null) {
            z.p(lVar2, y.f373225m, null, 2, null);
        }
    }

    public void i() {
        n nVar = (n) this.f140029d;
        nVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_PREPARE_CAMERA_IGNORE_FLIP_CHECK_BOOLEAN", true);
        l lVar = nVar.f392116d;
        if (lVar != null) {
            lVar.l(y.f373213f, bundle);
        }
    }

    public void j(t63.i iVar, boolean z16) {
        l lVar = ((n) this.f140029d).f392116d;
        if (lVar != null) {
            lVar.f392107r = iVar;
            lVar.f392115z = z16;
        }
        if (lVar != null) {
            z.p(lVar, y.f373241s, null, 2, null);
        }
    }

    public void setClipPictureSize(boolean z16) {
        this.f140029d.getClass();
    }

    public void setClipVideoSize(boolean z16) {
        this.f140029d.getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setDisplayRatio(float r8) {
        /*
            r7 = this;
            t63.g r0 = r7.f140029d
            wh3.n r0 = (wh3.n) r0
            r0.getClass()
            android.content.Context r1 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r2 = "window"
            java.lang.Object r1 = r1.getSystemService(r2)
            java.lang.String r2 = "null cannot be cast to non-null type android.view.WindowManager"
            kotlin.jvm.internal.o.e(r1, r2)
            android.view.WindowManager r1 = (android.view.WindowManager) r1
            android.view.Display r1 = r1.getDefaultDisplay()
            int r1 = r1.getRotation()
            r2 = 270(0x10e, float:3.78E-43)
            r3 = 90
            if (r1 == 0) goto L36
            r4 = 1
            if (r1 == r4) goto L34
            r4 = 2
            if (r1 == r4) goto L31
            r4 = 3
            if (r1 == r4) goto L2f
            goto L36
        L2f:
            r1 = r2
            goto L37
        L31:
            r1 = 180(0xb4, float:2.52E-43)
            goto L37
        L34:
            r1 = r3
            goto L37
        L36:
            r1 = 0
        L37:
            java.lang.Float r4 = java.lang.Float.valueOf(r8)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r5}
            java.lang.String r5 = "MicroMsg.AppRecordViewImpl"
            java.lang.String r6 = "setDisplayRatio: %s, screenRotation: %s"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r6, r4)
            r0.f392121i = r8
            if (r1 == r3) goto L52
            if (r1 == r2) goto L52
            goto L57
        L52:
            r1 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1 / r8
            r0.f392121i = r1
        L57:
            wh3.l r8 = r0.f392116d
            if (r8 != 0) goto L5c
            goto L61
        L5c:
            float r0 = r0.f392121i
            r8.setDisplayRatio(r0)
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mmsight.api.MMSightRecordView.setDisplayRatio(float):void");
    }

    public void setDisplayScreenSize(Size size) {
        ((n) this.f140029d).f392126q = size;
    }

    public void setEnableDragZoom(boolean z16) {
        ((n) this.f140029d).f392123n = z16;
    }

    public void setEnableTouchFocus(boolean z16) {
        ((n) this.f140029d).f392124o = z16;
    }

    public void setFlashMode(int i16) {
        l lVar = ((n) this.f140029d).f392116d;
        if (lVar != null) {
            lVar.setFlashMode(i16);
        }
    }

    public void setFrameDataCallback(c cVar) {
        l lVar = ((n) this.f140029d).f392116d;
        if (lVar != null) {
            lVar.setFrameDataCallback(cVar);
        }
    }

    public void setInitDoneCallback(t63.e eVar) {
        l lVar = ((n) this.f140029d).f392116d;
        if (lVar != null) {
            lVar.setInitDoneCallback(eVar);
        }
    }

    public void setInitErrorCallback(f fVar) {
        l lVar = ((n) this.f140029d).f392116d;
        if (lVar != null) {
            lVar.setInitErrorCallback(fVar);
        }
    }

    public void setPreviewMode(int i16) {
        l lVar = ((n) this.f140029d).f392116d;
        if (lVar != null) {
            lVar.setPreviewMode(i16);
        }
    }

    public void setPreviewSizeLimit(int i16) {
        n nVar = (n) this.f140029d;
        nVar.getClass();
        m2.j("MicroMsg.AppRecordViewImpl", "setPreviewSizeLimit: %s", Integer.valueOf(i16));
        nVar.f392122m = i16;
    }

    public void setRGBSizeLimit(int i16) {
        l lVar = ((n) this.f140029d).f392116d;
        if (lVar != null) {
            lVar.setRGBSizeLimit(i16);
        }
    }

    public void setUseBackCamera(boolean z16) {
        l lVar = ((n) this.f140029d).f392116d;
        if (lVar != null) {
            lVar.setUseBackCamera(z16);
        }
    }

    public void setVideoFilePath(String str) {
        l lVar;
        ei3.b bVar;
        n nVar = (n) this.f140029d;
        nVar.f392117e = str;
        if (str != null && (lVar = nVar.f392116d) != null && (bVar = lVar.f392104o) != null) {
            bVar.f221613f = str;
        }
        m2.j("MicroMsg.AppRecordViewImpl", "video path has been set %s", str);
    }

    public MMSightRecordView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b(context);
    }

    public MMSightRecordView(Context context) {
        super(context);
        b(context);
    }

    public MMSightRecordView(Context context, Surface surface, int i16, int i17) {
        super(context);
        ((wh3.m) f140028e).getClass();
        n nVar = new n();
        this.f140029d = nVar;
        o.g(context, "context");
        l lVar = new l(context);
        nVar.f392116d = lVar;
        m2.j("MicroMsg.AppBrandCameraPluginLayout", "surface is %s", surface);
        o.d(surface);
        lVar.f392103n = new k(context, surface, i16, i17);
        v63.d dVar = new v63.d(context, 2);
        lVar.f392106q = dVar;
        dVar.enable();
        MMSightCameraGLSurfaceView mMSightCameraGLSurfaceView = new MMSightCameraGLSurfaceView(context);
        lVar.A = mMSightCameraGLSurfaceView;
        mMSightCameraGLSurfaceView.setBackgroundColor(Color.argb(0, 0, 0, 0));
        addView(lVar.A, new ViewGroup.MarginLayoutParams(-1, -1));
        nVar.f392118f = new VideoTransPara();
    }
}
