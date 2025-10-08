package com.tencent.mm.plugin.scanner.ui;

import android.animation.Animator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ScanFlashSwitchEvent;
import com.tencent.mm.plugin.scanner.api.BaseScanRequest;
import com.tencent.mm.plugin.scanner.api.ScanGoodsRequest;
import com.tencent.mm.plugin.scanner.model.ScanPoint;
import com.tencent.mm.plugin.scanner.ui.ScanUIRectView;
import com.tencent.mm.plugin.scanner.ui.scangoods.widget.ScanAnimationDotsView;
import com.tencent.mm.plugin.scanner.ui.scangoods.widget.ScanGoodsMaskView;
import com.tencent.mm.plugin.scanner.ui.widget.ScanCodeMaskView;
import com.tencent.mm.plugin.scanner.ui.widget.ScanCodeProductMergeMaskView;
import com.tencent.mm.plugin.scanner.ui.widget.ScanInfoMaskView;
import com.tencent.mm.plugin.scanner.ui.widget.ScanProductMaskDecorView;
import com.tencent.mm.plugin.scanner.ui.widget.ScanScrollTabView;
import com.tencent.mm.plugin.scanner.ui.widget.ScanSharedMaskView;
import com.tencent.mm.plugin.scanner.util.ScanCameraLightDetector;
import com.tencent.mm.plugin.scanner.view.BaseScanMaskView;
import com.tencent.mm.plugin.scanner.view.ScanRectDecorView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.qbar.QbarNative$QBarPoint;
import com.tencent.qbar.ScanDecodeFrameData;
import com.tencent.scanlib.ui.ScanView;
import com.tencent.stubs.logger.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes13.dex */
public class ScanUIRectView extends ScanView {
    public static final int L1 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_scan_code_continuous_max_frame, 50);
    public String A;
    public boolean A1;
    public ScanCodeProductMergeMaskView B;
    public boolean B1;
    public fo3.k1 C;
    public Runnable C1;
    public fo3.l1 D;
    public int D1;
    public boolean E;
    public int E1;
    public Activity F;
    public final hc5.b F1;
    public com.tencent.mm.plugin.scanner.model.y G;
    public final jn3.d G1;
    public fo3.s1 H;
    public final IListener H1;
    public boolean I;
    public final GestureDetector I1;

    /* renamed from: J */
    public boolean f150047J;
    public long J1;
    public int K;
    public final TakeShotByTextureHandler K1;
    public float L;
    public int M;
    public boolean N;
    public Point P;
    public boolean Q;
    public boolean R;
    public final go3.c1 S;
    public final go3.d1 T;
    public boolean U;
    public int V;
    public boolean W;

    /* renamed from: l1 */
    public boolean f150048l1;

    /* renamed from: o */
    public ScanRectDecorView f150049o;

    /* renamed from: p */
    public ScanProductMaskDecorView f150050p;

    /* renamed from: p0 */
    public boolean f150051p0;

    /* renamed from: p1 */
    public boolean f150052p1;

    /* renamed from: q */
    public ScanSharedMaskView f150053q;

    /* renamed from: q1 */
    public boolean f150054q1;

    /* renamed from: r */
    public BaseScanMaskView f150055r;

    /* renamed from: r1 */
    public boolean f150056r1;

    /* renamed from: s */
    public ScannerFlashSwitcher f150057s;

    /* renamed from: s1 */
    public boolean f150058s1;

    /* renamed from: t */
    public int f150059t;

    /* renamed from: t1 */
    public boolean f150060t1;

    /* renamed from: u */
    public boolean f150061u;

    /* renamed from: u1 */
    public final go3.e2 f150062u1;

    /* renamed from: v */
    public boolean f150063v;

    /* renamed from: v1 */
    public int f150064v1;

    /* renamed from: w */
    public long f150065w;

    /* renamed from: w1 */
    public long f150066w1;

    /* renamed from: x */
    public ScanCallBack f150067x;

    /* renamed from: x0 */
    public BaseScanRequest f150068x0;

    /* renamed from: x1 */
    public final long f150069x1;

    /* renamed from: y */
    public String f150070y;

    /* renamed from: y0 */
    public boolean f150071y0;

    /* renamed from: y1 */
    public boolean f150072y1;

    /* renamed from: z */
    public String f150073z;

    /* renamed from: z1 */
    public boolean f150074z1;

    /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i16 = ScanUIRectView.L1;
            ScanUIRectView scanUIRectView = ScanUIRectView.this;
            if (!scanUIRectView.p() || scanUIRectView.f150072y1) {
                return;
            }
            scanUIRectView.f150074z1 = false;
            scanUIRectView.f150072y1 = true;
            com.tencent.mm.plugin.scanner.model.l2 l2Var = com.tencent.mm.plugin.scanner.model.l2.f149650a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanReporter", "reportOnPreviewFrameNotCalled", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1259, 0);
            go3.e2 e2Var = scanUIRectView.f150062u1;
            if (e2Var != null) {
                int i17 = e2Var.f254877g;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "checkAndRetry retryType: %d, canRetry: %b", Integer.valueOf(i17), Boolean.valueOf(i17 != 1 ? i17 != 2 ? false : e2Var.f254879i : e2Var.f254878h));
                if (i17 != 1 ? i17 != 2 ? false : e2Var.f254879i : e2Var.f254878h) {
                    if (i17 == 1) {
                        e2Var.f254885o = true;
                        com.tencent.mm.plugin.scanner.model.l2.D(1);
                        try {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "checkAndReopenCamera", null);
                            scanUIRectView.h(new xc5.h() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.9
                                public AnonymousClass9() {
                                }

                                @Override // xc5.h
                                public void a() {
                                    ScanUIRectView scanUIRectView2 = ScanUIRectView.this;
                                    scanUIRectView2.f150064v1 = 1;
                                    scanUIRectView2.B1 = true;
                                    scanUIRectView2.q();
                                }
                            });
                            return;
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanUIRectView", e16, "checkAnReopenCamera exception", new Object[0]);
                            return;
                        }
                    }
                    if (i17 == 2) {
                        e2Var.f254885o = true;
                        scanUIRectView.B1 = true;
                        scanUIRectView.f150064v1 = i17;
                        com.tencent.mm.plugin.scanner.model.l2.D(2);
                        scanUIRectView.G(0L);
                    }
                }
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$10 */
    class AnonymousClass10 implements com.tencent.mm.plugin.scanner.model.i1 {

        /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$10$1 */
        class AnonymousClass1 implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ byte[] f150080d;

            public AnonymousClass1(byte[] bArr) {
                bArr = bArr;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "doTakeOneShotByTexture  run", null);
                ScanUIRectView scanUIRectView = ScanUIRectView.this;
                int i16 = ScanUIRectView.L1;
                scanUIRectView.z(bArr);
            }
        }

        public AnonymousClass10() {
        }

        @Override // java.lang.Runnable
        public void run() {
            byte[] bArr;
            Bitmap bitmap;
            int i16 = ScanUIRectView.L1;
            ScanUIRectView scanUIRectView = ScanUIRectView.this;
            scanUIRectView.getClass();
            int i17 = 0;
            try {
                System.currentTimeMillis();
                int width = scanUIRectView.f201915d.getWidth();
                int height = scanUIRectView.f201915d.getHeight();
                go3.e2 e2Var = scanUIRectView.f150062u1;
                if (e2Var != null) {
                    try {
                        if (e2Var.f254880j != 0.0f) {
                            width = (int) (scanUIRectView.f201915d.getWidth() * e2Var.f254880j);
                            height = (int) (scanUIRectView.f201915d.getHeight() * e2Var.f254880j);
                        }
                    } catch (Exception e16) {
                        e = e16;
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanUIRectView", e, "generateFrameByTextureView exception", new Object[i17]);
                        bArr = null;
                        com.tencent.mm.sdk.platformtools.x3.h(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.10.1

                            /* renamed from: d */
                            public final /* synthetic */ byte[] f150080d;

                            public AnonymousClass1(byte[] bArr2) {
                                bArr = bArr2;
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "doTakeOneShotByTexture  run", null);
                                ScanUIRectView scanUIRectView2 = ScanUIRectView.this;
                                int i162 = ScanUIRectView.L1;
                                scanUIRectView2.z(bArr);
                            }
                        });
                    }
                }
                if (width % 2 != 0) {
                    width--;
                }
                if (height % 2 != 0) {
                    height--;
                }
                bitmap = scanUIRectView.f201915d.getBitmap(width, height);
                System.currentTimeMillis();
            } catch (Exception e17) {
                e = e17;
                i17 = 0;
            }
            if (bitmap == null || bitmap.isRecycled()) {
                bArr2 = null;
            } else {
                scanUIRectView.D1 = bitmap.getWidth();
                scanUIRectView.E1 = bitmap.getHeight();
                System.currentTimeMillis();
                int i18 = scanUIRectView.D1;
                int i19 = scanUIRectView.E1;
                go3.i3 i3Var = go3.i3.f254922a;
                int i26 = i18 * i19;
                int[] iArr = new int[i26];
                bitmap.getPixels(iArr, 0, i18, 0, 0, i18, i19);
                bArr2 = new byte[(i26 * 3) / 2];
                int i27 = 0;
                int i28 = 0;
                int i29 = 0;
                while (i27 < i19) {
                    int i36 = i17;
                    while (i36 < i18) {
                        int i37 = iArr[i29];
                        int i38 = (16711680 & i37) >> 16;
                        int i39 = (65280 & i37) >> 8;
                        int i46 = (i37 & 255) >> i17;
                        int i47 = (((((i38 * 66) + (i39 * 129)) + (i46 * 25)) + 128) >> 8) + 16;
                        int i48 = (((((i38 * (-38)) - (i39 * 74)) + (i46 * 112)) + 128) >> 8) + 128;
                        int i49 = (((((i38 * 112) - (i39 * 94)) - (i46 * 18)) + 128) >> 8) + 128;
                        int i56 = i28 + 1;
                        if (i47 < 0) {
                            i47 = 0;
                        } else if (i47 > 255) {
                            i47 = 255;
                        }
                        bArr2[i28] = (byte) i47;
                        if (i27 % 2 == 0 && i29 % 2 == 0) {
                            int i57 = i26 + 1;
                            if (i49 < 0) {
                                i49 = 0;
                            } else if (i49 > 255) {
                                i49 = 255;
                            }
                            bArr2[i26] = (byte) i49;
                            i26 = i57 + 1;
                            if (i48 < 0) {
                                i48 = 0;
                            } else if (i48 > 255) {
                                i48 = 255;
                            }
                            bArr2[i57] = (byte) i48;
                        }
                        i29++;
                        i36++;
                        i28 = i56;
                        i17 = 0;
                    }
                    i27++;
                    i17 = 0;
                }
                bitmap.recycle();
                System.currentTimeMillis();
            }
            com.tencent.mm.sdk.platformtools.x3.h(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.10.1

                /* renamed from: d */
                public final /* synthetic */ byte[] f150080d;

                public AnonymousClass1(byte[] bArr2) {
                    bArr = bArr2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "doTakeOneShotByTexture  run", null);
                    ScanUIRectView scanUIRectView2 = ScanUIRectView.this;
                    int i162 = ScanUIRectView.L1;
                    scanUIRectView2.z(bArr);
                }
            });
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$11 */
    class AnonymousClass11 extends xc5.f {
        public AnonymousClass11() {
        }

        @Override // xc5.e
        public void a() {
            StringBuilder sb6 = new StringBuilder("init open Camera: ");
            ScanUIRectView scanUIRectView = ScanUIRectView.this;
            int i16 = ScanUIRectView.L1;
            sb6.append(((xc5.c) scanUIRectView.f201916e).f422472b);
            sb6.append(", hasCameraPermission: ");
            sb6.append(ScanUIRectView.this.R);
            sb6.append(", enterScene:");
            sb6.append(ScanUIRectView.this.V);
            sb6.append(", cameraFacing:");
            sb6.append(((xc5.c) ScanUIRectView.this.f201916e).f422485o);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", sb6.toString(), null);
            boolean z16 = ((xc5.c) ScanUIRectView.this.f201916e).f422472b;
            ScanUIRectView scanUIRectView2 = ScanUIRectView.this;
            go3.e1.a(z16, scanUIRectView2.R, "", scanUIRectView2.V, ((xc5.c) scanUIRectView2.f201916e).f422485o);
            if (!((xc5.c) ScanUIRectView.this.f201916e).f422472b) {
                ScanUIRectView.n(ScanUIRectView.this);
            } else {
                ScanUIRectView.l(ScanUIRectView.this);
                tn.n.f365950a.f(ScanUIRectView.this.getContext());
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$12 */
    class AnonymousClass12 implements Runnable {
        public AnonymousClass12() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ScanSharedMaskView scanSharedMaskView;
            ScanUIRectView scanUIRectView = ScanUIRectView.this;
            ScanCodeProductMergeMaskView scanCodeProductMergeMaskView = scanUIRectView.B;
            if (scanCodeProductMergeMaskView == null || (scanSharedMaskView = scanUIRectView.f150053q) == null) {
                return;
            }
            int qrCodeButtonHeight = scanCodeProductMergeMaskView.getQrCodeButtonHeight();
            View view = scanSharedMaskView.f150420i;
            if (view == null || view.getHeight() <= 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ScanSharedMaskView", "updateGalleryIconBottomMarginDelta galleryButton is not init", null);
                return;
            }
            View view2 = scanSharedMaskView.f150420i;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("galleryButton");
                throw null;
            }
            int height = qrCodeButtonHeight - view2.getHeight();
            scanSharedMaskView.galleryIconBottomMarginDelta = height;
            if (height < 0) {
                scanSharedMaskView.galleryIconBottomMarginDelta = 0;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanSharedMaskView", "updateGalleryIconBottomMarginDelta: " + scanSharedMaskView.galleryIconBottomMarginDelta, null);
            scanSharedMaskView.j(scanSharedMaskView.f150423o);
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$13 */
    class AnonymousClass13 implements Animator.AnimatorListener {

        /* renamed from: d */
        public final /* synthetic */ com.tencent.mm.plugin.scanner.view.b f150084d;

        public AnonymousClass13(com.tencent.mm.plugin.scanner.view.b bVar) {
            bVar = bVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            com.tencent.mm.plugin.scanner.view.b bVar = bVar;
            ScanUIRectView.this.removeView((View) bVar);
            bVar.release();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            com.tencent.mm.plugin.scanner.view.b bVar = bVar;
            ScanUIRectView.this.removeView((View) bVar);
            bVar.release();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$14 */
    class AnonymousClass14 implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ Object f150086d;

        /* renamed from: e */
        public final /* synthetic */ com.tencent.mm.plugin.scanner.view.w0 f150087e;

        /* renamed from: f */
        public final /* synthetic */ boolean f150088f;

        public AnonymousClass14(Object obj, com.tencent.mm.plugin.scanner.view.w0 w0Var, boolean z16) {
            obj = obj;
            w0Var = w0Var;
            z = z16;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i16 = ScanUIRectView.L1;
            ScanUIRectView.this.v(obj, w0Var, z);
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$15 */
    class AnonymousClass15 implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ boolean f150090d;

        public AnonymousClass15(boolean z16) {
            z = z16;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i16 = ScanUIRectView.L1;
            ScanUIRectView.this.t(z);
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$16 */
    public class AnonymousClass16 implements hc5.b {

        /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$16$2 */
        class AnonymousClass2 implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ long f150093d;

            /* renamed from: e */
            public final /* synthetic */ List f150094e;

            /* renamed from: f */
            public final /* synthetic */ List f150095f;

            /* renamed from: g */
            public final /* synthetic */ Bundle f150096g;

            public AnonymousClass2(long j16, List list, List list2, Bundle bundle) {
                j = j16;
                list = list;
                list = list2;
                bundle = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                AnonymousClass16 anonymousClass16 = AnonymousClass16.this;
                ScanUIRectView scanUIRectView = ScanUIRectView.this;
                long j16 = scanUIRectView.f150065w;
                long j17 = j;
                if (j16 != j17 || j17 == 0) {
                    return;
                }
                scanUIRectView.F(com.tencent.wechat.aff.iam_scan.h0.DEFAULT);
                List list = list;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(list);
                Iterator it = list.iterator();
                int i16 = 0;
                while (it.hasNext()) {
                    if (((QbarNative$QBarPoint) it.next()) != null) {
                        i16++;
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "onDecodeSuccess result size: %d, codePointCount: %d", Integer.valueOf(list.size()), Integer.valueOf(i16));
                Bundle bundle = new Bundle();
                bundle.putParcelableArrayList("result_qbar_result_list", arrayList);
                bundle.putInt("result_code_point_count", i16);
                ScanUIRectView scanUIRectView2 = ScanUIRectView.this;
                if (scanUIRectView2.getScanCodeRect() != null) {
                    bundle.putFloatArray("result_code_image_rect", new float[]{r1.left, r1.top, r1.right, r1.bottom});
                }
                Bundle bundle2 = bundle;
                if (bundle2 != null) {
                    bundle.putAll(bundle2);
                }
                BaseScanMaskView baseScanMaskView = scanUIRectView2.f150055r;
                if (baseScanMaskView != null && (baseScanMaskView instanceof ScanCodeMaskView)) {
                    ((ScanCodeMaskView) baseScanMaskView).I.cancel();
                }
                ScanCallBack scanCallBack = scanUIRectView2.f150067x;
                if (scanCallBack != null) {
                    scanCallBack.a(scanUIRectView2.f150065w, bundle);
                }
            }
        }

        /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$16$3 */
        class AnonymousClass3 implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ long f150098d;

            /* renamed from: e */
            public final /* synthetic */ Bundle f150099e;

            public AnonymousClass3(long j16, Bundle bundle) {
                j = j16;
                bundle = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                Bundle bundle;
                try {
                    long j16 = j;
                    if (j16 != ScanUIRectView.this.f150065w || j16 == 0 || (bundle = bundle) == null || !bundle.containsKey("param_zoom_ratio")) {
                        return;
                    }
                    float f16 = bundle.getFloat("param_zoom_ratio", 0.0f);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "zoom to scale %f", Float.valueOf(f16));
                    if (f16 > 0.0f) {
                        ScanUIRectView scanUIRectView = ScanUIRectView.this;
                        if (scanUIRectView.W && ((xc5.c) scanUIRectView.f201916e).f422473c) {
                            ((xc5.c) ScanUIRectView.this.f201916e).p((int) (((xc5.c) ScanUIRectView.this.f201916e).c() * f16));
                            gc5.d0 d0Var = gc5.d0.F;
                            d0Var.f237315q++;
                            d0Var.f237316r = f16 * d0Var.f237316r;
                            d0Var.f237317s = System.currentTimeMillis() - 0;
                        }
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanUIRectView", e16, "zoomToScale exception", new Object[0]);
                }
            }
        }

        public AnonymousClass16() {
        }

        @Override // hc5.b
        public void a(long j16, Bundle bundle) {
            ScanUIRectView.this.post(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.16.3

                /* renamed from: d */
                public final /* synthetic */ long f150098d;

                /* renamed from: e */
                public final /* synthetic */ Bundle f150099e;

                public AnonymousClass3(long j162, Bundle bundle2) {
                    j = j162;
                    bundle = bundle2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    Bundle bundle2;
                    try {
                        long j162 = j;
                        if (j162 != ScanUIRectView.this.f150065w || j162 == 0 || (bundle2 = bundle) == null || !bundle2.containsKey("param_zoom_ratio")) {
                            return;
                        }
                        float f16 = bundle.getFloat("param_zoom_ratio", 0.0f);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "zoom to scale %f", Float.valueOf(f16));
                        if (f16 > 0.0f) {
                            ScanUIRectView scanUIRectView = ScanUIRectView.this;
                            if (scanUIRectView.W && ((xc5.c) scanUIRectView.f201916e).f422473c) {
                                ((xc5.c) ScanUIRectView.this.f201916e).p((int) (((xc5.c) ScanUIRectView.this.f201916e).c() * f16));
                                gc5.d0 d0Var = gc5.d0.F;
                                d0Var.f237315q++;
                                d0Var.f237316r = f16 * d0Var.f237316r;
                                d0Var.f237317s = System.currentTimeMillis() - 0;
                            }
                        }
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanUIRectView", e16, "zoomToScale exception", new Object[0]);
                    }
                }
            });
        }

        @Override // hc5.b
        public void b(long j16, List list, List list2, List list3, Bundle bundle) {
            String.format("scan code after decode %d", Long.valueOf(j16));
            if (list == null || list.isEmpty()) {
                return;
            }
            ScanUIRectView.this.post(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.16.2

                /* renamed from: d */
                public final /* synthetic */ long f150093d;

                /* renamed from: e */
                public final /* synthetic */ List f150094e;

                /* renamed from: f */
                public final /* synthetic */ List f150095f;

                /* renamed from: g */
                public final /* synthetic */ Bundle f150096g;

                public AnonymousClass2(long j162, List list4, List list22, Bundle bundle2) {
                    j = j162;
                    list = list4;
                    list = list22;
                    bundle = bundle2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    AnonymousClass16 anonymousClass16 = AnonymousClass16.this;
                    ScanUIRectView scanUIRectView = ScanUIRectView.this;
                    long j162 = scanUIRectView.f150065w;
                    long j17 = j;
                    if (j162 != j17 || j17 == 0) {
                        return;
                    }
                    scanUIRectView.F(com.tencent.wechat.aff.iam_scan.h0.DEFAULT);
                    List list4 = list;
                    ArrayList<? extends Parcelable> arrayList = new ArrayList<>(list4);
                    Iterator it = list.iterator();
                    int i16 = 0;
                    while (it.hasNext()) {
                        if (((QbarNative$QBarPoint) it.next()) != null) {
                            i16++;
                        }
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "onDecodeSuccess result size: %d, codePointCount: %d", Integer.valueOf(list4.size()), Integer.valueOf(i16));
                    Bundle bundle2 = new Bundle();
                    bundle2.putParcelableArrayList("result_qbar_result_list", arrayList);
                    bundle2.putInt("result_code_point_count", i16);
                    ScanUIRectView scanUIRectView2 = ScanUIRectView.this;
                    if (scanUIRectView2.getScanCodeRect() != null) {
                        bundle2.putFloatArray("result_code_image_rect", new float[]{r1.left, r1.top, r1.right, r1.bottom});
                    }
                    Bundle bundle22 = bundle;
                    if (bundle22 != null) {
                        bundle2.putAll(bundle22);
                    }
                    BaseScanMaskView baseScanMaskView = scanUIRectView2.f150055r;
                    if (baseScanMaskView != null && (baseScanMaskView instanceof ScanCodeMaskView)) {
                        ((ScanCodeMaskView) baseScanMaskView).I.cancel();
                    }
                    ScanCallBack scanCallBack = scanUIRectView2.f150067x;
                    if (scanCallBack != null) {
                        scanCallBack.a(scanUIRectView2.f150065w, bundle2);
                    }
                }
            });
        }

        @Override // hc5.b
        public void c(long j16, long j17) {
            ScanUIRectView scanUIRectView = ScanUIRectView.this;
            if (j16 != scanUIRectView.f150065w || j16 == 0) {
                return;
            }
            scanUIRectView.k(j17);
        }

        @Override // hc5.b
        public void d(byte[] bArr) {
            ScanUIRectView scanUIRectView = ScanUIRectView.this;
            if (!scanUIRectView.f150048l1) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanUIRectView", "enableScanCodeProductMerge false, return", null);
                return;
            }
            if (scanUIRectView.f150052p1) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanUIRectView", "disableScanProductInMergeMode true, return", null);
                return;
            }
            try {
                if (((xc5.c) scanUIRectView.f201916e).f422472b) {
                    jn3.q qVar = jn3.q.f281506u;
                    xc5.e0 e0Var = ScanUIRectView.this.f201916e;
                    qVar.a(bArr, ((xc5.c) e0Var).f422474d, ((xc5.c) e0Var).f422479i, ((dn3.a) e0Var).f422471a.getParameters().getPreviewFormat(), true);
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanUIRectView", e16, "", new Object[0]);
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$17 */
    public class AnonymousClass17 implements jn3.d {

        /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$17$1 */
        class AnonymousClass1 implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ long f150102d;

            /* renamed from: e */
            public final /* synthetic */ Bundle f150103e;

            public AnonymousClass1(long j16, Bundle bundle) {
                j = j16;
                bundle = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                ScanCallBack scanCallBack;
                ScanUIRectView scanUIRectView = ScanUIRectView.this;
                long j16 = scanUIRectView.f150065w;
                if (j != j16 || j16 == 0 || (scanCallBack = scanUIRectView.f150067x) == null) {
                    return;
                }
                scanCallBack.a(j16, bundle);
            }
        }

        /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$17$2 */
        class AnonymousClass2 implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ long f150105d;

            /* renamed from: e */
            public final /* synthetic */ long f150106e;

            public AnonymousClass2(long j16, long j17) {
                j = j16;
                j = j17;
            }

            @Override // java.lang.Runnable
            public void run() {
                ScanUIRectView scanUIRectView = ScanUIRectView.this;
                long j16 = scanUIRectView.f150065w;
                if (j16 != j || j16 == 0) {
                    return;
                }
                scanUIRectView.k(j);
            }
        }

        /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$17$3 */
        class AnonymousClass3 implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ com.tencent.mm.plugin.scanner.model.x1 f150108d;

            public AnonymousClass3(com.tencent.mm.plugin.scanner.model.x1 x1Var) {
                x1Var = x1Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.tencent.mm.plugin.scanner.model.x1 x1Var = x1Var;
                if (x1Var != null) {
                    BaseScanMaskView baseScanMaskView = ScanUIRectView.this.f150055r;
                    if (baseScanMaskView instanceof ScanGoodsMaskView) {
                        ScanGoodsMaskView scanGoodsMaskView = (ScanGoodsMaskView) baseScanMaskView;
                        scanGoodsMaskView.getClass();
                        if (scanGoodsMaskView.isViewDestroy) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanGoodsMaskView", "addAnimationScanDots isViewDestroy", null);
                            return;
                        }
                        ScanPoint[] scanPointArr = x1Var.f149759a;
                        if (scanPointArr == null) {
                            return;
                        }
                        int i16 = x1Var.f149760b;
                        for (int i17 = 0; i17 < i16; i17++) {
                            ScanPoint scanPoint = (ScanPoint) ph5.z.Q(scanPointArr, i17);
                            if (scanPoint != null) {
                                scanPoint.getId();
                            }
                            if (scanPoint != null) {
                                scanPoint.getX();
                            }
                            if (scanPoint != null) {
                                scanPoint.getY();
                            }
                        }
                        ScanAnimationDotsView scanAnimationDotsView = scanGoodsMaskView.f150300w;
                        if (scanAnimationDotsView == null) {
                            kotlin.jvm.internal.o.o("animationDotsView");
                            throw null;
                        }
                        eo3.g gVar = scanAnimationDotsView.f150287d;
                        if (gVar != null) {
                            ((eo3.b) gVar).b(x1Var);
                        }
                    }
                }
            }
        }

        public AnonymousClass17() {
        }

        @Override // jn3.d
        public void a(long j16, long j17) {
            ScanUIRectView.this.post(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.17.2

                /* renamed from: d */
                public final /* synthetic */ long f150105d;

                /* renamed from: e */
                public final /* synthetic */ long f150106e;

                public AnonymousClass2(long j162, long j172) {
                    j = j162;
                    j = j172;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ScanUIRectView scanUIRectView = ScanUIRectView.this;
                    long j162 = scanUIRectView.f150065w;
                    if (j162 != j || j162 == 0) {
                        return;
                    }
                    scanUIRectView.k(j);
                }
            });
        }

        @Override // jn3.d
        public void b(long j16, Bundle bundle) {
            if (bundle == null || !bundle.getBoolean("result_is_best_img", false)) {
                return;
            }
            ScanUIRectView.this.post(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.17.1

                /* renamed from: d */
                public final /* synthetic */ long f150102d;

                /* renamed from: e */
                public final /* synthetic */ Bundle f150103e;

                public AnonymousClass1(long j162, Bundle bundle2) {
                    j = j162;
                    bundle = bundle2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ScanCallBack scanCallBack;
                    ScanUIRectView scanUIRectView = ScanUIRectView.this;
                    long j162 = scanUIRectView.f150065w;
                    if (j != j162 || j162 == 0 || (scanCallBack = scanUIRectView.f150067x) == null) {
                        return;
                    }
                    scanCallBack.a(j162, bundle);
                }
            });
        }

        @Override // jn3.d
        public void c(com.tencent.mm.plugin.scanner.model.x1 x1Var) {
            ScanUIRectView.this.post(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.17.3

                /* renamed from: d */
                public final /* synthetic */ com.tencent.mm.plugin.scanner.model.x1 f150108d;

                public AnonymousClass3(com.tencent.mm.plugin.scanner.model.x1 x1Var2) {
                    x1Var = x1Var2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    com.tencent.mm.plugin.scanner.model.x1 x1Var2 = x1Var;
                    if (x1Var2 != null) {
                        BaseScanMaskView baseScanMaskView = ScanUIRectView.this.f150055r;
                        if (baseScanMaskView instanceof ScanGoodsMaskView) {
                            ScanGoodsMaskView scanGoodsMaskView = (ScanGoodsMaskView) baseScanMaskView;
                            scanGoodsMaskView.getClass();
                            if (scanGoodsMaskView.isViewDestroy) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanGoodsMaskView", "addAnimationScanDots isViewDestroy", null);
                                return;
                            }
                            ScanPoint[] scanPointArr = x1Var2.f149759a;
                            if (scanPointArr == null) {
                                return;
                            }
                            int i16 = x1Var2.f149760b;
                            for (int i17 = 0; i17 < i16; i17++) {
                                ScanPoint scanPoint = (ScanPoint) ph5.z.Q(scanPointArr, i17);
                                if (scanPoint != null) {
                                    scanPoint.getId();
                                }
                                if (scanPoint != null) {
                                    scanPoint.getX();
                                }
                                if (scanPoint != null) {
                                    scanPoint.getY();
                                }
                            }
                            ScanAnimationDotsView scanAnimationDotsView = scanGoodsMaskView.f150300w;
                            if (scanAnimationDotsView == null) {
                                kotlin.jvm.internal.o.o("animationDotsView");
                                throw null;
                            }
                            eo3.g gVar = scanAnimationDotsView.f150287d;
                            if (gVar != null) {
                                ((eo3.b) gVar).b(x1Var2);
                            }
                        }
                    }
                }
            });
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$19 */
    public class AnonymousClass19 extends IListener<ScanFlashSwitchEvent> {
        public AnonymousClass19(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 208336003;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            int i16 = ((ScanFlashSwitchEvent) iEvent).f52076g.f214181a;
            ScanUIRectView scanUIRectView = ScanUIRectView.this;
            if (i16 == 1) {
                int i17 = ScanUIRectView.L1;
                dn3.a aVar = (dn3.a) scanUIRectView.f201916e;
                if (!aVar.f422480j) {
                    aVar.t();
                }
            } else {
                int i18 = ScanUIRectView.L1;
                dn3.a aVar2 = (dn3.a) scanUIRectView.f201916e;
                if (aVar2.f422480j) {
                    aVar2.q();
                }
            }
            return true;
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$2 */
    class AnonymousClass2 extends xc5.f {

        /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$2$1 */
        class AnonymousClass1 extends xc5.f {

            /* renamed from: a */
            public final /* synthetic */ Integer f150112a;

            /* renamed from: b */
            public final /* synthetic */ di5.l f150113b;

            public AnonymousClass1(Integer num, di5.l lVar) {
                num = num;
                lVar = lVar;
            }

            @Override // xc5.e
            public void a() {
                StringBuilder sb6 = new StringBuilder("retryOpenCameraDelay ");
                sb6.append(num);
                sb6.append("s: ");
                ScanUIRectView scanUIRectView = ScanUIRectView.this;
                int i16 = ScanUIRectView.L1;
                sb6.append(((xc5.c) scanUIRectView.f201916e).f422472b);
                sb6.append(", hasCameraPermission: ");
                sb6.append(ScanUIRectView.this.R);
                sb6.append(", enterScene:");
                sb6.append(ScanUIRectView.this.V);
                sb6.append(", cameraFacing:");
                sb6.append(((xc5.c) ScanUIRectView.this.f201916e).f422485o);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", sb6.toString(), null);
                lVar.invoke(Boolean.valueOf(((xc5.c) ScanUIRectView.this.f201916e).f422472b));
                if (((xc5.c) ScanUIRectView.this.f201916e).f422472b) {
                    ScanUIRectView.l(ScanUIRectView.this);
                }
            }
        }

        public AnonymousClass2() {
        }

        @Override // xc5.e
        public void a() {
            StringBuilder sb6 = new StringBuilder("onResume open Camera: ");
            ScanUIRectView scanUIRectView = ScanUIRectView.this;
            int i16 = ScanUIRectView.L1;
            sb6.append(((xc5.c) scanUIRectView.f201916e).f422472b);
            sb6.append(", hasCameraPermission: ");
            sb6.append(ScanUIRectView.this.R);
            sb6.append(", enterScene:");
            sb6.append(ScanUIRectView.this.V);
            sb6.append(", cameraFacing:");
            sb6.append(((xc5.c) ScanUIRectView.this.f201916e).f422485o);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", sb6.toString(), null);
            boolean z16 = ((xc5.c) ScanUIRectView.this.f201916e).f422472b;
            ScanUIRectView scanUIRectView2 = ScanUIRectView.this;
            go3.e1.a(z16, scanUIRectView2.R, "", scanUIRectView2.V, ((xc5.c) scanUIRectView2.f201916e).f422485o);
            if (((xc5.c) ScanUIRectView.this.f201916e).f422472b) {
                ScanUIRectView.l(ScanUIRectView.this);
                tn.n.f365950a.f(ScanUIRectView.this.getContext());
            } else {
                ScanUIRectView.n(ScanUIRectView.this);
                tn.n.f365950a.g(3, true, new di5.a() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$2$$a
                    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
                    @Override // di5.a
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final java.lang.Object invoke() {
                        /*
                            r2 = this;
                            com.tencent.mm.plugin.scanner.ui.ScanUIRectView$2 r0 = r2.f150076d
                            com.tencent.mm.plugin.scanner.ui.ScanUIRectView r1 = com.tencent.mm.plugin.scanner.ui.ScanUIRectView.this
                            android.content.Context r1 = r1.getContext()
                            boolean r1 = r1 instanceof android.app.Activity
                            if (r1 == 0) goto L29
                            com.tencent.mm.plugin.scanner.ui.ScanUIRectView r1 = com.tencent.mm.plugin.scanner.ui.ScanUIRectView.this
                            android.content.Context r1 = r1.getContext()
                            android.app.Activity r1 = (android.app.Activity) r1
                            boolean r1 = r1.isFinishing()
                            if (r1 != 0) goto L29
                            com.tencent.mm.plugin.scanner.ui.ScanUIRectView r0 = com.tencent.mm.plugin.scanner.ui.ScanUIRectView.this
                            int r1 = com.tencent.mm.plugin.scanner.ui.ScanUIRectView.L1
                            xc5.e0 r0 = r0.f201916e
                            xc5.c r0 = (xc5.c) r0
                            boolean r0 = r0.f422472b
                            if (r0 == 0) goto L27
                            goto L29
                        L27:
                            r0 = 0
                            goto L2a
                        L29:
                            r0 = 1
                        L2a:
                            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$2$$a.invoke():java.lang.Object");
                    }
                }, new di5.p() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$2$$b
                    @Override // di5.p
                    public final Object invoke(Object obj, Object obj2) {
                        ScanUIRectView.AnonymousClass2 anonymousClass2 = this.f150077d;
                        anonymousClass2.getClass();
                        ScanUIRectView.this.g(new xc5.f() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.2.1

                            /* renamed from: a */
                            public final /* synthetic */ Integer f150112a;

                            /* renamed from: b */
                            public final /* synthetic */ di5.l f150113b;

                            public AnonymousClass1(Integer num, di5.l lVar) {
                                num = num;
                                lVar = lVar;
                            }

                            @Override // xc5.e
                            public void a() {
                                StringBuilder sb62 = new StringBuilder("retryOpenCameraDelay ");
                                sb62.append(num);
                                sb62.append("s: ");
                                ScanUIRectView scanUIRectView3 = ScanUIRectView.this;
                                int i162 = ScanUIRectView.L1;
                                sb62.append(((xc5.c) scanUIRectView3.f201916e).f422472b);
                                sb62.append(", hasCameraPermission: ");
                                sb62.append(ScanUIRectView.this.R);
                                sb62.append(", enterScene:");
                                sb62.append(ScanUIRectView.this.V);
                                sb62.append(", cameraFacing:");
                                sb62.append(((xc5.c) ScanUIRectView.this.f201916e).f422485o);
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", sb62.toString(), null);
                                lVar.invoke(Boolean.valueOf(((xc5.c) ScanUIRectView.this.f201916e).f422472b));
                                if (((xc5.c) ScanUIRectView.this.f201916e).f422472b) {
                                    ScanUIRectView.l(ScanUIRectView.this);
                                }
                            }
                        });
                        return null;
                    }
                });
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$20 */
    public class AnonymousClass20 extends GestureDetector.SimpleOnGestureListener {
        public AnonymousClass20() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
        public boolean onContextClick(MotionEvent motionEvent) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(motionEvent);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/scanner/ui/ScanUIRectView$20", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z", this, array);
            boolean zOnContextClick = super.onContextClick(motionEvent);
            ie0.a.i(zOnContextClick, this, "com/tencent/mm/plugin/scanner/ui/ScanUIRectView$20", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z");
            return zOnContextClick;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(motionEvent);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/scanner/ui/ScanUIRectView$20", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
            motionEvent.getActionIndex();
            motionEvent.getX(motionEvent.getActionIndex());
            motionEvent.getY(motionEvent.getActionIndex());
            int i16 = ScanUIRectView.L1;
            ScanUIRectView scanUIRectView = ScanUIRectView.this;
            xc5.e0 e0Var = scanUIRectView.f201916e;
            if (((dn3.a) e0Var).f422482l != ((dn3.a) e0Var).f422483m) {
                ((dn3.a) e0Var).o(1);
                com.tencent.mm.plugin.scanner.model.l2.z(scanUIRectView.f150059t, 6, scanUIRectView.f150048l1);
            } else {
                ((dn3.a) e0Var).o(4);
                com.tencent.mm.plugin.scanner.model.l2.z(scanUIRectView.f150059t, 5, scanUIRectView.f150048l1);
            }
            ie0.a.i(true, this, "com/tencent/mm/plugin/scanner/ui/ScanUIRectView$20", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
            int i16;
            int i17;
            ScanUIRectView scanUIRectView = ScanUIRectView.this;
            boolean z16 = scanUIRectView.f150047J;
            boolean z17 = scanUIRectView.I;
            if (!scanUIRectView.N && z17 && Math.abs(f16) > Math.abs(f17)) {
                if (f16 < -1200.0f && scanUIRectView.f150047J) {
                    fo3.s1 s1Var = scanUIRectView.H;
                    if (s1Var != null && (i17 = s1Var.f232472d + 1) >= 0 && i17 < s1Var.f232471c.size()) {
                        s1Var.f232472d = i17;
                        ScanScrollTabView scanScrollTabView = s1Var.f232470b;
                        if (scanScrollTabView != null) {
                            scanScrollTabView.j(i17, 3);
                        }
                    }
                    scanUIRectView.f150047J = false;
                } else if (f16 > 1200.0f && scanUIRectView.f150047J) {
                    fo3.s1 s1Var2 = scanUIRectView.H;
                    if (s1Var2 != null && s1Var2.f232472d - 1 >= 0 && i16 < s1Var2.f232471c.size()) {
                        s1Var2.f232472d = i16;
                        ScanScrollTabView scanScrollTabView2 = s1Var2.f232470b;
                        if (scanScrollTabView2 != null) {
                            scanScrollTabView2.j(i16, 3);
                        }
                    }
                    scanUIRectView.f150047J = false;
                }
            }
            return super.onFling(motionEvent, motionEvent2, f16, f17);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(motionEvent);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/scanner/ui/ScanUIRectView$20", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
            super.onLongPress(motionEvent);
            ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/ScanUIRectView$20", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(motionEvent);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/scanner/ui/ScanUIRectView$20", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
            boolean zOnSingleTapUp = super.onSingleTapUp(motionEvent);
            ie0.a.i(zOnSingleTapUp, this, "com/tencent/mm/plugin/scanner/ui/ScanUIRectView$20", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
            return zOnSingleTapUp;
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$21 */
    class AnonymousClass21 implements View.OnTouchListener {

        /* renamed from: d */
        public float f150116d;

        /* renamed from: e */
        public boolean f150117e = false;

        /* renamed from: f */
        public boolean f150118f = false;

        public AnonymousClass21() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int i16;
            int i17;
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            arrayList.add(motionEvent);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/scanner/ui/ScanUIRectView$21", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
            int actionMasked = motionEvent.getActionMasked();
            int actionIndex = motionEvent.getActionIndex();
            ScanUIRectView scanUIRectView = ScanUIRectView.this;
            if (actionMasked == 0) {
                motionEvent.getX();
                motionEvent.getY();
                scanUIRectView.L = motionEvent.getRawX();
                scanUIRectView.f150047J = true;
                this.f150117e = false;
                this.f150118f = false;
            } else if (actionMasked == 1) {
                motionEvent.getX();
                motionEvent.getY();
                if (motionEvent.getPointerCount() == 2) {
                    this.f150116d = (float) (Math.pow(motionEvent.getX(0) - motionEvent.getX(1), 2.0d) + Math.pow(motionEvent.getY(0) - motionEvent.getY(1), 2.0d));
                }
            } else if (actionMasked != 2) {
                if (actionMasked == 5) {
                    motionEvent.getX(actionIndex);
                    motionEvent.getY(actionIndex);
                    if (motionEvent.getPointerCount() == 2) {
                        this.f150116d = (float) (Math.pow(motionEvent.getX(0) - motionEvent.getX(1), 2.0d) + Math.pow(motionEvent.getY(0) - motionEvent.getY(1), 2.0d));
                        scanUIRectView.N = true;
                    }
                    this.f150117e = false;
                    this.f150118f = false;
                } else if (actionMasked == 6) {
                    motionEvent.getX(actionIndex);
                    motionEvent.getY(actionIndex);
                    if (motionEvent.getPointerCount() == 2) {
                        this.f150116d = (float) (Math.pow(motionEvent.getX(0) - motionEvent.getX(1), 2.0d) + Math.pow(motionEvent.getY(0) - motionEvent.getY(1), 2.0d));
                        if (this.f150117e) {
                            com.tencent.mm.plugin.scanner.model.l2.z(scanUIRectView.f150059t, 7, scanUIRectView.f150048l1);
                        } else if (this.f150118f) {
                            com.tencent.mm.plugin.scanner.model.l2.z(scanUIRectView.f150059t, 8, scanUIRectView.f150048l1);
                        }
                        this.f150117e = false;
                        this.f150118f = false;
                    }
                }
            } else if (motionEvent.getPointerCount() == 2) {
                motionEvent.getX(0);
                motionEvent.getY(0);
                motionEvent.getX(1);
                motionEvent.getY(1);
                float fPow = (float) (Math.pow(motionEvent.getX(0) - motionEvent.getX(1), 2.0d) + Math.pow(motionEvent.getY(0) - motionEvent.getY(1), 2.0d));
                if (Math.abs(fPow - this.f150116d) > 400.0f) {
                    if (scanUIRectView.W) {
                        scanUIRectView.W = false;
                    }
                    if (fPow - this.f150116d > 0.0f) {
                        ((xc5.c) scanUIRectView.f201916e).o(2);
                        this.f150117e = true;
                    } else {
                        ((xc5.c) scanUIRectView.f201916e).o(3);
                        this.f150118f = true;
                    }
                    this.f150116d = fPow;
                }
            } else if (motionEvent.getPointerCount() == 1 && scanUIRectView.I && !scanUIRectView.N) {
                float rawX = motionEvent.getRawX() - scanUIRectView.L;
                boolean z16 = scanUIRectView.f150047J;
                if (rawX >= scanUIRectView.M && z16) {
                    fo3.s1 s1Var = scanUIRectView.H;
                    if (s1Var != null && s1Var.f232472d - 1 >= 0 && i17 < s1Var.f232471c.size()) {
                        s1Var.f232472d = i17;
                        ScanScrollTabView scanScrollTabView = s1Var.f232470b;
                        if (scanScrollTabView != null) {
                            scanScrollTabView.j(i17, 3);
                        }
                    }
                    scanUIRectView.f150047J = false;
                } else if (rawX <= (-r5) && z16) {
                    fo3.s1 s1Var2 = scanUIRectView.H;
                    if (s1Var2 != null && (i16 = s1Var2.f232472d + 1) >= 0 && i16 < s1Var2.f232471c.size()) {
                        s1Var2.f232472d = i16;
                        ScanScrollTabView scanScrollTabView2 = s1Var2.f232470b;
                        if (scanScrollTabView2 != null) {
                            scanScrollTabView2.j(i16, 3);
                        }
                    }
                    scanUIRectView.f150047J = false;
                }
            }
            GestureDetector gestureDetector = scanUIRectView.I1;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(motionEvent);
            Collections.reverse(arrayList2);
            ie0.a.d(gestureDetector, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/ui/ScanUIRectView$21", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
            ie0.a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList2.get(0)), "com/tencent/mm/plugin/scanner/ui/ScanUIRectView$21", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
            if (motionEvent.getAction() == 1) {
                scanUIRectView.N = false;
            }
            ie0.a.i(true, this, "com/tencent/mm/plugin/scanner/ui/ScanUIRectView$21", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return true;
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$3 */
    class AnonymousClass3 extends xc5.k {
        public AnonymousClass3() {
        }

        @Override // xc5.j
        public void d() {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "cameraStartPreviewed  onResume", null);
            int i16 = ScanUIRectView.L1;
            ScanUIRectView scanUIRectView = ScanUIRectView.this;
            ((dn3.a) scanUIRectView.f201916e).k();
            scanUIRectView.k(0L);
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$4 */
    class AnonymousClass4 implements Runnable {
        public AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ScanUIRectView scanUIRectView = ScanUIRectView.this;
            BaseScanRequest baseScanRequest = scanUIRectView.f150068x0;
            if (baseScanRequest == null || !baseScanRequest.f149325f) {
                ScanCameraLightDetector scanCameraLightDetector = ScanCameraLightDetector.f150460l;
                try {
                    scanCameraLightDetector.f150462b = ((dn3.a) scanUIRectView.f201916e).d(true);
                    scanCameraLightDetector.c();
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanCameraLightDetector", e16, "start error: %s", e16.getMessage());
                }
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$5 */
    class AnonymousClass5 extends xc5.k {
        public AnonymousClass5() {
        }

        @Override // xc5.j
        public void d() {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "cameraStartPreviewed  onCameraOpened", null);
            ScanUIRectView.this.k(0L);
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$6 */
    class AnonymousClass6 extends xc5.k {

        /* renamed from: a */
        public long f150123a = 0;

        /* renamed from: b */
        public final /* synthetic */ xc5.j f150124b;

        public AnonymousClass6(xc5.j jVar) {
            jVar = jVar;
        }

        @Override // xc5.k, xc5.n
        public void b(boolean z16) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j16 = jCurrentTimeMillis - this.f150123a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "onAfterCameraTaskCall-preview taskExceptionOccurred: %s, current: %s, cost: %s ms, updated: %s, previewed: %s", Boolean.valueOf(z16), Long.valueOf(j16), Long.valueOf(jCurrentTimeMillis), Boolean.valueOf(ScanUIRectView.this.T.f254839d), Boolean.valueOf(((xc5.c) ScanUIRectView.this.f201916e).f422473c));
            ScanUIRectView scanUIRectView = ScanUIRectView.this;
            scanUIRectView.T.f254857h = ((xc5.c) scanUIRectView.f201916e).f422473c;
            go3.d1 d1Var = ScanUIRectView.this.T;
            d1Var.f254842g = jCurrentTimeMillis;
            if (z16) {
                d1Var.f254838c = true;
            } else {
                d1Var.f254837b = j16;
            }
        }

        @Override // xc5.k, xc5.n
        public void c(long j16) {
            long j17 = j16 - this.f150123a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "onBeforeCameraTaskCall-preview calledTimestamp: %s, threadScheduleCost: %s ms, updated: %s, , previewed: %s", Long.valueOf(j16), Long.valueOf(j17), Boolean.valueOf(ScanUIRectView.this.T.f254839d), Boolean.valueOf(((xc5.c) ScanUIRectView.this.f201916e).f422473c));
            go3.d1 d1Var = ScanUIRectView.this.T;
            if (d1Var.f254839d) {
                return;
            }
            d1Var.f254839d = true;
            d1Var.f254836a = Boolean.TRUE;
            d1Var.f254840e = j17;
            d1Var.f254841f = j16;
        }

        @Override // xc5.j
        public void d() {
            xc5.j jVar = jVar;
            if (jVar != null) {
                jVar.d();
            }
        }

        @Override // xc5.k, xc5.n
        public void e() {
            go3.d1 d1Var = ScanUIRectView.this.T;
            if (d1Var.f254836a == null) {
                d1Var.f254836a = Boolean.FALSE;
            }
            this.f150123a = System.currentTimeMillis();
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$7 */
    class AnonymousClass7 extends xc5.k {
        public AnonymousClass7() {
        }

        @Override // xc5.j
        public void d() {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "cameraStartPreviewed  startNewSession", null);
            int i16 = ScanUIRectView.L1;
            ScanUIRectView scanUIRectView = ScanUIRectView.this;
            ((dn3.a) scanUIRectView.f201916e).k();
            scanUIRectView.k(0L);
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$8 */
    class AnonymousClass8 extends xc5.f {

        /* renamed from: a */
        public long f150127a = 0;

        /* renamed from: b */
        public final /* synthetic */ xc5.e f150128b;

        public AnonymousClass8(xc5.e eVar) {
            eVar = eVar;
        }

        @Override // xc5.e
        public void a() {
            ScanUIRectView scanUIRectView = ScanUIRectView.this;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "cameraOpened, ignoreCameraOpenedCallback: %s", Boolean.valueOf(scanUIRectView.U));
            if (scanUIRectView.U) {
                return;
            }
            xc5.e eVar = eVar;
            if (eVar != null) {
                eVar.a();
            }
            scanUIRectView.q();
        }

        @Override // xc5.f, xc5.n
        public void b(boolean z16) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j16 = jCurrentTimeMillis - this.f150127a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "onAfterCameraTaskCall-open taskExceptionOccurred: %s, current: %s, cost: %s ms, updated: %s, opened: %s", Boolean.valueOf(z16), Long.valueOf(j16), Long.valueOf(jCurrentTimeMillis), Boolean.valueOf(ScanUIRectView.this.S.f254839d), Boolean.valueOf(((xc5.c) ScanUIRectView.this.f201916e).f422472b));
            ScanUIRectView scanUIRectView = ScanUIRectView.this;
            scanUIRectView.S.f254850h = ((xc5.c) scanUIRectView.f201916e).f422472b;
            go3.c1 c1Var = ScanUIRectView.this.S;
            c1Var.f254842g = jCurrentTimeMillis;
            if (z16) {
                c1Var.f254838c = true;
            } else {
                c1Var.f254837b = j16;
            }
        }

        @Override // xc5.f, xc5.n
        public void c(long j16) {
            long j17 = j16 - this.f150127a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "onBeforeCameraTaskCall-open calledTimestamp: %s, threadScheduleCost: %s ms, updated: %s, opened: %s", Long.valueOf(j16), Long.valueOf(j17), Boolean.valueOf(ScanUIRectView.this.S.f254839d), Boolean.valueOf(((xc5.c) ScanUIRectView.this.f201916e).f422472b));
            go3.c1 c1Var = ScanUIRectView.this.S;
            if (c1Var.f254839d) {
                return;
            }
            c1Var.f254839d = true;
            c1Var.f254836a = Boolean.TRUE;
            c1Var.f254840e = j17;
            c1Var.f254841f = j16;
        }

        @Override // xc5.f, xc5.n
        public void e() {
            go3.c1 c1Var = ScanUIRectView.this.S;
            if (c1Var.f254836a == null) {
                c1Var.f254836a = Boolean.FALSE;
            }
            this.f150127a = System.currentTimeMillis();
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$9 */
    class AnonymousClass9 implements xc5.h {
        public AnonymousClass9() {
        }

        @Override // xc5.h
        public void a() {
            ScanUIRectView scanUIRectView2 = ScanUIRectView.this;
            scanUIRectView2.f150064v1 = 1;
            scanUIRectView2.B1 = true;
            scanUIRectView2.q();
        }
    }

    public interface ScanCallBack {
        void a(long j16, Bundle bundle);
    }

    public class TakeShotByTextureHandler extends Handler {
        public TakeShotByTextureHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            ScanUIRectView.this.J1 = System.currentTimeMillis();
            ScanUIRectView scanUIRectView = ScanUIRectView.this;
            scanUIRectView.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "doTakeOneShotByTexture", null);
            AnonymousClass10 anonymousClass10 = new com.tencent.mm.plugin.scanner.model.i1() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.10

                /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$10$1 */
                class AnonymousClass1 implements Runnable {

                    /* renamed from: d */
                    public final /* synthetic */ byte[] f150080d;

                    public AnonymousClass1(byte[] bArr2) {
                        bArr = bArr2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "doTakeOneShotByTexture  run", null);
                        ScanUIRectView scanUIRectView2 = ScanUIRectView.this;
                        int i162 = ScanUIRectView.L1;
                        scanUIRectView2.z(bArr);
                    }
                }

                public AnonymousClass10() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    byte[] bArr2;
                    Bitmap bitmap;
                    int i16 = ScanUIRectView.L1;
                    ScanUIRectView scanUIRectView2 = ScanUIRectView.this;
                    scanUIRectView2.getClass();
                    int i17 = 0;
                    try {
                        System.currentTimeMillis();
                        int width = scanUIRectView2.f201915d.getWidth();
                        int height = scanUIRectView2.f201915d.getHeight();
                        go3.e2 e2Var = scanUIRectView2.f150062u1;
                        if (e2Var != null) {
                            try {
                                if (e2Var.f254880j != 0.0f) {
                                    width = (int) (scanUIRectView2.f201915d.getWidth() * e2Var.f254880j);
                                    height = (int) (scanUIRectView2.f201915d.getHeight() * e2Var.f254880j);
                                }
                            } catch (Exception e16) {
                                e = e16;
                                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanUIRectView", e, "generateFrameByTextureView exception", new Object[i17]);
                                bArr2 = null;
                                com.tencent.mm.sdk.platformtools.x3.h(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.10.1

                                    /* renamed from: d */
                                    public final /* synthetic */ byte[] f150080d;

                                    public AnonymousClass1(byte[] bArr22) {
                                        bArr = bArr22;
                                    }

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "doTakeOneShotByTexture  run", null);
                                        ScanUIRectView scanUIRectView22 = ScanUIRectView.this;
                                        int i162 = ScanUIRectView.L1;
                                        scanUIRectView22.z(bArr);
                                    }
                                });
                            }
                        }
                        if (width % 2 != 0) {
                            width--;
                        }
                        if (height % 2 != 0) {
                            height--;
                        }
                        bitmap = scanUIRectView2.f201915d.getBitmap(width, height);
                        System.currentTimeMillis();
                    } catch (Exception e17) {
                        e = e17;
                        i17 = 0;
                    }
                    if (bitmap == null || bitmap.isRecycled()) {
                        bArr22 = null;
                    } else {
                        scanUIRectView2.D1 = bitmap.getWidth();
                        scanUIRectView2.E1 = bitmap.getHeight();
                        System.currentTimeMillis();
                        int i18 = scanUIRectView2.D1;
                        int i19 = scanUIRectView2.E1;
                        go3.i3 i3Var = go3.i3.f254922a;
                        int i26 = i18 * i19;
                        int[] iArr = new int[i26];
                        bitmap.getPixels(iArr, 0, i18, 0, 0, i18, i19);
                        bArr22 = new byte[(i26 * 3) / 2];
                        int i27 = 0;
                        int i28 = 0;
                        int i29 = 0;
                        while (i27 < i19) {
                            int i36 = i17;
                            while (i36 < i18) {
                                int i37 = iArr[i29];
                                int i38 = (16711680 & i37) >> 16;
                                int i39 = (65280 & i37) >> 8;
                                int i46 = (i37 & 255) >> i17;
                                int i47 = (((((i38 * 66) + (i39 * 129)) + (i46 * 25)) + 128) >> 8) + 16;
                                int i48 = (((((i38 * (-38)) - (i39 * 74)) + (i46 * 112)) + 128) >> 8) + 128;
                                int i49 = (((((i38 * 112) - (i39 * 94)) - (i46 * 18)) + 128) >> 8) + 128;
                                int i56 = i28 + 1;
                                if (i47 < 0) {
                                    i47 = 0;
                                } else if (i47 > 255) {
                                    i47 = 255;
                                }
                                bArr22[i28] = (byte) i47;
                                if (i27 % 2 == 0 && i29 % 2 == 0) {
                                    int i57 = i26 + 1;
                                    if (i49 < 0) {
                                        i49 = 0;
                                    } else if (i49 > 255) {
                                        i49 = 255;
                                    }
                                    bArr22[i26] = (byte) i49;
                                    i26 = i57 + 1;
                                    if (i48 < 0) {
                                        i48 = 0;
                                    } else if (i48 > 255) {
                                        i48 = 255;
                                    }
                                    bArr22[i57] = (byte) i48;
                                }
                                i29++;
                                i36++;
                                i28 = i56;
                                i17 = 0;
                            }
                            i27++;
                            i17 = 0;
                        }
                        bitmap.recycle();
                        System.currentTimeMillis();
                    }
                    com.tencent.mm.sdk.platformtools.x3.h(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.10.1

                        /* renamed from: d */
                        public final /* synthetic */ byte[] f150080d;

                        public AnonymousClass1(byte[] bArr22) {
                            bArr = bArr22;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "doTakeOneShotByTexture  run", null);
                            ScanUIRectView scanUIRectView22 = ScanUIRectView.this;
                            int i162 = ScanUIRectView.L1;
                            scanUIRectView22.z(bArr);
                        }
                    });
                }
            };
            com.tencent.mm.plugin.scanner.model.h1 h1Var = com.tencent.mm.plugin.scanner.model.h1.f149559a;
            ((rd5.t0) rd5.t0.f344539d).h(anonymousClass10, "takeOneShotByTextureLoopTag");
        }
    }

    public ScanUIRectView(Context context) {
        super(context);
        this.f150059t = 1;
        this.f150061u = true;
        this.f150063v = true;
        this.E = false;
        this.I = true;
        this.f150047J = false;
        this.K = 0;
        this.M = 120;
        this.N = false;
        this.P = null;
        this.Q = true;
        this.R = true;
        this.S = new go3.c1();
        this.T = new go3.d1();
        this.U = false;
        this.V = 0;
        this.W = true;
        this.f150051p0 = false;
        this.f150071y0 = false;
        this.f150048l1 = false;
        this.f150052p1 = false;
        this.f150054q1 = false;
        this.f150056r1 = false;
        this.f150058s1 = true;
        this.f150060t1 = false;
        go3.e2 e2Var = new go3.e2();
        this.f150062u1 = e2Var;
        this.f150064v1 = 0;
        this.f150066w1 = 0L;
        this.f150069x1 = e2Var.f254872b;
        this.f150072y1 = false;
        this.f150074z1 = true;
        this.A1 = false;
        this.B1 = false;
        this.C1 = new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int i16 = ScanUIRectView.L1;
                ScanUIRectView scanUIRectView = ScanUIRectView.this;
                if (!scanUIRectView.p() || scanUIRectView.f150072y1) {
                    return;
                }
                scanUIRectView.f150074z1 = false;
                scanUIRectView.f150072y1 = true;
                com.tencent.mm.plugin.scanner.model.l2 l2Var = com.tencent.mm.plugin.scanner.model.l2.f149650a;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanReporter", "reportOnPreviewFrameNotCalled", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1259, 0);
                go3.e2 e2Var2 = scanUIRectView.f150062u1;
                if (e2Var2 != null) {
                    int i17 = e2Var2.f254877g;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "checkAndRetry retryType: %d, canRetry: %b", Integer.valueOf(i17), Boolean.valueOf(i17 != 1 ? i17 != 2 ? false : e2Var2.f254879i : e2Var2.f254878h));
                    if (i17 != 1 ? i17 != 2 ? false : e2Var2.f254879i : e2Var2.f254878h) {
                        if (i17 == 1) {
                            e2Var2.f254885o = true;
                            com.tencent.mm.plugin.scanner.model.l2.D(1);
                            try {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "checkAndReopenCamera", null);
                                scanUIRectView.h(new xc5.h() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.9
                                    public AnonymousClass9() {
                                    }

                                    @Override // xc5.h
                                    public void a() {
                                        ScanUIRectView scanUIRectView2 = ScanUIRectView.this;
                                        scanUIRectView2.f150064v1 = 1;
                                        scanUIRectView2.B1 = true;
                                        scanUIRectView2.q();
                                    }
                                });
                                return;
                            } catch (Exception e16) {
                                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanUIRectView", e16, "checkAnReopenCamera exception", new Object[0]);
                                return;
                            }
                        }
                        if (i17 == 2) {
                            e2Var2.f254885o = true;
                            scanUIRectView.B1 = true;
                            scanUIRectView.f150064v1 = i17;
                            com.tencent.mm.plugin.scanner.model.l2.D(2);
                            scanUIRectView.G(0L);
                        }
                    }
                }
            }
        };
        this.D1 = 0;
        this.E1 = 0;
        this.F1 = new hc5.b() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.16

            /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$16$2 */
            class AnonymousClass2 implements Runnable {

                /* renamed from: d */
                public final /* synthetic */ long f150093d;

                /* renamed from: e */
                public final /* synthetic */ List f150094e;

                /* renamed from: f */
                public final /* synthetic */ List f150095f;

                /* renamed from: g */
                public final /* synthetic */ Bundle f150096g;

                public AnonymousClass2(long j162, List list4, List list22, Bundle bundle2) {
                    j = j162;
                    list = list4;
                    list = list22;
                    bundle = bundle2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    AnonymousClass16 anonymousClass16 = AnonymousClass16.this;
                    ScanUIRectView scanUIRectView = ScanUIRectView.this;
                    long j162 = scanUIRectView.f150065w;
                    long j17 = j;
                    if (j162 != j17 || j17 == 0) {
                        return;
                    }
                    scanUIRectView.F(com.tencent.wechat.aff.iam_scan.h0.DEFAULT);
                    List list4 = list;
                    ArrayList<? extends Parcelable> arrayList = new ArrayList<>(list4);
                    Iterator it = list.iterator();
                    int i16 = 0;
                    while (it.hasNext()) {
                        if (((QbarNative$QBarPoint) it.next()) != null) {
                            i16++;
                        }
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "onDecodeSuccess result size: %d, codePointCount: %d", Integer.valueOf(list4.size()), Integer.valueOf(i16));
                    Bundle bundle2 = new Bundle();
                    bundle2.putParcelableArrayList("result_qbar_result_list", arrayList);
                    bundle2.putInt("result_code_point_count", i16);
                    ScanUIRectView scanUIRectView2 = ScanUIRectView.this;
                    if (scanUIRectView2.getScanCodeRect() != null) {
                        bundle2.putFloatArray("result_code_image_rect", new float[]{r1.left, r1.top, r1.right, r1.bottom});
                    }
                    Bundle bundle22 = bundle;
                    if (bundle22 != null) {
                        bundle2.putAll(bundle22);
                    }
                    BaseScanMaskView baseScanMaskView = scanUIRectView2.f150055r;
                    if (baseScanMaskView != null && (baseScanMaskView instanceof ScanCodeMaskView)) {
                        ((ScanCodeMaskView) baseScanMaskView).I.cancel();
                    }
                    ScanCallBack scanCallBack = scanUIRectView2.f150067x;
                    if (scanCallBack != null) {
                        scanCallBack.a(scanUIRectView2.f150065w, bundle2);
                    }
                }
            }

            /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$16$3 */
            class AnonymousClass3 implements Runnable {

                /* renamed from: d */
                public final /* synthetic */ long f150098d;

                /* renamed from: e */
                public final /* synthetic */ Bundle f150099e;

                public AnonymousClass3(long j162, Bundle bundle2) {
                    j = j162;
                    bundle = bundle2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    Bundle bundle2;
                    try {
                        long j162 = j;
                        if (j162 != ScanUIRectView.this.f150065w || j162 == 0 || (bundle2 = bundle) == null || !bundle2.containsKey("param_zoom_ratio")) {
                            return;
                        }
                        float f16 = bundle.getFloat("param_zoom_ratio", 0.0f);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "zoom to scale %f", Float.valueOf(f16));
                        if (f16 > 0.0f) {
                            ScanUIRectView scanUIRectView = ScanUIRectView.this;
                            if (scanUIRectView.W && ((xc5.c) scanUIRectView.f201916e).f422473c) {
                                ((xc5.c) ScanUIRectView.this.f201916e).p((int) (((xc5.c) ScanUIRectView.this.f201916e).c() * f16));
                                gc5.d0 d0Var = gc5.d0.F;
                                d0Var.f237315q++;
                                d0Var.f237316r = f16 * d0Var.f237316r;
                                d0Var.f237317s = System.currentTimeMillis() - 0;
                            }
                        }
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanUIRectView", e16, "zoomToScale exception", new Object[0]);
                    }
                }
            }

            public AnonymousClass16() {
            }

            @Override // hc5.b
            public void a(long j162, Bundle bundle2) {
                ScanUIRectView.this.post(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.16.3

                    /* renamed from: d */
                    public final /* synthetic */ long f150098d;

                    /* renamed from: e */
                    public final /* synthetic */ Bundle f150099e;

                    public AnonymousClass3(long j1622, Bundle bundle22) {
                        j = j1622;
                        bundle = bundle22;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        Bundle bundle22;
                        try {
                            long j1622 = j;
                            if (j1622 != ScanUIRectView.this.f150065w || j1622 == 0 || (bundle22 = bundle) == null || !bundle22.containsKey("param_zoom_ratio")) {
                                return;
                            }
                            float f16 = bundle.getFloat("param_zoom_ratio", 0.0f);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "zoom to scale %f", Float.valueOf(f16));
                            if (f16 > 0.0f) {
                                ScanUIRectView scanUIRectView = ScanUIRectView.this;
                                if (scanUIRectView.W && ((xc5.c) scanUIRectView.f201916e).f422473c) {
                                    ((xc5.c) ScanUIRectView.this.f201916e).p((int) (((xc5.c) ScanUIRectView.this.f201916e).c() * f16));
                                    gc5.d0 d0Var = gc5.d0.F;
                                    d0Var.f237315q++;
                                    d0Var.f237316r = f16 * d0Var.f237316r;
                                    d0Var.f237317s = System.currentTimeMillis() - 0;
                                }
                            }
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanUIRectView", e16, "zoomToScale exception", new Object[0]);
                        }
                    }
                });
            }

            @Override // hc5.b
            public void b(long j162, List list4, List list22, List list3, Bundle bundle2) {
                String.format("scan code after decode %d", Long.valueOf(j162));
                if (list4 == null || list4.isEmpty()) {
                    return;
                }
                ScanUIRectView.this.post(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.16.2

                    /* renamed from: d */
                    public final /* synthetic */ long f150093d;

                    /* renamed from: e */
                    public final /* synthetic */ List f150094e;

                    /* renamed from: f */
                    public final /* synthetic */ List f150095f;

                    /* renamed from: g */
                    public final /* synthetic */ Bundle f150096g;

                    public AnonymousClass2(long j1622, List list42, List list222, Bundle bundle22) {
                        j = j1622;
                        list = list42;
                        list = list222;
                        bundle = bundle22;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass16 anonymousClass16 = AnonymousClass16.this;
                        ScanUIRectView scanUIRectView = ScanUIRectView.this;
                        long j1622 = scanUIRectView.f150065w;
                        long j17 = j;
                        if (j1622 != j17 || j17 == 0) {
                            return;
                        }
                        scanUIRectView.F(com.tencent.wechat.aff.iam_scan.h0.DEFAULT);
                        List list42 = list;
                        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(list42);
                        Iterator it = list.iterator();
                        int i16 = 0;
                        while (it.hasNext()) {
                            if (((QbarNative$QBarPoint) it.next()) != null) {
                                i16++;
                            }
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "onDecodeSuccess result size: %d, codePointCount: %d", Integer.valueOf(list42.size()), Integer.valueOf(i16));
                        Bundle bundle22 = new Bundle();
                        bundle22.putParcelableArrayList("result_qbar_result_list", arrayList);
                        bundle22.putInt("result_code_point_count", i16);
                        ScanUIRectView scanUIRectView2 = ScanUIRectView.this;
                        if (scanUIRectView2.getScanCodeRect() != null) {
                            bundle22.putFloatArray("result_code_image_rect", new float[]{r1.left, r1.top, r1.right, r1.bottom});
                        }
                        Bundle bundle222 = bundle;
                        if (bundle222 != null) {
                            bundle22.putAll(bundle222);
                        }
                        BaseScanMaskView baseScanMaskView = scanUIRectView2.f150055r;
                        if (baseScanMaskView != null && (baseScanMaskView instanceof ScanCodeMaskView)) {
                            ((ScanCodeMaskView) baseScanMaskView).I.cancel();
                        }
                        ScanCallBack scanCallBack = scanUIRectView2.f150067x;
                        if (scanCallBack != null) {
                            scanCallBack.a(scanUIRectView2.f150065w, bundle22);
                        }
                    }
                });
            }

            @Override // hc5.b
            public void c(long j16, long j17) {
                ScanUIRectView scanUIRectView = ScanUIRectView.this;
                if (j16 != scanUIRectView.f150065w || j16 == 0) {
                    return;
                }
                scanUIRectView.k(j17);
            }

            @Override // hc5.b
            public void d(byte[] bArr) {
                ScanUIRectView scanUIRectView = ScanUIRectView.this;
                if (!scanUIRectView.f150048l1) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanUIRectView", "enableScanCodeProductMerge false, return", null);
                    return;
                }
                if (scanUIRectView.f150052p1) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanUIRectView", "disableScanProductInMergeMode true, return", null);
                    return;
                }
                try {
                    if (((xc5.c) scanUIRectView.f201916e).f422472b) {
                        jn3.q qVar = jn3.q.f281506u;
                        xc5.e0 e0Var = ScanUIRectView.this.f201916e;
                        qVar.a(bArr, ((xc5.c) e0Var).f422474d, ((xc5.c) e0Var).f422479i, ((dn3.a) e0Var).f422471a.getParameters().getPreviewFormat(), true);
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanUIRectView", e16, "", new Object[0]);
                }
            }
        };
        this.G1 = new jn3.d() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.17

            /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$17$1 */
            class AnonymousClass1 implements Runnable {

                /* renamed from: d */
                public final /* synthetic */ long f150102d;

                /* renamed from: e */
                public final /* synthetic */ Bundle f150103e;

                public AnonymousClass1(long j162, Bundle bundle2) {
                    j = j162;
                    bundle = bundle2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ScanCallBack scanCallBack;
                    ScanUIRectView scanUIRectView = ScanUIRectView.this;
                    long j162 = scanUIRectView.f150065w;
                    if (j != j162 || j162 == 0 || (scanCallBack = scanUIRectView.f150067x) == null) {
                        return;
                    }
                    scanCallBack.a(j162, bundle);
                }
            }

            /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$17$2 */
            class AnonymousClass2 implements Runnable {

                /* renamed from: d */
                public final /* synthetic */ long f150105d;

                /* renamed from: e */
                public final /* synthetic */ long f150106e;

                public AnonymousClass2(long j162, long j172) {
                    j = j162;
                    j = j172;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ScanUIRectView scanUIRectView = ScanUIRectView.this;
                    long j162 = scanUIRectView.f150065w;
                    if (j162 != j || j162 == 0) {
                        return;
                    }
                    scanUIRectView.k(j);
                }
            }

            /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$17$3 */
            class AnonymousClass3 implements Runnable {

                /* renamed from: d */
                public final /* synthetic */ com.tencent.mm.plugin.scanner.model.x1 f150108d;

                public AnonymousClass3(com.tencent.mm.plugin.scanner.model.x1 x1Var2) {
                    x1Var = x1Var2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    com.tencent.mm.plugin.scanner.model.x1 x1Var2 = x1Var;
                    if (x1Var2 != null) {
                        BaseScanMaskView baseScanMaskView = ScanUIRectView.this.f150055r;
                        if (baseScanMaskView instanceof ScanGoodsMaskView) {
                            ScanGoodsMaskView scanGoodsMaskView = (ScanGoodsMaskView) baseScanMaskView;
                            scanGoodsMaskView.getClass();
                            if (scanGoodsMaskView.isViewDestroy) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanGoodsMaskView", "addAnimationScanDots isViewDestroy", null);
                                return;
                            }
                            ScanPoint[] scanPointArr = x1Var2.f149759a;
                            if (scanPointArr == null) {
                                return;
                            }
                            int i16 = x1Var2.f149760b;
                            for (int i17 = 0; i17 < i16; i17++) {
                                ScanPoint scanPoint = (ScanPoint) ph5.z.Q(scanPointArr, i17);
                                if (scanPoint != null) {
                                    scanPoint.getId();
                                }
                                if (scanPoint != null) {
                                    scanPoint.getX();
                                }
                                if (scanPoint != null) {
                                    scanPoint.getY();
                                }
                            }
                            ScanAnimationDotsView scanAnimationDotsView = scanGoodsMaskView.f150300w;
                            if (scanAnimationDotsView == null) {
                                kotlin.jvm.internal.o.o("animationDotsView");
                                throw null;
                            }
                            eo3.g gVar = scanAnimationDotsView.f150287d;
                            if (gVar != null) {
                                ((eo3.b) gVar).b(x1Var2);
                            }
                        }
                    }
                }
            }

            public AnonymousClass17() {
            }

            @Override // jn3.d
            public void a(long j162, long j172) {
                ScanUIRectView.this.post(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.17.2

                    /* renamed from: d */
                    public final /* synthetic */ long f150105d;

                    /* renamed from: e */
                    public final /* synthetic */ long f150106e;

                    public AnonymousClass2(long j1622, long j1722) {
                        j = j1622;
                        j = j1722;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        ScanUIRectView scanUIRectView = ScanUIRectView.this;
                        long j1622 = scanUIRectView.f150065w;
                        if (j1622 != j || j1622 == 0) {
                            return;
                        }
                        scanUIRectView.k(j);
                    }
                });
            }

            @Override // jn3.d
            public void b(long j162, Bundle bundle2) {
                if (bundle2 == null || !bundle2.getBoolean("result_is_best_img", false)) {
                    return;
                }
                ScanUIRectView.this.post(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.17.1

                    /* renamed from: d */
                    public final /* synthetic */ long f150102d;

                    /* renamed from: e */
                    public final /* synthetic */ Bundle f150103e;

                    public AnonymousClass1(long j1622, Bundle bundle22) {
                        j = j1622;
                        bundle = bundle22;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        ScanCallBack scanCallBack;
                        ScanUIRectView scanUIRectView = ScanUIRectView.this;
                        long j1622 = scanUIRectView.f150065w;
                        if (j != j1622 || j1622 == 0 || (scanCallBack = scanUIRectView.f150067x) == null) {
                            return;
                        }
                        scanCallBack.a(j1622, bundle);
                    }
                });
            }

            @Override // jn3.d
            public void c(com.tencent.mm.plugin.scanner.model.x1 x1Var2) {
                ScanUIRectView.this.post(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.17.3

                    /* renamed from: d */
                    public final /* synthetic */ com.tencent.mm.plugin.scanner.model.x1 f150108d;

                    public AnonymousClass3(com.tencent.mm.plugin.scanner.model.x1 x1Var22) {
                        x1Var = x1Var22;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        com.tencent.mm.plugin.scanner.model.x1 x1Var22 = x1Var;
                        if (x1Var22 != null) {
                            BaseScanMaskView baseScanMaskView = ScanUIRectView.this.f150055r;
                            if (baseScanMaskView instanceof ScanGoodsMaskView) {
                                ScanGoodsMaskView scanGoodsMaskView = (ScanGoodsMaskView) baseScanMaskView;
                                scanGoodsMaskView.getClass();
                                if (scanGoodsMaskView.isViewDestroy) {
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanGoodsMaskView", "addAnimationScanDots isViewDestroy", null);
                                    return;
                                }
                                ScanPoint[] scanPointArr = x1Var22.f149759a;
                                if (scanPointArr == null) {
                                    return;
                                }
                                int i16 = x1Var22.f149760b;
                                for (int i17 = 0; i17 < i16; i17++) {
                                    ScanPoint scanPoint = (ScanPoint) ph5.z.Q(scanPointArr, i17);
                                    if (scanPoint != null) {
                                        scanPoint.getId();
                                    }
                                    if (scanPoint != null) {
                                        scanPoint.getX();
                                    }
                                    if (scanPoint != null) {
                                        scanPoint.getY();
                                    }
                                }
                                ScanAnimationDotsView scanAnimationDotsView = scanGoodsMaskView.f150300w;
                                if (scanAnimationDotsView == null) {
                                    kotlin.jvm.internal.o.o("animationDotsView");
                                    throw null;
                                }
                                eo3.g gVar = scanAnimationDotsView.f150287d;
                                if (gVar != null) {
                                    ((eo3.b) gVar).b(x1Var22);
                                }
                            }
                        }
                    }
                });
            }
        };
        this.H1 = new IListener<ScanFlashSwitchEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.19
            public AnonymousClass19(androidx.lifecycle.y yVar) {
                super(yVar);
                this.__eventId = 208336003;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                int i16 = ((ScanFlashSwitchEvent) iEvent).f52076g.f214181a;
                ScanUIRectView scanUIRectView = ScanUIRectView.this;
                if (i16 == 1) {
                    int i17 = ScanUIRectView.L1;
                    dn3.a aVar = (dn3.a) scanUIRectView.f201916e;
                    if (!aVar.f422480j) {
                        aVar.t();
                    }
                } else {
                    int i18 = ScanUIRectView.L1;
                    dn3.a aVar2 = (dn3.a) scanUIRectView.f201916e;
                    if (aVar2.f422480j) {
                        aVar2.q();
                    }
                }
                return true;
            }
        };
        this.I1 = new GestureDetector(new GestureDetector.SimpleOnGestureListener() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.20
            public AnonymousClass20() {
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
            public boolean onContextClick(MotionEvent motionEvent) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(motionEvent);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/scanner/ui/ScanUIRectView$20", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z", this, array);
                boolean zOnContextClick = super.onContextClick(motionEvent);
                ie0.a.i(zOnContextClick, this, "com/tencent/mm/plugin/scanner/ui/ScanUIRectView$20", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z");
                return zOnContextClick;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(motionEvent);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/scanner/ui/ScanUIRectView$20", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
                motionEvent.getActionIndex();
                motionEvent.getX(motionEvent.getActionIndex());
                motionEvent.getY(motionEvent.getActionIndex());
                int i16 = ScanUIRectView.L1;
                ScanUIRectView scanUIRectView = ScanUIRectView.this;
                xc5.e0 e0Var = scanUIRectView.f201916e;
                if (((dn3.a) e0Var).f422482l != ((dn3.a) e0Var).f422483m) {
                    ((dn3.a) e0Var).o(1);
                    com.tencent.mm.plugin.scanner.model.l2.z(scanUIRectView.f150059t, 6, scanUIRectView.f150048l1);
                } else {
                    ((dn3.a) e0Var).o(4);
                    com.tencent.mm.plugin.scanner.model.l2.z(scanUIRectView.f150059t, 5, scanUIRectView.f150048l1);
                }
                ie0.a.i(true, this, "com/tencent/mm/plugin/scanner/ui/ScanUIRectView$20", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
                int i16;
                int i17;
                ScanUIRectView scanUIRectView = ScanUIRectView.this;
                boolean z16 = scanUIRectView.f150047J;
                boolean z17 = scanUIRectView.I;
                if (!scanUIRectView.N && z17 && Math.abs(f16) > Math.abs(f17)) {
                    if (f16 < -1200.0f && scanUIRectView.f150047J) {
                        fo3.s1 s1Var = scanUIRectView.H;
                        if (s1Var != null && (i17 = s1Var.f232472d + 1) >= 0 && i17 < s1Var.f232471c.size()) {
                            s1Var.f232472d = i17;
                            ScanScrollTabView scanScrollTabView = s1Var.f232470b;
                            if (scanScrollTabView != null) {
                                scanScrollTabView.j(i17, 3);
                            }
                        }
                        scanUIRectView.f150047J = false;
                    } else if (f16 > 1200.0f && scanUIRectView.f150047J) {
                        fo3.s1 s1Var2 = scanUIRectView.H;
                        if (s1Var2 != null && s1Var2.f232472d - 1 >= 0 && i16 < s1Var2.f232471c.size()) {
                            s1Var2.f232472d = i16;
                            ScanScrollTabView scanScrollTabView2 = s1Var2.f232470b;
                            if (scanScrollTabView2 != null) {
                                scanScrollTabView2.j(i16, 3);
                            }
                        }
                        scanUIRectView.f150047J = false;
                    }
                }
                return super.onFling(motionEvent, motionEvent2, f16, f17);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent motionEvent) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(motionEvent);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/scanner/ui/ScanUIRectView$20", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
                super.onLongPress(motionEvent);
                ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/ScanUIRectView$20", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(motionEvent);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/scanner/ui/ScanUIRectView$20", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
                boolean zOnSingleTapUp = super.onSingleTapUp(motionEvent);
                ie0.a.i(zOnSingleTapUp, this, "com/tencent/mm/plugin/scanner/ui/ScanUIRectView$20", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
                return zOnSingleTapUp;
            }
        });
        this.K1 = new TakeShotByTextureHandler(Looper.getMainLooper());
    }

    public Rect getScanCodeRect() {
        return getDecorRect();
    }

    private int getScanCodeTabType() {
        if (this.f150048l1) {
            gc5.d0 d0Var = gc5.d0.F;
            return 4;
        }
        gc5.d0 d0Var2 = gc5.d0.F;
        return 1;
    }

    private com.tencent.mm.plugin.scanner.model.t2 getSessionInfo() {
        com.tencent.mm.plugin.scanner.model.t2 t2Var = new com.tencent.mm.plugin.scanner.model.t2();
        t2Var.f149706a = com.tencent.mm.plugin.scanner.model.l2.d(this.f150059t);
        com.tencent.mm.plugin.scanner.model.l2.e(this.f150059t);
        t2Var.f149707b = x8.E1(com.tencent.mm.plugin.scanner.model.l2.f149651b);
        return t2Var;
    }

    public static void l(ScanUIRectView scanUIRectView) {
        scanUIRectView.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "onCameraOpenSuccess", null);
        boolean z16 = go3.w0.f255066a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanCameraErrorHelper", "markCameraOpenSuccess lastOpenCameraError: " + go3.w0.f255066a, null);
        if (go3.w0.f255066a) {
            go3.w0.a(go3.u0.f255048f, System.currentTimeMillis());
        }
        go3.w0.f255066a = false;
        r4 r4Var = go3.w0.f255068c;
        if (r4Var != null) {
            r4Var.d();
        }
        scanUIRectView.D(false);
    }

    public static void n(final ScanUIRectView scanUIRectView) {
        StackTraceElement stackTraceElement;
        StackTraceElement[] stackTrace;
        StackTraceElement[] stackTrace2;
        if (scanUIRectView.R) {
            Context context = scanUIRectView.getContext();
            String scanUISession = com.tencent.mm.plugin.scanner.model.l2.f149651b;
            di5.a aVar = new di5.a() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$$a
                @Override // di5.a
                public final Object invoke() {
                    int i16 = ScanUIRectView.L1;
                    ScanUIRectView scanUIRectView2 = this.f150075d;
                    scanUIRectView2.getClass();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "checkShowCameraOpenFailView onShow", null);
                    scanUIRectView2.D(true);
                    return null;
                }
            };
            boolean z16 = go3.w0.f255066a;
            kotlin.jvm.internal.o.g(context, "context");
            kotlin.jvm.internal.o.g(scanUISession, "scanUISession");
            long jCurrentTimeMillis = System.currentTimeMillis();
            r4 r4Var = go3.w0.f255068c;
            if (r4Var != null) {
                r4Var.putLong("open_camera_error_time", jCurrentTimeMillis);
            }
            go3.w0.f255066a = true;
            if (!kotlin.jvm.internal.o.b(go3.w0.f255067b, scanUISession)) {
                go3.w0.a(go3.u0.f255047e, jCurrentTimeMillis);
            }
            go3.w0.f255067b = scanUISession;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanCameraErrorHelper", "checkShowCameraOpenFailView scanUISession: " + scanUISession + ", errTimestamp: " + jCurrentTimeMillis + ", lastOpenCameraError: " + go3.w0.f255066a, null);
            tn.n nVar = tn.n.f365950a;
            go3.v0 v0Var = new go3.v0(aVar, jCurrentTimeMillis);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CameraCompat", "checkShowFailAlert: " + xc5.c.class + ", mLastErr=" + tn.n.f365953d + ", caller=" + xc5.c.class.getName(), null);
            Throwable th6 = tn.n.f365953d;
            if (th6 == null || (stackTrace2 = th6.getStackTrace()) == null) {
                stackTraceElement = null;
            } else {
                int length = stackTrace2.length;
                for (int i16 = 0; i16 < length; i16++) {
                    stackTraceElement = stackTrace2[i16];
                    if (kotlin.jvm.internal.o.b(stackTraceElement.getClassName(), xc5.c.class.getName())) {
                        break;
                    }
                }
                stackTraceElement = null;
            }
            if (stackTraceElement != null) {
                r4 r4VarG = r4.G();
                if (!r4VarG.contains("last-open-camera-err-alert")) {
                    r4VarG.putLong("last-open-camera-err-alert", System.currentTimeMillis());
                }
                if (!nVar.c()) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CameraCompat", "notShow: disabled", null);
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CameraCompat", "postShow", null);
                Dialog dialog = tn.n.f365955f;
                if (!(dialog != null && dialog.isShowing())) {
                    nVar.d().removeCallbacksAndMessages(null);
                    nVar.d().postDelayed(new tn.e(context, v0Var), 1000L);
                }
            } else {
                StringBuilder sb6 = new StringBuilder("notShow: mLastErr=\n");
                Throwable th7 = tn.n.f365953d;
                sb6.append((th7 == null || (stackTrace = th7.getStackTrace()) == null) ? null : ph5.z.Y(stackTrace, "\n", null, null, 0, null, tn.f.f365939d, 30, null));
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CameraCompat", sb6.toString(), null);
            }
            tn.n.f365953d = null;
        }
    }

    public void A(boolean z16) {
        int i16;
        String string = "";
        if (this.f150061u) {
            if (this.f150048l1 && ((i16 = this.f150059t) == 1 || i16 == 4 || i16 == 8)) {
                string = (!z16 || x8.K0(this.A)) ? !x8.K0(this.f150073z) ? this.f150073z : getResources().getString(R.string.i97) : this.A;
            } else {
                int i17 = this.f150059t;
                if (i17 == 1) {
                    string = getResources().getString(R.string.ian);
                } else if (i17 == 8) {
                    string = getResources().getString(R.string.ho8);
                } else if (i17 == 12) {
                    string = !x8.K0(this.f150070y) ? this.f150070y : getResources().getString(R.string.i9t);
                } else if (i17 == 3) {
                    string = getResources().getString(R.string.iay);
                } else if (i17 == 4) {
                    string = getResources().getString(R.string.ho9);
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "refreshScanTips:" + string, null);
        this.f150053q.setScanTips(string);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void B() {
        /*
            r3 = this;
            com.tencent.mm.plugin.scanner.ui.widget.ScanSharedMaskView r0 = r3.f150053q
            com.tencent.mm.plugin.scanner.api.BaseScanRequest r1 = r3.f150068x0
            r0.setScanRequest(r1)
            int r0 = r3.f150059t
            r1 = 1
            if (r0 == r1) goto L4c
            r1 = 8
            if (r0 == r1) goto L4c
            r1 = 12
            if (r0 == r1) goto L3b
            r1 = 3
            if (r0 == r1) goto L2a
            r1 = 4
            if (r0 == r1) goto L4c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "MicroMsg.ScanUIRectView"
            java.lang.String r2 = "refreshSharedMaskView unknown scan mode %d"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r2, r0)
            goto L71
        L2a:
            com.tencent.mm.plugin.scanner.ui.widget.ScanSharedMaskView r0 = r3.f150053q
            android.content.res.Resources r1 = r3.getResources()
            r2 = 2131774844(0x7f104d7c, float:1.9181115E38)
            java.lang.String r1 = r1.getString(r2)
            r0.setScanTitle(r1)
            goto L71
        L3b:
            com.tencent.mm.plugin.scanner.ui.widget.ScanSharedMaskView r0 = r3.f150053q
            android.content.res.Resources r1 = r3.getResources()
            r2 = 2131774840(0x7f104d78, float:1.9181107E38)
            java.lang.String r1 = r1.getString(r2)
            r0.setScanTitle(r1)
            goto L71
        L4c:
            boolean r0 = r3.f150048l1
            if (r0 == 0) goto L61
            com.tencent.mm.plugin.scanner.ui.widget.ScanSharedMaskView r0 = r3.f150053q
            android.content.res.Resources r1 = r3.getResources()
            r2 = 2131774838(0x7f104d76, float:1.9181103E38)
            java.lang.String r1 = r1.getString(r2)
            r0.setScanTitle(r1)
            goto L71
        L61:
            com.tencent.mm.plugin.scanner.ui.widget.ScanSharedMaskView r0 = r3.f150053q
            android.content.res.Resources r1 = r3.getResources()
            r2 = 2131774845(0x7f104d7d, float:1.9181117E38)
            java.lang.String r1 = r1.getString(r2)
            r0.setScanTitle(r1)
        L71:
            com.tencent.mm.plugin.scanner.ui.ScanUIRectView$12 r0 = new com.tencent.mm.plugin.scanner.ui.ScanUIRectView$12
            r0.<init>()
            r3.post(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.B():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void C() {
        /*
            Method dump skipped, instructions count: 443
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.C():void");
    }

    public final void D(boolean z16) {
        this.f150063v = !z16;
        com.tencent.mm.plugin.scanner.model.y yVar = this.G;
        if (yVar != null) {
            BaseScanUI baseScanUI = (BaseScanUI) yVar;
            baseScanUI.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "showOpenCameraFailView show: %s", Boolean.valueOf(z16));
            baseScanUI.f149833o.setVisibility(z16 ? 0 : 8);
        }
        ScanSharedMaskView scanSharedMaskView = this.f150053q;
        if (scanSharedMaskView != null) {
            scanSharedMaskView.setShowTips(!z16);
            this.f150053q.setShowTitle(!z16);
        }
    }

    public void E() {
        long j16 = this.f150065w;
        if (j16 != 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanUIRectView", "startNewSession fail  curSession:%s, focus mode:%s", Long.valueOf(j16), ((xc5.c) this.f201916e).d(false));
            return;
        }
        this.f150065w = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "startNewSession:" + this.f150065w, null);
        if (!((xc5.c) this.f201916e).f422472b) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "startNewSession openCamera", null);
            g(null);
        } else if (((xc5.c) this.f201916e).f422473c) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "startNewSession camera is previewing", null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "startNewSession  focus mode %s", ((xc5.c) this.f201916e).d(false));
            k(0L);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "startNewSession startPreview", null);
            ((dn3.a) this.f201916e).r(false);
            i(new xc5.k() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.7
                public AnonymousClass7() {
                }

                @Override // xc5.j
                public void d() {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "cameraStartPreviewed  startNewSession", null);
                    int i16 = ScanUIRectView.L1;
                    ScanUIRectView scanUIRectView = ScanUIRectView.this;
                    ((dn3.a) scanUIRectView.f201916e).k();
                    scanUIRectView.k(0L);
                }
            });
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "startNewSession focus mode %s", ((xc5.c) this.f201916e).d(false));
        }
        gc5.k0.f237390a.b(this.f150065w, getScanCodeTabType(), getSessionInfo(), this.F1);
        jn3.q.f281506u.c();
    }

    public void F(com.tencent.wechat.aff.iam_scan.h0 h0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "stopCurrentSession %d, reason: %s", Long.valueOf(this.f150065w), h0Var);
        gc5.k0.f237390a.a(this.f150065w, h0Var);
        jn3.g gVar = jn3.g.f281459j;
        long j16 = this.f150065w;
        synchronized (gVar.f281460a) {
            if (gVar.f281462c == j16) {
                gVar.f281462c = 0L;
                gVar.f281466g = null;
                ((HashMap) gVar.f281465f).clear();
            }
        }
        jn3.q qVar = jn3.q.f281506u;
        if (qVar.f281513e) {
            qVar.f();
        }
        qVar.f281514f = 0;
        jn3.q.e(new jn3.k(qVar));
        this.f150065w = 0L;
    }

    public final void G(long j16) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.J1;
        long j17 = 80;
        TakeShotByTextureHandler takeShotByTextureHandler = this.K1;
        if (jCurrentTimeMillis > j17) {
            takeShotByTextureHandler.removeMessages(0);
            takeShotByTextureHandler.sendEmptyMessageDelayed(0, j16);
        } else {
            takeShotByTextureHandler.removeMessages(0);
            takeShotByTextureHandler.sendEmptyMessageDelayed(0, j16 + (j17 - jCurrentTimeMillis));
        }
    }

    public final void H() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "updateScanCodeRect visibleResolution: %s", this.P);
        Point point = this.P;
        if (point == null || point.x <= 0 || point.y <= 0) {
            return;
        }
        ScanRectDecorView scanRectDecorView = this.f150049o;
        Point point2 = this.P;
        int i16 = point2.y;
        scanRectDecorView.setDecorRect(new Rect(0, (int) ((i16 * 1.0f) / 19.0f), point2.x, (int) ((i16 * 17.0f) / 19.0f)));
    }

    @Override // com.tencent.scanlib.ui.ScanView
    public void a() {
        if (((xc5.c) this.f201916e).f422472b) {
            this.U = true;
            super.a();
        }
    }

    @Override // com.tencent.scanlib.ui.ScanView
    public void b() {
        this.f201916e = new dn3.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0091  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x0094 -> B:73:0x0091). Please report as a decompilation issue!!! */
    @Override // com.tencent.scanlib.ui.ScanView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d() {
        /*
            Method dump skipped, instructions count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.d():void");
    }

    @Override // com.tencent.scanlib.ui.ScanView
    public void e() {
        super.e();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "onPause", null);
        Runnable runnable = this.C1;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        BaseScanMaskView baseScanMaskView = this.f150055r;
        if (baseScanMaskView != null) {
            baseScanMaskView.l();
        }
        F(com.tencent.wechat.aff.iam_scan.h0.DEFAULT);
    }

    @Override // com.tencent.scanlib.ui.ScanView
    public void f() {
        super.f();
        if (!((xc5.c) this.f201916e).f422472b) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "onResume openCamera", null);
            g(new AnonymousClass2());
        } else if (((xc5.c) this.f201916e).f422473c) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "onResume camera is previewing", null);
            k(0L);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "onResume startPreview", null);
            ((dn3.a) this.f201916e).r(false);
            i(new xc5.k() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.3
                public AnonymousClass3() {
                }

                @Override // xc5.j
                public void d() {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "cameraStartPreviewed  onResume", null);
                    int i16 = ScanUIRectView.L1;
                    ScanUIRectView scanUIRectView = ScanUIRectView.this;
                    ((dn3.a) scanUIRectView.f201916e).k();
                    scanUIRectView.k(0L);
                }
            });
        }
        if (this.f150065w == 0) {
            this.f150065w = System.currentTimeMillis();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "onResume session: %d, %s", Long.valueOf(this.f150065w), new com.tencent.mm.sdk.platformtools.c4());
        if (p()) {
            gc5.k0.f237390a.b(this.f150065w, getScanCodeTabType(), getSessionInfo(), this.F1);
            jn3.q.f281506u.c();
        } else if (this.f150059t == 12) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "onResume currentNetworkAvailable: %b", Boolean.valueOf(this.E));
            if (this.E) {
                jn3.g gVar = jn3.g.f281459j;
                long j16 = this.f150065w;
                jn3.d dVar = this.G1;
                synchronized (gVar.f281460a) {
                    gVar.f281462c = j16;
                    gVar.f281466g = dVar;
                }
                synchronized (gVar.f281461b) {
                    if (gVar.f281463d && com.tencent.mm.plugin.scanner.model.h1.f149569k == com.tencent.mm.plugin.scanner.model.b1.f149491e) {
                        com.tencent.mm.plugin.scanner.model.h1.f149568j.reset();
                    }
                }
            } else {
                jn3.g gVar2 = jn3.g.f281459j;
                long j17 = this.f150065w;
                synchronized (gVar2.f281460a) {
                    if (gVar2.f281462c == j17) {
                        gVar2.f281462c = 0L;
                        gVar2.f281466g = null;
                        ((HashMap) gVar2.f281465f).clear();
                    }
                }
            }
        }
        BaseScanMaskView baseScanMaskView = this.f150055r;
        if (baseScanMaskView != null) {
            baseScanMaskView.n();
        }
        com.tencent.mm.sdk.platformtools.x3.i(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.4
            public AnonymousClass4() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ScanUIRectView scanUIRectView = ScanUIRectView.this;
                BaseScanRequest baseScanRequest = scanUIRectView.f150068x0;
                if (baseScanRequest == null || !baseScanRequest.f149325f) {
                    ScanCameraLightDetector scanCameraLightDetector = ScanCameraLightDetector.f150460l;
                    try {
                        scanCameraLightDetector.f150462b = ((dn3.a) scanUIRectView.f201916e).d(true);
                        scanCameraLightDetector.c();
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanCameraLightDetector", e16, "start error: %s", e16.getMessage());
                    }
                }
            }
        }, 300L);
        this.f150056r1 = true;
    }

    @Override // com.tencent.scanlib.ui.ScanView
    public void g(xc5.e eVar) {
        if (!this.Q) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanUIRectView", "openCamera not enable and stop", null);
            return;
        }
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        if (pp4.u.h(com.tencent.mm.sdk.platformtools.a3.f181960a, "android.permission.CAMERA")) {
            this.U = false;
            super.g(new xc5.f() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.8

                /* renamed from: a */
                public long f150127a = 0;

                /* renamed from: b */
                public final /* synthetic */ xc5.e f150128b;

                public AnonymousClass8(xc5.e eVar2) {
                    eVar = eVar2;
                }

                @Override // xc5.e
                public void a() {
                    ScanUIRectView scanUIRectView = ScanUIRectView.this;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "cameraOpened, ignoreCameraOpenedCallback: %s", Boolean.valueOf(scanUIRectView.U));
                    if (scanUIRectView.U) {
                        return;
                    }
                    xc5.e eVar2 = eVar;
                    if (eVar2 != null) {
                        eVar2.a();
                    }
                    scanUIRectView.q();
                }

                @Override // xc5.f, xc5.n
                public void b(boolean z16) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j16 = jCurrentTimeMillis - this.f150127a;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "onAfterCameraTaskCall-open taskExceptionOccurred: %s, current: %s, cost: %s ms, updated: %s, opened: %s", Boolean.valueOf(z16), Long.valueOf(j16), Long.valueOf(jCurrentTimeMillis), Boolean.valueOf(ScanUIRectView.this.S.f254839d), Boolean.valueOf(((xc5.c) ScanUIRectView.this.f201916e).f422472b));
                    ScanUIRectView scanUIRectView = ScanUIRectView.this;
                    scanUIRectView.S.f254850h = ((xc5.c) scanUIRectView.f201916e).f422472b;
                    go3.c1 c1Var = ScanUIRectView.this.S;
                    c1Var.f254842g = jCurrentTimeMillis;
                    if (z16) {
                        c1Var.f254838c = true;
                    } else {
                        c1Var.f254837b = j16;
                    }
                }

                @Override // xc5.f, xc5.n
                public void c(long j16) {
                    long j17 = j16 - this.f150127a;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "onBeforeCameraTaskCall-open calledTimestamp: %s, threadScheduleCost: %s ms, updated: %s, opened: %s", Long.valueOf(j16), Long.valueOf(j17), Boolean.valueOf(ScanUIRectView.this.S.f254839d), Boolean.valueOf(((xc5.c) ScanUIRectView.this.f201916e).f422472b));
                    go3.c1 c1Var = ScanUIRectView.this.S;
                    if (c1Var.f254839d) {
                        return;
                    }
                    c1Var.f254839d = true;
                    c1Var.f254836a = Boolean.TRUE;
                    c1Var.f254840e = j17;
                    c1Var.f254841f = j16;
                }

                @Override // xc5.f, xc5.n
                public void e() {
                    go3.c1 c1Var = ScanUIRectView.this.S;
                    if (c1Var.f254836a == null) {
                        c1Var.f254836a = Boolean.FALSE;
                    }
                    this.f150127a = System.currentTimeMillis();
                }
            });
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanUIRectView", "openCamera not enable. no permission!", null);
        this.R = false;
        q();
        if (eVar2 != null) {
            eVar2.a();
        }
    }

    public Rect getDecorRect() {
        return this.f150049o.getDecorRect();
    }

    public xc5.e0 getScanCamera() {
        return this.f201916e;
    }

    public BaseScanMaskView getScanMaskView() {
        return this.f150055r;
    }

    public ScanProductMaskDecorView getScanProductMaskDecorView() {
        return this.f150050p;
    }

    public ScanSharedMaskView getSharedMaskView() {
        return this.f150053q;
    }

    public TextureView getTextrueView() {
        return this.f201915d;
    }

    @Override // com.tencent.scanlib.ui.ScanView
    public void i(xc5.j jVar) {
        super.i(new xc5.k() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.6

            /* renamed from: a */
            public long f150123a = 0;

            /* renamed from: b */
            public final /* synthetic */ xc5.j f150124b;

            public AnonymousClass6(xc5.j jVar2) {
                jVar = jVar2;
            }

            @Override // xc5.k, xc5.n
            public void b(boolean z16) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j16 = jCurrentTimeMillis - this.f150123a;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "onAfterCameraTaskCall-preview taskExceptionOccurred: %s, current: %s, cost: %s ms, updated: %s, previewed: %s", Boolean.valueOf(z16), Long.valueOf(j16), Long.valueOf(jCurrentTimeMillis), Boolean.valueOf(ScanUIRectView.this.T.f254839d), Boolean.valueOf(((xc5.c) ScanUIRectView.this.f201916e).f422473c));
                ScanUIRectView scanUIRectView = ScanUIRectView.this;
                scanUIRectView.T.f254857h = ((xc5.c) scanUIRectView.f201916e).f422473c;
                go3.d1 d1Var = ScanUIRectView.this.T;
                d1Var.f254842g = jCurrentTimeMillis;
                if (z16) {
                    d1Var.f254838c = true;
                } else {
                    d1Var.f254837b = j16;
                }
            }

            @Override // xc5.k, xc5.n
            public void c(long j16) {
                long j17 = j16 - this.f150123a;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "onBeforeCameraTaskCall-preview calledTimestamp: %s, threadScheduleCost: %s ms, updated: %s, , previewed: %s", Long.valueOf(j16), Long.valueOf(j17), Boolean.valueOf(ScanUIRectView.this.T.f254839d), Boolean.valueOf(((xc5.c) ScanUIRectView.this.f201916e).f422473c));
                go3.d1 d1Var = ScanUIRectView.this.T;
                if (d1Var.f254839d) {
                    return;
                }
                d1Var.f254839d = true;
                d1Var.f254836a = Boolean.TRUE;
                d1Var.f254840e = j17;
                d1Var.f254841f = j16;
            }

            @Override // xc5.j
            public void d() {
                xc5.j jVar2 = jVar;
                if (jVar2 != null) {
                    jVar2.d();
                }
            }

            @Override // xc5.k, xc5.n
            public void e() {
                go3.d1 d1Var = ScanUIRectView.this.T;
                if (d1Var.f254836a == null) {
                    d1Var.f254836a = Boolean.FALSE;
                }
                this.f150123a = System.currentTimeMillis();
            }
        });
    }

    @Override // com.tencent.scanlib.ui.ScanView
    public void j() {
        super.j();
        this.f150054q1 = true;
        this.f150056r1 = false;
    }

    @Override // com.tencent.scanlib.ui.ScanView
    public void k(long j16) {
        this.f150051p0 = true;
        if (!this.B1) {
            super.k(j16);
            this.f150066w1 = System.currentTimeMillis();
            if (!this.A1 && this.f150074z1 && p()) {
                removeCallbacks(this.C1);
                postDelayed(this.C1, this.f150069x1);
                return;
            }
            return;
        }
        go3.e2 e2Var = this.f150062u1;
        if (e2Var != null) {
            int i16 = this.f150064v1;
            if (i16 != 1 ? i16 != 2 ? false : e2Var.f254879i : e2Var.f254878h) {
                if (i16 == 1) {
                    super.k(j16);
                    this.f150066w1 = System.currentTimeMillis();
                } else if (i16 == 2) {
                    G(j16);
                }
            }
        }
    }

    public final Rect o(Point point, int i16) {
        int i17 = point.x;
        int i18 = point.y;
        if (i16 % 180 == 0) {
            i17 = i18;
            i18 = i17;
        }
        float f16 = i17;
        return new Rect(0, (int) ((1.0f * f16) / 19.0f), i18, (int) ((f16 * 17.0f) / 19.0f));
    }

    @Override // com.tencent.scanlib.ui.ScanView, android.hardware.Camera.AutoFocusCallback
    public void onAutoFocus(boolean z16, Camera camera) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "onAutoFocus %s", Boolean.valueOf(z16));
        if (z16) {
            this.f150074z1 = false;
            k(0L);
        }
        c(1000);
    }

    @Override // com.tencent.scanlib.ui.ScanView, android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        this.f201919h = 0L;
        this.A1 = true;
        int i16 = this.f150064v1;
        go3.e2 e2Var = this.f150062u1;
        if (i16 == 2) {
            if (e2Var != null) {
                e2Var.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanRetryManager", "cancelRetryType: %d", Integer.valueOf(i16));
                if (i16 == 1) {
                    e2Var.f254878h = false;
                } else if (i16 == 2) {
                    e2Var.f254879i = false;
                }
            }
            this.B1 = false;
        }
        removeCallbacks(this.C1);
        if (e2Var != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f150066w1;
            if (!e2Var.f254876f) {
                e2Var.f254876f = true;
                e2Var.f254872b = Math.max(e2Var.f254874d, Math.min(e2Var.f254873c, (long) (jCurrentTimeMillis * e2Var.f254875e)));
            }
            e2Var.f254883m = true;
        }
        if (this.f150054q1 && this.f150056r1) {
            this.f150054q1 = false;
            this.f150056r1 = false;
            y(false);
            k(100L);
            return;
        }
        if (this.f150060t1) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanUIRectView", "onPreviewFrame ignorePreviewFrame", null);
            return;
        }
        if (bArr != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "onPreviewFrame", null);
            z(bArr);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanUIRectView", "onPreviewFrame data is null", null);
        k(0L);
        com.tencent.mm.plugin.scanner.model.l2 l2Var = com.tencent.mm.plugin.scanner.model.l2.f149650a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanReporter", "reportOnPreviewFrameDataNull", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1259, 1);
    }

    @Override // com.tencent.scanlib.ui.ScanView, android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        super.onSurfaceTextureAvailable(surfaceTexture, i16, i17);
        Point point = this.P;
        if (point != null && i16 == point.x && i17 == point.y) {
            return;
        }
        if (point == null) {
            this.P = new Point(i16, i17);
        }
        if (p()) {
            H();
        }
    }

    public final boolean p() {
        return go3.m3.a(this.f150059t);
    }

    public final void q() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "onCameraOpened", null);
        ((dn3.a) this.f201916e).r(false);
        i(new xc5.k() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.5
            public AnonymousClass5() {
            }

            @Override // xc5.j
            public void d() {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "cameraStartPreviewed  onCameraOpened", null);
                ScanUIRectView.this.k(0L);
            }
        });
    }

    public void r() {
        Log.i("ScanView", "onCreate");
        d();
        this.M = (int) (is4.a.B(getContext()) / 4.5f);
        gc5.k0.f237390a.g(new com.tencent.mm.plugin.scanner.model.a3());
        setOnTouchListener(new View.OnTouchListener() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.21

            /* renamed from: d */
            public float f150116d;

            /* renamed from: e */
            public boolean f150117e = false;

            /* renamed from: f */
            public boolean f150118f = false;

            public AnonymousClass21() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int i16;
                int i17;
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                arrayList.add(motionEvent);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/scanner/ui/ScanUIRectView$21", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                ScanUIRectView scanUIRectView = ScanUIRectView.this;
                if (actionMasked == 0) {
                    motionEvent.getX();
                    motionEvent.getY();
                    scanUIRectView.L = motionEvent.getRawX();
                    scanUIRectView.f150047J = true;
                    this.f150117e = false;
                    this.f150118f = false;
                } else if (actionMasked == 1) {
                    motionEvent.getX();
                    motionEvent.getY();
                    if (motionEvent.getPointerCount() == 2) {
                        this.f150116d = (float) (Math.pow(motionEvent.getX(0) - motionEvent.getX(1), 2.0d) + Math.pow(motionEvent.getY(0) - motionEvent.getY(1), 2.0d));
                    }
                } else if (actionMasked != 2) {
                    if (actionMasked == 5) {
                        motionEvent.getX(actionIndex);
                        motionEvent.getY(actionIndex);
                        if (motionEvent.getPointerCount() == 2) {
                            this.f150116d = (float) (Math.pow(motionEvent.getX(0) - motionEvent.getX(1), 2.0d) + Math.pow(motionEvent.getY(0) - motionEvent.getY(1), 2.0d));
                            scanUIRectView.N = true;
                        }
                        this.f150117e = false;
                        this.f150118f = false;
                    } else if (actionMasked == 6) {
                        motionEvent.getX(actionIndex);
                        motionEvent.getY(actionIndex);
                        if (motionEvent.getPointerCount() == 2) {
                            this.f150116d = (float) (Math.pow(motionEvent.getX(0) - motionEvent.getX(1), 2.0d) + Math.pow(motionEvent.getY(0) - motionEvent.getY(1), 2.0d));
                            if (this.f150117e) {
                                com.tencent.mm.plugin.scanner.model.l2.z(scanUIRectView.f150059t, 7, scanUIRectView.f150048l1);
                            } else if (this.f150118f) {
                                com.tencent.mm.plugin.scanner.model.l2.z(scanUIRectView.f150059t, 8, scanUIRectView.f150048l1);
                            }
                            this.f150117e = false;
                            this.f150118f = false;
                        }
                    }
                } else if (motionEvent.getPointerCount() == 2) {
                    motionEvent.getX(0);
                    motionEvent.getY(0);
                    motionEvent.getX(1);
                    motionEvent.getY(1);
                    float fPow = (float) (Math.pow(motionEvent.getX(0) - motionEvent.getX(1), 2.0d) + Math.pow(motionEvent.getY(0) - motionEvent.getY(1), 2.0d));
                    if (Math.abs(fPow - this.f150116d) > 400.0f) {
                        if (scanUIRectView.W) {
                            scanUIRectView.W = false;
                        }
                        if (fPow - this.f150116d > 0.0f) {
                            ((xc5.c) scanUIRectView.f201916e).o(2);
                            this.f150117e = true;
                        } else {
                            ((xc5.c) scanUIRectView.f201916e).o(3);
                            this.f150118f = true;
                        }
                        this.f150116d = fPow;
                    }
                } else if (motionEvent.getPointerCount() == 1 && scanUIRectView.I && !scanUIRectView.N) {
                    float rawX = motionEvent.getRawX() - scanUIRectView.L;
                    boolean z16 = scanUIRectView.f150047J;
                    if (rawX >= scanUIRectView.M && z16) {
                        fo3.s1 s1Var = scanUIRectView.H;
                        if (s1Var != null && s1Var.f232472d - 1 >= 0 && i17 < s1Var.f232471c.size()) {
                            s1Var.f232472d = i17;
                            ScanScrollTabView scanScrollTabView = s1Var.f232470b;
                            if (scanScrollTabView != null) {
                                scanScrollTabView.j(i17, 3);
                            }
                        }
                        scanUIRectView.f150047J = false;
                    } else if (rawX <= (-r5) && z16) {
                        fo3.s1 s1Var2 = scanUIRectView.H;
                        if (s1Var2 != null && (i16 = s1Var2.f232472d + 1) >= 0 && i16 < s1Var2.f232471c.size()) {
                            s1Var2.f232472d = i16;
                            ScanScrollTabView scanScrollTabView2 = s1Var2.f232470b;
                            if (scanScrollTabView2 != null) {
                                scanScrollTabView2.j(i16, 3);
                            }
                        }
                        scanUIRectView.f150047J = false;
                    }
                }
                GestureDetector gestureDetector = scanUIRectView.I1;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(motionEvent);
                Collections.reverse(arrayList2);
                ie0.a.d(gestureDetector, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/ui/ScanUIRectView$21", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
                ie0.a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList2.get(0)), "com/tencent/mm/plugin/scanner/ui/ScanUIRectView$21", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
                if (motionEvent.getAction() == 1) {
                    scanUIRectView.N = false;
                }
                ie0.a.i(true, this, "com/tencent/mm/plugin/scanner/ui/ScanUIRectView$21", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                return true;
            }
        });
        this.H1.alive();
        go3.e2 e2Var = this.f150062u1;
        if (e2Var != null) {
            e2Var.f254881k = System.currentTimeMillis();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:325:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x04a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:350:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x04b9  */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [android.hardware.Sensor, android.hardware.SensorManager, java.lang.Runnable, jn3.n] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void s() {
        /*
            Method dump skipped, instructions count: 1292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.s():void");
    }

    public void setActivity(Activity activity) {
        this.F = activity;
    }

    public void setBlackInterval(int i16) {
    }

    public void setBottomExtraHeight(int i16) {
        this.K = i16;
    }

    public void setDecodeSuccessFrameData(ScanDecodeFrameData scanDecodeFrameData) {
        BaseScanMaskView baseScanMaskView = this.f150055r;
        if (baseScanMaskView != null) {
            baseScanMaskView.setDecodeSuccessFrameData(scanDecodeFrameData);
        }
    }

    public void setDecorRect(Rect rect) {
        this.f150049o.setDecorRect(rect);
    }

    public void setDisableScanProductInMergeMode(boolean z16) {
        this.f150052p1 = z16;
    }

    public void setEnableOpenCamera(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "setEnableOpenCamera: %b", Boolean.valueOf(z16));
        this.Q = z16;
    }

    public void setEnableScanCodeProductMerge(boolean z16) {
        this.f150048l1 = z16;
    }

    public void setEnableScanGoodsDynamicWording(boolean z16) {
        this.f150071y0 = z16;
    }

    public void setEnableScrollSwitchTab(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "setEnableScrollSwitchTab: %b", Boolean.valueOf(z16));
        this.I = z16;
    }

    public void setFlashStatus(boolean z16) {
        ScanSharedMaskView scanSharedMaskView = this.f150053q;
        if (scanSharedMaskView != null) {
            scanSharedMaskView.setFlashStatus(z16);
        }
    }

    public void setIgnorePreviewFrame(boolean z16) {
        this.f150060t1 = z16;
    }

    public void setMyQrCodeVisible(boolean z16) {
        BaseScanMaskView baseScanMaskView = this.f150055r;
        if (baseScanMaskView instanceof ScanCodeMaskView) {
            ((ScanCodeMaskView) baseScanMaskView).setMyQrCodeButtonVisible(z16);
        }
    }

    public void setNetworkAvailable(boolean z16) {
        this.E = z16;
    }

    public void setScanCallback(ScanCallBack scanCallBack) {
        this.f150067x = scanCallBack;
    }

    public void setScanCodeReaders(int[] iArr) {
    }

    public void setScanMode(int i16) {
        this.f150059t = i16;
    }

    public void setScanProductCallback(fo3.k1 k1Var) {
        this.C = k1Var;
    }

    public void setScanProductOnItemClickListener(fo3.l1 l1Var) {
        this.D = l1Var;
    }

    public void setScanRequest(BaseScanRequest baseScanRequest) {
        this.f150068x0 = baseScanRequest;
    }

    public void setScanSource(int i16) {
        BaseScanMaskView baseScanMaskView = this.f150055r;
        if (baseScanMaskView != null) {
            baseScanMaskView.setScanSource(i16);
        }
    }

    public void setScrollTabController(fo3.s1 s1Var) {
        this.H = s1Var;
    }

    public void setShowScanTips(boolean z16) {
        this.f150061u = z16;
    }

    public void setSuccessMarkClickListener(com.tencent.mm.plugin.scanner.model.m2 m2Var) {
        BaseScanMaskView baseScanMaskView = this.f150055r;
        if (baseScanMaskView instanceof ScanCodeMaskView) {
            ((ScanCodeMaskView) baseScanMaskView).setSuccessMarkClickListener(m2Var);
        }
    }

    public final void t(boolean z16) {
        com.tencent.mm.plugin.scanner.model.w1 w1Var;
        BaseScanMaskView baseScanMaskView = this.f150055r;
        if (baseScanMaskView != null) {
            baseScanMaskView.m(z16);
        }
        ScanSharedMaskView scanSharedMaskView = this.f150053q;
        if (scanSharedMaskView != null) {
            View view = scanSharedMaskView.f150420i;
            if (view == null) {
                kotlin.jvm.internal.o.o("galleryButton");
                throw null;
            }
            view.getAlpha();
            if (!z16) {
                View view2 = scanSharedMaskView.f150420i;
                if (view2 == null) {
                    kotlin.jvm.internal.o.o("galleryButton");
                    throw null;
                }
                if (view2.getVisibility() == 0) {
                    View view3 = scanSharedMaskView.f150420i;
                    if (view3 == null) {
                        kotlin.jvm.internal.o.o("galleryButton");
                        throw null;
                    }
                    if (view3.getAlpha() < 1.0f) {
                        View view4 = scanSharedMaskView.f150420i;
                        if (view4 == null) {
                            kotlin.jvm.internal.o.o("galleryButton");
                            throw null;
                        }
                        go3.z2.a(view4, 0.0f, 1.0f, 200L, null);
                    }
                }
            }
        }
        com.tencent.mm.plugin.scanner.model.y yVar = this.G;
        if (yVar != null && (w1Var = ((BaseScanUI) yVar).V) != null) {
            ScanInfoMaskView scanInfoMaskView = w1Var.f149746d;
            if (scanInfoMaskView != null) {
                scanInfoMaskView.getVisibility();
                scanInfoMaskView.setVisibility(8);
                scanInfoMaskView.f150386y = true;
            }
            if (w1Var.f149749g == 4) {
                String str = w1Var.f149750h;
                ConcurrentHashMap concurrentHashMap = gc5.e0.f237327a;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanCodeNotRecognizeHelper", "[scanDecode] markCodeNotRecognizeTemp:" + str, null);
                if (!(str == null || str.length() == 0)) {
                    com.tencent.wechat.aff.iam_scan.w wVar = com.tencent.wechat.aff.iam_scan.w.f202924b;
                    go3.a2 a2Var = go3.a2.f254818a;
                    StringBuilder sb6 = new StringBuilder("getNoRecognizeDuration:");
                    go3.a2 a2Var2 = go3.a2.f254818a;
                    oh5.g gVar = go3.a2.f254828k;
                    sb6.append(((Number) ((oh5.n) gVar).getValue()).intValue());
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanDebugUtil", sb6.toString(), null);
                    wVar.c(str, ((Number) ((oh5.n) gVar).getValue()).intValue());
                }
            }
            w1Var.f149749g = 0;
            w1Var.f149750h = "";
        }
        fo3.s1 s1Var = this.H;
        if (s1Var != null) {
            s1Var.b(true);
        }
    }

    public void u(Object obj, com.tencent.mm.plugin.scanner.view.w0 w0Var, boolean z16, boolean z17) {
        if (!z16) {
            v(obj, w0Var, z17);
            return;
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        AnonymousClass14 anonymousClass14 = new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.14

            /* renamed from: d */
            public final /* synthetic */ Object f150086d;

            /* renamed from: e */
            public final /* synthetic */ com.tencent.mm.plugin.scanner.view.w0 f150087e;

            /* renamed from: f */
            public final /* synthetic */ boolean f150088f;

            public AnonymousClass14(Object obj2, com.tencent.mm.plugin.scanner.view.w0 w0Var2, boolean z172) {
                obj = obj2;
                w0Var = w0Var2;
                z = z172;
            }

            @Override // java.lang.Runnable
            public void run() {
                int i16 = ScanUIRectView.L1;
                ScanUIRectView.this.v(obj, w0Var, z);
            }
        };
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(anonymousClass14, 200L, false);
    }

    public final void v(Object obj, com.tencent.mm.plugin.scanner.view.w0 w0Var, boolean z16) {
        go3.e2 e2Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "onScanSuccess", null);
        Runnable runnable = this.C1;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        e();
        j();
        BaseScanMaskView baseScanMaskView = this.f150055r;
        if (baseScanMaskView != null) {
            baseScanMaskView.o(obj, w0Var);
            this.f150055r.i(this.f201915d);
        }
        ScanSharedMaskView scanSharedMaskView = this.f150053q;
        if (scanSharedMaskView != null) {
            if (z16) {
                View view = scanSharedMaskView.f150420i;
                if (view == null) {
                    kotlin.jvm.internal.o.o("galleryButton");
                    throw null;
                }
                go3.z2.a(view, 1.0f, 0.0f, 200L, null);
            }
            go3.v2 v2Var = scanSharedMaskView.f150430v;
            if (v2Var != null) {
                v2Var.a();
            }
            go3.v2 v2Var2 = scanSharedMaskView.f150429u;
            if (v2Var2 != null) {
                v2Var2.a();
            }
            TextView textView = scanSharedMaskView.f150416e;
            if (textView == null) {
                kotlin.jvm.internal.o.o("scanTitle");
                throw null;
            }
            textView.setVisibility(8);
            TextView textView2 = scanSharedMaskView.f150418g;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("scanToast");
                throw null;
            }
            textView2.setVisibility(8);
            scanSharedMaskView.f150431w = false;
            scanSharedMaskView.f150432x = false;
            ScannerFlashSwitcher scannerFlashSwitcher = scanSharedMaskView.f150419h;
            if (scannerFlashSwitcher == null) {
                kotlin.jvm.internal.o.o("flashSwitcher");
                throw null;
            }
            scannerFlashSwitcher.setVisibility(8);
        }
        if (!p() || (e2Var = this.f150062u1) == null) {
            return;
        }
        e2Var.f254884n = true;
    }

    public void w(boolean z16) {
        ScanSharedMaskView scanSharedMaskView = this.f150053q;
        if (scanSharedMaskView != null) {
            scanSharedMaskView.b(!z16);
        }
        BaseScanMaskView baseScanMaskView = this.f150055r;
        if (baseScanMaskView != null) {
            boolean z17 = !z16;
            if (z17) {
                if (baseScanMaskView.getAlpha() == 0.0f) {
                    go3.z2.a(baseScanMaskView, 0.0f, 1.0f, 200L, null);
                    return;
                }
            }
            if (z17) {
                baseScanMaskView.getClass();
                return;
            }
            if (baseScanMaskView.getAlpha() == 1.0f) {
                go3.z2.a(baseScanMaskView, 1.0f, 0.0f, 200L, null);
            }
        }
    }

    public void x() {
        Log.i("ScanView", "onStop");
        a();
        ScanCameraLightDetector.f150460l.d();
        tn.n.f365950a.b();
    }

    public void y(boolean z16) {
        com.tencent.mm.plugin.scanner.model.l2.a(this.f150059t);
        if (this.f150059t == 12) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.tencent.mm.plugin.scanner.model.i2 i2VarG = com.tencent.mm.plugin.scanner.model.l2.f149650a.g(12);
            if (i2VarG != null) {
                i2VarG.f149604g = jCurrentTimeMillis;
            }
        }
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            t(z16);
        } else {
            com.tencent.mm.sdk.platformtools.x3.h(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.15

                /* renamed from: d */
                public final /* synthetic */ boolean f150090d;

                public AnonymousClass15(boolean z162) {
                    z = z162;
                }

                @Override // java.lang.Runnable
                public void run() {
                    int i16 = ScanUIRectView.L1;
                    ScanUIRectView.this.t(z);
                }
            });
        }
    }

    public final void z(byte[] bArr) {
        int previewFormat;
        int i16;
        int previewFormat2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "processFrame", null);
        if (((xc5.c) this.f201916e).f422473c && ((dn3.a) this.f201916e).s()) {
            ScanCameraLightDetector scanCameraLightDetector = ScanCameraLightDetector.f150460l;
            Point point = ((dn3.a) this.f201916e).f422474d;
            scanCameraLightDetector.b(bArr, point.x, point.y);
        }
        int i17 = this.f150059t;
        if (i17 != 1 && i17 != 4 && i17 != 8) {
            if (i17 != 12) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "unknown scan mode %d", Integer.valueOf(i17));
                return;
            }
            if (this.f150065w != 0) {
                synchronized (this.f201916e) {
                    if (((xc5.c) this.f201916e).f422473c) {
                        xc5.e0 e0Var = this.f201916e;
                        Point point2 = ((xc5.c) e0Var).f422474d;
                        BaseScanRequest baseScanRequest = this.f150068x0;
                        boolean z16 = baseScanRequest instanceof ScanGoodsRequest ? ((ScanGoodsRequest) baseScanRequest).f149337u : true;
                        jn3.g gVar = jn3.g.f281459j;
                        int i18 = ((xc5.c) e0Var).f422479i;
                        int previewFormat3 = ((dn3.a) e0Var).f422471a.getParameters().getPreviewFormat();
                        gVar.getClass();
                        int length = bArr.length;
                        com.tencent.mm.plugin.scanner.model.h1.m(new jn3.a(gVar, bArr, point2, i18, previewFormat3, z16));
                    }
                }
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "handleCodeData", null);
        if (this.f150065w == 0 || !((xc5.c) this.f201916e).f422473c) {
            return;
        }
        Point point3 = ((xc5.c) this.f201916e).f422474d;
        if (point3 != null) {
            Rect scanCodeRect = getScanCodeRect();
            boolean z17 = this.B1;
            if (!z17 || (i16 = this.f150064v1) == 1) {
                Rect rectG = ((dn3.a) this.f201916e).g(scanCodeRect);
                BaseScanMaskView baseScanMaskView = this.f150055r;
                if (baseScanMaskView != null) {
                    baseScanMaskView.setPreviewRect(rectG);
                    this.f150055r.setScanRect(scanCodeRect);
                    this.f150055r.setVisibleResolution(this.P);
                    BaseScanMaskView baseScanMaskView2 = this.f150055r;
                    if (baseScanMaskView2 instanceof ScanCodeMaskView) {
                        ((ScanCodeMaskView) baseScanMaskView2).setNeedRotate(true);
                    }
                }
                gc5.k0 k0Var = gc5.k0.f237390a;
                xc5.e0 e0Var2 = this.f201916e;
                int i19 = ((xc5.c) e0Var2).f422479i;
                try {
                    previewFormat = ((dn3.a) e0Var2).f422471a.getParameters().getPreviewFormat();
                } catch (Throwable unused) {
                    previewFormat = 17;
                }
                k0Var.f(bArr, point3, i19, previewFormat, rectG, o(point3, ((xc5.c) this.f201916e).f422479i));
            } else if (z17 && i16 == 2) {
                Rect rect = new Rect(0, 0, this.D1, this.E1);
                BaseScanMaskView baseScanMaskView3 = this.f150055r;
                if (baseScanMaskView3 != null) {
                    baseScanMaskView3.setPreviewRect(rect);
                    this.f150055r.setScanRect(scanCodeRect);
                    this.f150055r.setVisibleResolution(this.P);
                    BaseScanMaskView baseScanMaskView4 = this.f150055r;
                    if (baseScanMaskView4 instanceof ScanCodeMaskView) {
                        ((ScanCodeMaskView) baseScanMaskView4).setNeedRotate(false);
                    }
                }
                gc5.k0 k0Var2 = gc5.k0.f237390a;
                Point point4 = new Point(this.D1, this.E1);
                try {
                    previewFormat2 = ((dn3.a) this.f201916e).f422471a.getParameters().getPreviewFormat();
                } catch (Throwable unused2) {
                    previewFormat2 = 17;
                }
                k0Var2.f(bArr, point4, 0, previewFormat2, rect, o(point3, ((xc5.c) this.f201916e).f422479i));
            }
        }
        if ("auto".equals(((xc5.c) this.f201916e).d(true)) || gc5.k0.f237390a.d() <= L1) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "change to FOCUS_MODE_AUTO", null);
        ((xc5.c) this.f201916e).j("auto");
        c(100L);
    }

    public ScanUIRectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f150059t = 1;
        this.f150061u = true;
        this.f150063v = true;
        this.E = false;
        this.I = true;
        this.f150047J = false;
        this.K = 0;
        this.M = 120;
        this.N = false;
        this.P = null;
        this.Q = true;
        this.R = true;
        this.S = new go3.c1();
        this.T = new go3.d1();
        this.U = false;
        this.V = 0;
        this.W = true;
        this.f150051p0 = false;
        this.f150071y0 = false;
        this.f150048l1 = false;
        this.f150052p1 = false;
        this.f150054q1 = false;
        this.f150056r1 = false;
        this.f150058s1 = true;
        this.f150060t1 = false;
        go3.e2 e2Var = new go3.e2();
        this.f150062u1 = e2Var;
        this.f150064v1 = 0;
        this.f150066w1 = 0L;
        this.f150069x1 = e2Var.f254872b;
        this.f150072y1 = false;
        this.f150074z1 = true;
        this.A1 = false;
        this.B1 = false;
        this.C1 = new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int i16 = ScanUIRectView.L1;
                ScanUIRectView scanUIRectView = ScanUIRectView.this;
                if (!scanUIRectView.p() || scanUIRectView.f150072y1) {
                    return;
                }
                scanUIRectView.f150074z1 = false;
                scanUIRectView.f150072y1 = true;
                com.tencent.mm.plugin.scanner.model.l2 l2Var = com.tencent.mm.plugin.scanner.model.l2.f149650a;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanReporter", "reportOnPreviewFrameNotCalled", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1259, 0);
                go3.e2 e2Var2 = scanUIRectView.f150062u1;
                if (e2Var2 != null) {
                    int i17 = e2Var2.f254877g;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "checkAndRetry retryType: %d, canRetry: %b", Integer.valueOf(i17), Boolean.valueOf(i17 != 1 ? i17 != 2 ? false : e2Var2.f254879i : e2Var2.f254878h));
                    if (i17 != 1 ? i17 != 2 ? false : e2Var2.f254879i : e2Var2.f254878h) {
                        if (i17 == 1) {
                            e2Var2.f254885o = true;
                            com.tencent.mm.plugin.scanner.model.l2.D(1);
                            try {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "checkAndReopenCamera", null);
                                scanUIRectView.h(new xc5.h() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.9
                                    public AnonymousClass9() {
                                    }

                                    @Override // xc5.h
                                    public void a() {
                                        ScanUIRectView scanUIRectView2 = ScanUIRectView.this;
                                        scanUIRectView2.f150064v1 = 1;
                                        scanUIRectView2.B1 = true;
                                        scanUIRectView2.q();
                                    }
                                });
                                return;
                            } catch (Exception e16) {
                                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanUIRectView", e16, "checkAnReopenCamera exception", new Object[0]);
                                return;
                            }
                        }
                        if (i17 == 2) {
                            e2Var2.f254885o = true;
                            scanUIRectView.B1 = true;
                            scanUIRectView.f150064v1 = i17;
                            com.tencent.mm.plugin.scanner.model.l2.D(2);
                            scanUIRectView.G(0L);
                        }
                    }
                }
            }
        };
        this.D1 = 0;
        this.E1 = 0;
        this.F1 = new hc5.b() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.16

            /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$16$2 */
            class AnonymousClass2 implements Runnable {

                /* renamed from: d */
                public final /* synthetic */ long f150093d;

                /* renamed from: e */
                public final /* synthetic */ List f150094e;

                /* renamed from: f */
                public final /* synthetic */ List f150095f;

                /* renamed from: g */
                public final /* synthetic */ Bundle f150096g;

                public AnonymousClass2(long j1622, List list42, List list222, Bundle bundle22) {
                    j = j1622;
                    list = list42;
                    list = list222;
                    bundle = bundle22;
                }

                @Override // java.lang.Runnable
                public void run() {
                    AnonymousClass16 anonymousClass16 = AnonymousClass16.this;
                    ScanUIRectView scanUIRectView = ScanUIRectView.this;
                    long j1622 = scanUIRectView.f150065w;
                    long j17 = j;
                    if (j1622 != j17 || j17 == 0) {
                        return;
                    }
                    scanUIRectView.F(com.tencent.wechat.aff.iam_scan.h0.DEFAULT);
                    List list42 = list;
                    ArrayList<? extends Parcelable> arrayList = new ArrayList<>(list42);
                    Iterator it = list.iterator();
                    int i16 = 0;
                    while (it.hasNext()) {
                        if (((QbarNative$QBarPoint) it.next()) != null) {
                            i16++;
                        }
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "onDecodeSuccess result size: %d, codePointCount: %d", Integer.valueOf(list42.size()), Integer.valueOf(i16));
                    Bundle bundle22 = new Bundle();
                    bundle22.putParcelableArrayList("result_qbar_result_list", arrayList);
                    bundle22.putInt("result_code_point_count", i16);
                    ScanUIRectView scanUIRectView2 = ScanUIRectView.this;
                    if (scanUIRectView2.getScanCodeRect() != null) {
                        bundle22.putFloatArray("result_code_image_rect", new float[]{r1.left, r1.top, r1.right, r1.bottom});
                    }
                    Bundle bundle222 = bundle;
                    if (bundle222 != null) {
                        bundle22.putAll(bundle222);
                    }
                    BaseScanMaskView baseScanMaskView = scanUIRectView2.f150055r;
                    if (baseScanMaskView != null && (baseScanMaskView instanceof ScanCodeMaskView)) {
                        ((ScanCodeMaskView) baseScanMaskView).I.cancel();
                    }
                    ScanCallBack scanCallBack = scanUIRectView2.f150067x;
                    if (scanCallBack != null) {
                        scanCallBack.a(scanUIRectView2.f150065w, bundle22);
                    }
                }
            }

            /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$16$3 */
            class AnonymousClass3 implements Runnable {

                /* renamed from: d */
                public final /* synthetic */ long f150098d;

                /* renamed from: e */
                public final /* synthetic */ Bundle f150099e;

                public AnonymousClass3(long j1622, Bundle bundle22) {
                    j = j1622;
                    bundle = bundle22;
                }

                @Override // java.lang.Runnable
                public void run() {
                    Bundle bundle22;
                    try {
                        long j1622 = j;
                        if (j1622 != ScanUIRectView.this.f150065w || j1622 == 0 || (bundle22 = bundle) == null || !bundle22.containsKey("param_zoom_ratio")) {
                            return;
                        }
                        float f16 = bundle.getFloat("param_zoom_ratio", 0.0f);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "zoom to scale %f", Float.valueOf(f16));
                        if (f16 > 0.0f) {
                            ScanUIRectView scanUIRectView = ScanUIRectView.this;
                            if (scanUIRectView.W && ((xc5.c) scanUIRectView.f201916e).f422473c) {
                                ((xc5.c) ScanUIRectView.this.f201916e).p((int) (((xc5.c) ScanUIRectView.this.f201916e).c() * f16));
                                gc5.d0 d0Var = gc5.d0.F;
                                d0Var.f237315q++;
                                d0Var.f237316r = f16 * d0Var.f237316r;
                                d0Var.f237317s = System.currentTimeMillis() - 0;
                            }
                        }
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanUIRectView", e16, "zoomToScale exception", new Object[0]);
                    }
                }
            }

            public AnonymousClass16() {
            }

            @Override // hc5.b
            public void a(long j1622, Bundle bundle22) {
                ScanUIRectView.this.post(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.16.3

                    /* renamed from: d */
                    public final /* synthetic */ long f150098d;

                    /* renamed from: e */
                    public final /* synthetic */ Bundle f150099e;

                    public AnonymousClass3(long j16222, Bundle bundle222) {
                        j = j16222;
                        bundle = bundle222;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        Bundle bundle222;
                        try {
                            long j16222 = j;
                            if (j16222 != ScanUIRectView.this.f150065w || j16222 == 0 || (bundle222 = bundle) == null || !bundle222.containsKey("param_zoom_ratio")) {
                                return;
                            }
                            float f16 = bundle.getFloat("param_zoom_ratio", 0.0f);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "zoom to scale %f", Float.valueOf(f16));
                            if (f16 > 0.0f) {
                                ScanUIRectView scanUIRectView = ScanUIRectView.this;
                                if (scanUIRectView.W && ((xc5.c) scanUIRectView.f201916e).f422473c) {
                                    ((xc5.c) ScanUIRectView.this.f201916e).p((int) (((xc5.c) ScanUIRectView.this.f201916e).c() * f16));
                                    gc5.d0 d0Var = gc5.d0.F;
                                    d0Var.f237315q++;
                                    d0Var.f237316r = f16 * d0Var.f237316r;
                                    d0Var.f237317s = System.currentTimeMillis() - 0;
                                }
                            }
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanUIRectView", e16, "zoomToScale exception", new Object[0]);
                        }
                    }
                });
            }

            @Override // hc5.b
            public void b(long j1622, List list42, List list222, List list3, Bundle bundle22) {
                String.format("scan code after decode %d", Long.valueOf(j1622));
                if (list42 == null || list42.isEmpty()) {
                    return;
                }
                ScanUIRectView.this.post(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.16.2

                    /* renamed from: d */
                    public final /* synthetic */ long f150093d;

                    /* renamed from: e */
                    public final /* synthetic */ List f150094e;

                    /* renamed from: f */
                    public final /* synthetic */ List f150095f;

                    /* renamed from: g */
                    public final /* synthetic */ Bundle f150096g;

                    public AnonymousClass2(long j16222, List list422, List list2222, Bundle bundle222) {
                        j = j16222;
                        list = list422;
                        list = list2222;
                        bundle = bundle222;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass16 anonymousClass16 = AnonymousClass16.this;
                        ScanUIRectView scanUIRectView = ScanUIRectView.this;
                        long j16222 = scanUIRectView.f150065w;
                        long j17 = j;
                        if (j16222 != j17 || j17 == 0) {
                            return;
                        }
                        scanUIRectView.F(com.tencent.wechat.aff.iam_scan.h0.DEFAULT);
                        List list422 = list;
                        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(list422);
                        Iterator it = list.iterator();
                        int i16 = 0;
                        while (it.hasNext()) {
                            if (((QbarNative$QBarPoint) it.next()) != null) {
                                i16++;
                            }
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "onDecodeSuccess result size: %d, codePointCount: %d", Integer.valueOf(list422.size()), Integer.valueOf(i16));
                        Bundle bundle222 = new Bundle();
                        bundle222.putParcelableArrayList("result_qbar_result_list", arrayList);
                        bundle222.putInt("result_code_point_count", i16);
                        ScanUIRectView scanUIRectView2 = ScanUIRectView.this;
                        if (scanUIRectView2.getScanCodeRect() != null) {
                            bundle222.putFloatArray("result_code_image_rect", new float[]{r1.left, r1.top, r1.right, r1.bottom});
                        }
                        Bundle bundle2222 = bundle;
                        if (bundle2222 != null) {
                            bundle222.putAll(bundle2222);
                        }
                        BaseScanMaskView baseScanMaskView = scanUIRectView2.f150055r;
                        if (baseScanMaskView != null && (baseScanMaskView instanceof ScanCodeMaskView)) {
                            ((ScanCodeMaskView) baseScanMaskView).I.cancel();
                        }
                        ScanCallBack scanCallBack = scanUIRectView2.f150067x;
                        if (scanCallBack != null) {
                            scanCallBack.a(scanUIRectView2.f150065w, bundle222);
                        }
                    }
                });
            }

            @Override // hc5.b
            public void c(long j16, long j17) {
                ScanUIRectView scanUIRectView = ScanUIRectView.this;
                if (j16 != scanUIRectView.f150065w || j16 == 0) {
                    return;
                }
                scanUIRectView.k(j17);
            }

            @Override // hc5.b
            public void d(byte[] bArr) {
                ScanUIRectView scanUIRectView = ScanUIRectView.this;
                if (!scanUIRectView.f150048l1) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanUIRectView", "enableScanCodeProductMerge false, return", null);
                    return;
                }
                if (scanUIRectView.f150052p1) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanUIRectView", "disableScanProductInMergeMode true, return", null);
                    return;
                }
                try {
                    if (((xc5.c) scanUIRectView.f201916e).f422472b) {
                        jn3.q qVar = jn3.q.f281506u;
                        xc5.e0 e0Var = ScanUIRectView.this.f201916e;
                        qVar.a(bArr, ((xc5.c) e0Var).f422474d, ((xc5.c) e0Var).f422479i, ((dn3.a) e0Var).f422471a.getParameters().getPreviewFormat(), true);
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanUIRectView", e16, "", new Object[0]);
                }
            }
        };
        this.G1 = new jn3.d() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.17

            /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$17$1 */
            class AnonymousClass1 implements Runnable {

                /* renamed from: d */
                public final /* synthetic */ long f150102d;

                /* renamed from: e */
                public final /* synthetic */ Bundle f150103e;

                public AnonymousClass1(long j1622, Bundle bundle22) {
                    j = j1622;
                    bundle = bundle22;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ScanCallBack scanCallBack;
                    ScanUIRectView scanUIRectView = ScanUIRectView.this;
                    long j1622 = scanUIRectView.f150065w;
                    if (j != j1622 || j1622 == 0 || (scanCallBack = scanUIRectView.f150067x) == null) {
                        return;
                    }
                    scanCallBack.a(j1622, bundle);
                }
            }

            /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$17$2 */
            class AnonymousClass2 implements Runnable {

                /* renamed from: d */
                public final /* synthetic */ long f150105d;

                /* renamed from: e */
                public final /* synthetic */ long f150106e;

                public AnonymousClass2(long j1622, long j1722) {
                    j = j1622;
                    j = j1722;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ScanUIRectView scanUIRectView = ScanUIRectView.this;
                    long j1622 = scanUIRectView.f150065w;
                    if (j1622 != j || j1622 == 0) {
                        return;
                    }
                    scanUIRectView.k(j);
                }
            }

            /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$17$3 */
            class AnonymousClass3 implements Runnable {

                /* renamed from: d */
                public final /* synthetic */ com.tencent.mm.plugin.scanner.model.x1 f150108d;

                public AnonymousClass3(com.tencent.mm.plugin.scanner.model.x1 x1Var22) {
                    x1Var = x1Var22;
                }

                @Override // java.lang.Runnable
                public void run() {
                    com.tencent.mm.plugin.scanner.model.x1 x1Var22 = x1Var;
                    if (x1Var22 != null) {
                        BaseScanMaskView baseScanMaskView = ScanUIRectView.this.f150055r;
                        if (baseScanMaskView instanceof ScanGoodsMaskView) {
                            ScanGoodsMaskView scanGoodsMaskView = (ScanGoodsMaskView) baseScanMaskView;
                            scanGoodsMaskView.getClass();
                            if (scanGoodsMaskView.isViewDestroy) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanGoodsMaskView", "addAnimationScanDots isViewDestroy", null);
                                return;
                            }
                            ScanPoint[] scanPointArr = x1Var22.f149759a;
                            if (scanPointArr == null) {
                                return;
                            }
                            int i16 = x1Var22.f149760b;
                            for (int i17 = 0; i17 < i16; i17++) {
                                ScanPoint scanPoint = (ScanPoint) ph5.z.Q(scanPointArr, i17);
                                if (scanPoint != null) {
                                    scanPoint.getId();
                                }
                                if (scanPoint != null) {
                                    scanPoint.getX();
                                }
                                if (scanPoint != null) {
                                    scanPoint.getY();
                                }
                            }
                            ScanAnimationDotsView scanAnimationDotsView = scanGoodsMaskView.f150300w;
                            if (scanAnimationDotsView == null) {
                                kotlin.jvm.internal.o.o("animationDotsView");
                                throw null;
                            }
                            eo3.g gVar = scanAnimationDotsView.f150287d;
                            if (gVar != null) {
                                ((eo3.b) gVar).b(x1Var22);
                            }
                        }
                    }
                }
            }

            public AnonymousClass17() {
            }

            @Override // jn3.d
            public void a(long j1622, long j1722) {
                ScanUIRectView.this.post(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.17.2

                    /* renamed from: d */
                    public final /* synthetic */ long f150105d;

                    /* renamed from: e */
                    public final /* synthetic */ long f150106e;

                    public AnonymousClass2(long j16222, long j17222) {
                        j = j16222;
                        j = j17222;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        ScanUIRectView scanUIRectView = ScanUIRectView.this;
                        long j16222 = scanUIRectView.f150065w;
                        if (j16222 != j || j16222 == 0) {
                            return;
                        }
                        scanUIRectView.k(j);
                    }
                });
            }

            @Override // jn3.d
            public void b(long j1622, Bundle bundle22) {
                if (bundle22 == null || !bundle22.getBoolean("result_is_best_img", false)) {
                    return;
                }
                ScanUIRectView.this.post(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.17.1

                    /* renamed from: d */
                    public final /* synthetic */ long f150102d;

                    /* renamed from: e */
                    public final /* synthetic */ Bundle f150103e;

                    public AnonymousClass1(long j16222, Bundle bundle222) {
                        j = j16222;
                        bundle = bundle222;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        ScanCallBack scanCallBack;
                        ScanUIRectView scanUIRectView = ScanUIRectView.this;
                        long j16222 = scanUIRectView.f150065w;
                        if (j != j16222 || j16222 == 0 || (scanCallBack = scanUIRectView.f150067x) == null) {
                            return;
                        }
                        scanCallBack.a(j16222, bundle);
                    }
                });
            }

            @Override // jn3.d
            public void c(com.tencent.mm.plugin.scanner.model.x1 x1Var22) {
                ScanUIRectView.this.post(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.17.3

                    /* renamed from: d */
                    public final /* synthetic */ com.tencent.mm.plugin.scanner.model.x1 f150108d;

                    public AnonymousClass3(com.tencent.mm.plugin.scanner.model.x1 x1Var222) {
                        x1Var = x1Var222;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        com.tencent.mm.plugin.scanner.model.x1 x1Var222 = x1Var;
                        if (x1Var222 != null) {
                            BaseScanMaskView baseScanMaskView = ScanUIRectView.this.f150055r;
                            if (baseScanMaskView instanceof ScanGoodsMaskView) {
                                ScanGoodsMaskView scanGoodsMaskView = (ScanGoodsMaskView) baseScanMaskView;
                                scanGoodsMaskView.getClass();
                                if (scanGoodsMaskView.isViewDestroy) {
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanGoodsMaskView", "addAnimationScanDots isViewDestroy", null);
                                    return;
                                }
                                ScanPoint[] scanPointArr = x1Var222.f149759a;
                                if (scanPointArr == null) {
                                    return;
                                }
                                int i16 = x1Var222.f149760b;
                                for (int i17 = 0; i17 < i16; i17++) {
                                    ScanPoint scanPoint = (ScanPoint) ph5.z.Q(scanPointArr, i17);
                                    if (scanPoint != null) {
                                        scanPoint.getId();
                                    }
                                    if (scanPoint != null) {
                                        scanPoint.getX();
                                    }
                                    if (scanPoint != null) {
                                        scanPoint.getY();
                                    }
                                }
                                ScanAnimationDotsView scanAnimationDotsView = scanGoodsMaskView.f150300w;
                                if (scanAnimationDotsView == null) {
                                    kotlin.jvm.internal.o.o("animationDotsView");
                                    throw null;
                                }
                                eo3.g gVar = scanAnimationDotsView.f150287d;
                                if (gVar != null) {
                                    ((eo3.b) gVar).b(x1Var222);
                                }
                            }
                        }
                    }
                });
            }
        };
        this.H1 = new IListener<ScanFlashSwitchEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.19
            public AnonymousClass19(androidx.lifecycle.y yVar) {
                super(yVar);
                this.__eventId = 208336003;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                int i16 = ((ScanFlashSwitchEvent) iEvent).f52076g.f214181a;
                ScanUIRectView scanUIRectView = ScanUIRectView.this;
                if (i16 == 1) {
                    int i17 = ScanUIRectView.L1;
                    dn3.a aVar = (dn3.a) scanUIRectView.f201916e;
                    if (!aVar.f422480j) {
                        aVar.t();
                    }
                } else {
                    int i18 = ScanUIRectView.L1;
                    dn3.a aVar2 = (dn3.a) scanUIRectView.f201916e;
                    if (aVar2.f422480j) {
                        aVar2.q();
                    }
                }
                return true;
            }
        };
        this.I1 = new GestureDetector(new GestureDetector.SimpleOnGestureListener() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.20
            public AnonymousClass20() {
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
            public boolean onContextClick(MotionEvent motionEvent) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(motionEvent);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/scanner/ui/ScanUIRectView$20", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z", this, array);
                boolean zOnContextClick = super.onContextClick(motionEvent);
                ie0.a.i(zOnContextClick, this, "com/tencent/mm/plugin/scanner/ui/ScanUIRectView$20", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z");
                return zOnContextClick;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(motionEvent);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/scanner/ui/ScanUIRectView$20", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
                motionEvent.getActionIndex();
                motionEvent.getX(motionEvent.getActionIndex());
                motionEvent.getY(motionEvent.getActionIndex());
                int i16 = ScanUIRectView.L1;
                ScanUIRectView scanUIRectView = ScanUIRectView.this;
                xc5.e0 e0Var = scanUIRectView.f201916e;
                if (((dn3.a) e0Var).f422482l != ((dn3.a) e0Var).f422483m) {
                    ((dn3.a) e0Var).o(1);
                    com.tencent.mm.plugin.scanner.model.l2.z(scanUIRectView.f150059t, 6, scanUIRectView.f150048l1);
                } else {
                    ((dn3.a) e0Var).o(4);
                    com.tencent.mm.plugin.scanner.model.l2.z(scanUIRectView.f150059t, 5, scanUIRectView.f150048l1);
                }
                ie0.a.i(true, this, "com/tencent/mm/plugin/scanner/ui/ScanUIRectView$20", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
                int i16;
                int i17;
                ScanUIRectView scanUIRectView = ScanUIRectView.this;
                boolean z16 = scanUIRectView.f150047J;
                boolean z17 = scanUIRectView.I;
                if (!scanUIRectView.N && z17 && Math.abs(f16) > Math.abs(f17)) {
                    if (f16 < -1200.0f && scanUIRectView.f150047J) {
                        fo3.s1 s1Var = scanUIRectView.H;
                        if (s1Var != null && (i17 = s1Var.f232472d + 1) >= 0 && i17 < s1Var.f232471c.size()) {
                            s1Var.f232472d = i17;
                            ScanScrollTabView scanScrollTabView = s1Var.f232470b;
                            if (scanScrollTabView != null) {
                                scanScrollTabView.j(i17, 3);
                            }
                        }
                        scanUIRectView.f150047J = false;
                    } else if (f16 > 1200.0f && scanUIRectView.f150047J) {
                        fo3.s1 s1Var2 = scanUIRectView.H;
                        if (s1Var2 != null && s1Var2.f232472d - 1 >= 0 && i16 < s1Var2.f232471c.size()) {
                            s1Var2.f232472d = i16;
                            ScanScrollTabView scanScrollTabView2 = s1Var2.f232470b;
                            if (scanScrollTabView2 != null) {
                                scanScrollTabView2.j(i16, 3);
                            }
                        }
                        scanUIRectView.f150047J = false;
                    }
                }
                return super.onFling(motionEvent, motionEvent2, f16, f17);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent motionEvent) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(motionEvent);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/scanner/ui/ScanUIRectView$20", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
                super.onLongPress(motionEvent);
                ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/ScanUIRectView$20", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(motionEvent);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/scanner/ui/ScanUIRectView$20", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
                boolean zOnSingleTapUp = super.onSingleTapUp(motionEvent);
                ie0.a.i(zOnSingleTapUp, this, "com/tencent/mm/plugin/scanner/ui/ScanUIRectView$20", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
                return zOnSingleTapUp;
            }
        });
        this.K1 = new TakeShotByTextureHandler(Looper.getMainLooper());
    }

    public ScanUIRectView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f150059t = 1;
        this.f150061u = true;
        this.f150063v = true;
        this.E = false;
        this.I = true;
        this.f150047J = false;
        this.K = 0;
        this.M = 120;
        this.N = false;
        this.P = null;
        this.Q = true;
        this.R = true;
        this.S = new go3.c1();
        this.T = new go3.d1();
        this.U = false;
        this.V = 0;
        this.W = true;
        this.f150051p0 = false;
        this.f150071y0 = false;
        this.f150048l1 = false;
        this.f150052p1 = false;
        this.f150054q1 = false;
        this.f150056r1 = false;
        this.f150058s1 = true;
        this.f150060t1 = false;
        go3.e2 e2Var = new go3.e2();
        this.f150062u1 = e2Var;
        this.f150064v1 = 0;
        this.f150066w1 = 0L;
        this.f150069x1 = e2Var.f254872b;
        this.f150072y1 = false;
        this.f150074z1 = true;
        this.A1 = false;
        this.B1 = false;
        this.C1 = new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int i162 = ScanUIRectView.L1;
                ScanUIRectView scanUIRectView = ScanUIRectView.this;
                if (!scanUIRectView.p() || scanUIRectView.f150072y1) {
                    return;
                }
                scanUIRectView.f150074z1 = false;
                scanUIRectView.f150072y1 = true;
                com.tencent.mm.plugin.scanner.model.l2 l2Var = com.tencent.mm.plugin.scanner.model.l2.f149650a;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanReporter", "reportOnPreviewFrameNotCalled", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1259, 0);
                go3.e2 e2Var2 = scanUIRectView.f150062u1;
                if (e2Var2 != null) {
                    int i17 = e2Var2.f254877g;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "checkAndRetry retryType: %d, canRetry: %b", Integer.valueOf(i17), Boolean.valueOf(i17 != 1 ? i17 != 2 ? false : e2Var2.f254879i : e2Var2.f254878h));
                    if (i17 != 1 ? i17 != 2 ? false : e2Var2.f254879i : e2Var2.f254878h) {
                        if (i17 == 1) {
                            e2Var2.f254885o = true;
                            com.tencent.mm.plugin.scanner.model.l2.D(1);
                            try {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "checkAndReopenCamera", null);
                                scanUIRectView.h(new xc5.h() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.9
                                    public AnonymousClass9() {
                                    }

                                    @Override // xc5.h
                                    public void a() {
                                        ScanUIRectView scanUIRectView2 = ScanUIRectView.this;
                                        scanUIRectView2.f150064v1 = 1;
                                        scanUIRectView2.B1 = true;
                                        scanUIRectView2.q();
                                    }
                                });
                                return;
                            } catch (Exception e16) {
                                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanUIRectView", e16, "checkAnReopenCamera exception", new Object[0]);
                                return;
                            }
                        }
                        if (i17 == 2) {
                            e2Var2.f254885o = true;
                            scanUIRectView.B1 = true;
                            scanUIRectView.f150064v1 = i17;
                            com.tencent.mm.plugin.scanner.model.l2.D(2);
                            scanUIRectView.G(0L);
                        }
                    }
                }
            }
        };
        this.D1 = 0;
        this.E1 = 0;
        this.F1 = new hc5.b() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.16

            /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$16$2 */
            class AnonymousClass2 implements Runnable {

                /* renamed from: d */
                public final /* synthetic */ long f150093d;

                /* renamed from: e */
                public final /* synthetic */ List f150094e;

                /* renamed from: f */
                public final /* synthetic */ List f150095f;

                /* renamed from: g */
                public final /* synthetic */ Bundle f150096g;

                public AnonymousClass2(long j16222, List list422, List list2222, Bundle bundle222) {
                    j = j16222;
                    list = list422;
                    list = list2222;
                    bundle = bundle222;
                }

                @Override // java.lang.Runnable
                public void run() {
                    AnonymousClass16 anonymousClass16 = AnonymousClass16.this;
                    ScanUIRectView scanUIRectView = ScanUIRectView.this;
                    long j16222 = scanUIRectView.f150065w;
                    long j17 = j;
                    if (j16222 != j17 || j17 == 0) {
                        return;
                    }
                    scanUIRectView.F(com.tencent.wechat.aff.iam_scan.h0.DEFAULT);
                    List list422 = list;
                    ArrayList<? extends Parcelable> arrayList = new ArrayList<>(list422);
                    Iterator it = list.iterator();
                    int i16 = 0;
                    while (it.hasNext()) {
                        if (((QbarNative$QBarPoint) it.next()) != null) {
                            i16++;
                        }
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "onDecodeSuccess result size: %d, codePointCount: %d", Integer.valueOf(list422.size()), Integer.valueOf(i16));
                    Bundle bundle222 = new Bundle();
                    bundle222.putParcelableArrayList("result_qbar_result_list", arrayList);
                    bundle222.putInt("result_code_point_count", i16);
                    ScanUIRectView scanUIRectView2 = ScanUIRectView.this;
                    if (scanUIRectView2.getScanCodeRect() != null) {
                        bundle222.putFloatArray("result_code_image_rect", new float[]{r1.left, r1.top, r1.right, r1.bottom});
                    }
                    Bundle bundle2222 = bundle;
                    if (bundle2222 != null) {
                        bundle222.putAll(bundle2222);
                    }
                    BaseScanMaskView baseScanMaskView = scanUIRectView2.f150055r;
                    if (baseScanMaskView != null && (baseScanMaskView instanceof ScanCodeMaskView)) {
                        ((ScanCodeMaskView) baseScanMaskView).I.cancel();
                    }
                    ScanCallBack scanCallBack = scanUIRectView2.f150067x;
                    if (scanCallBack != null) {
                        scanCallBack.a(scanUIRectView2.f150065w, bundle222);
                    }
                }
            }

            /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$16$3 */
            class AnonymousClass3 implements Runnable {

                /* renamed from: d */
                public final /* synthetic */ long f150098d;

                /* renamed from: e */
                public final /* synthetic */ Bundle f150099e;

                public AnonymousClass3(long j16222, Bundle bundle222) {
                    j = j16222;
                    bundle = bundle222;
                }

                @Override // java.lang.Runnable
                public void run() {
                    Bundle bundle222;
                    try {
                        long j16222 = j;
                        if (j16222 != ScanUIRectView.this.f150065w || j16222 == 0 || (bundle222 = bundle) == null || !bundle222.containsKey("param_zoom_ratio")) {
                            return;
                        }
                        float f16 = bundle.getFloat("param_zoom_ratio", 0.0f);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "zoom to scale %f", Float.valueOf(f16));
                        if (f16 > 0.0f) {
                            ScanUIRectView scanUIRectView = ScanUIRectView.this;
                            if (scanUIRectView.W && ((xc5.c) scanUIRectView.f201916e).f422473c) {
                                ((xc5.c) ScanUIRectView.this.f201916e).p((int) (((xc5.c) ScanUIRectView.this.f201916e).c() * f16));
                                gc5.d0 d0Var = gc5.d0.F;
                                d0Var.f237315q++;
                                d0Var.f237316r = f16 * d0Var.f237316r;
                                d0Var.f237317s = System.currentTimeMillis() - 0;
                            }
                        }
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanUIRectView", e16, "zoomToScale exception", new Object[0]);
                    }
                }
            }

            public AnonymousClass16() {
            }

            @Override // hc5.b
            public void a(long j16222, Bundle bundle222) {
                ScanUIRectView.this.post(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.16.3

                    /* renamed from: d */
                    public final /* synthetic */ long f150098d;

                    /* renamed from: e */
                    public final /* synthetic */ Bundle f150099e;

                    public AnonymousClass3(long j162222, Bundle bundle2222) {
                        j = j162222;
                        bundle = bundle2222;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        Bundle bundle2222;
                        try {
                            long j162222 = j;
                            if (j162222 != ScanUIRectView.this.f150065w || j162222 == 0 || (bundle2222 = bundle) == null || !bundle2222.containsKey("param_zoom_ratio")) {
                                return;
                            }
                            float f16 = bundle.getFloat("param_zoom_ratio", 0.0f);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "zoom to scale %f", Float.valueOf(f16));
                            if (f16 > 0.0f) {
                                ScanUIRectView scanUIRectView = ScanUIRectView.this;
                                if (scanUIRectView.W && ((xc5.c) scanUIRectView.f201916e).f422473c) {
                                    ((xc5.c) ScanUIRectView.this.f201916e).p((int) (((xc5.c) ScanUIRectView.this.f201916e).c() * f16));
                                    gc5.d0 d0Var = gc5.d0.F;
                                    d0Var.f237315q++;
                                    d0Var.f237316r = f16 * d0Var.f237316r;
                                    d0Var.f237317s = System.currentTimeMillis() - 0;
                                }
                            }
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanUIRectView", e16, "zoomToScale exception", new Object[0]);
                        }
                    }
                });
            }

            @Override // hc5.b
            public void b(long j16222, List list422, List list2222, List list3, Bundle bundle222) {
                String.format("scan code after decode %d", Long.valueOf(j16222));
                if (list422 == null || list422.isEmpty()) {
                    return;
                }
                ScanUIRectView.this.post(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.16.2

                    /* renamed from: d */
                    public final /* synthetic */ long f150093d;

                    /* renamed from: e */
                    public final /* synthetic */ List f150094e;

                    /* renamed from: f */
                    public final /* synthetic */ List f150095f;

                    /* renamed from: g */
                    public final /* synthetic */ Bundle f150096g;

                    public AnonymousClass2(long j162222, List list4222, List list22222, Bundle bundle2222) {
                        j = j162222;
                        list = list4222;
                        list = list22222;
                        bundle = bundle2222;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass16 anonymousClass16 = AnonymousClass16.this;
                        ScanUIRectView scanUIRectView = ScanUIRectView.this;
                        long j162222 = scanUIRectView.f150065w;
                        long j17 = j;
                        if (j162222 != j17 || j17 == 0) {
                            return;
                        }
                        scanUIRectView.F(com.tencent.wechat.aff.iam_scan.h0.DEFAULT);
                        List list4222 = list;
                        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(list4222);
                        Iterator it = list.iterator();
                        int i162 = 0;
                        while (it.hasNext()) {
                            if (((QbarNative$QBarPoint) it.next()) != null) {
                                i162++;
                            }
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUIRectView", "onDecodeSuccess result size: %d, codePointCount: %d", Integer.valueOf(list4222.size()), Integer.valueOf(i162));
                        Bundle bundle2222 = new Bundle();
                        bundle2222.putParcelableArrayList("result_qbar_result_list", arrayList);
                        bundle2222.putInt("result_code_point_count", i162);
                        ScanUIRectView scanUIRectView2 = ScanUIRectView.this;
                        if (scanUIRectView2.getScanCodeRect() != null) {
                            bundle2222.putFloatArray("result_code_image_rect", new float[]{r1.left, r1.top, r1.right, r1.bottom});
                        }
                        Bundle bundle22222 = bundle;
                        if (bundle22222 != null) {
                            bundle2222.putAll(bundle22222);
                        }
                        BaseScanMaskView baseScanMaskView = scanUIRectView2.f150055r;
                        if (baseScanMaskView != null && (baseScanMaskView instanceof ScanCodeMaskView)) {
                            ((ScanCodeMaskView) baseScanMaskView).I.cancel();
                        }
                        ScanCallBack scanCallBack = scanUIRectView2.f150067x;
                        if (scanCallBack != null) {
                            scanCallBack.a(scanUIRectView2.f150065w, bundle2222);
                        }
                    }
                });
            }

            @Override // hc5.b
            public void c(long j16, long j17) {
                ScanUIRectView scanUIRectView = ScanUIRectView.this;
                if (j16 != scanUIRectView.f150065w || j16 == 0) {
                    return;
                }
                scanUIRectView.k(j17);
            }

            @Override // hc5.b
            public void d(byte[] bArr) {
                ScanUIRectView scanUIRectView = ScanUIRectView.this;
                if (!scanUIRectView.f150048l1) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanUIRectView", "enableScanCodeProductMerge false, return", null);
                    return;
                }
                if (scanUIRectView.f150052p1) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanUIRectView", "disableScanProductInMergeMode true, return", null);
                    return;
                }
                try {
                    if (((xc5.c) scanUIRectView.f201916e).f422472b) {
                        jn3.q qVar = jn3.q.f281506u;
                        xc5.e0 e0Var = ScanUIRectView.this.f201916e;
                        qVar.a(bArr, ((xc5.c) e0Var).f422474d, ((xc5.c) e0Var).f422479i, ((dn3.a) e0Var).f422471a.getParameters().getPreviewFormat(), true);
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanUIRectView", e16, "", new Object[0]);
                }
            }
        };
        this.G1 = new jn3.d() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.17

            /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$17$1 */
            class AnonymousClass1 implements Runnable {

                /* renamed from: d */
                public final /* synthetic */ long f150102d;

                /* renamed from: e */
                public final /* synthetic */ Bundle f150103e;

                public AnonymousClass1(long j16222, Bundle bundle222) {
                    j = j16222;
                    bundle = bundle222;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ScanCallBack scanCallBack;
                    ScanUIRectView scanUIRectView = ScanUIRectView.this;
                    long j16222 = scanUIRectView.f150065w;
                    if (j != j16222 || j16222 == 0 || (scanCallBack = scanUIRectView.f150067x) == null) {
                        return;
                    }
                    scanCallBack.a(j16222, bundle);
                }
            }

            /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$17$2 */
            class AnonymousClass2 implements Runnable {

                /* renamed from: d */
                public final /* synthetic */ long f150105d;

                /* renamed from: e */
                public final /* synthetic */ long f150106e;

                public AnonymousClass2(long j16222, long j17222) {
                    j = j16222;
                    j = j17222;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ScanUIRectView scanUIRectView = ScanUIRectView.this;
                    long j16222 = scanUIRectView.f150065w;
                    if (j16222 != j || j16222 == 0) {
                        return;
                    }
                    scanUIRectView.k(j);
                }
            }

            /* renamed from: com.tencent.mm.plugin.scanner.ui.ScanUIRectView$17$3 */
            class AnonymousClass3 implements Runnable {

                /* renamed from: d */
                public final /* synthetic */ com.tencent.mm.plugin.scanner.model.x1 f150108d;

                public AnonymousClass3(com.tencent.mm.plugin.scanner.model.x1 x1Var222) {
                    x1Var = x1Var222;
                }

                @Override // java.lang.Runnable
                public void run() {
                    com.tencent.mm.plugin.scanner.model.x1 x1Var222 = x1Var;
                    if (x1Var222 != null) {
                        BaseScanMaskView baseScanMaskView = ScanUIRectView.this.f150055r;
                        if (baseScanMaskView instanceof ScanGoodsMaskView) {
                            ScanGoodsMaskView scanGoodsMaskView = (ScanGoodsMaskView) baseScanMaskView;
                            scanGoodsMaskView.getClass();
                            if (scanGoodsMaskView.isViewDestroy) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanGoodsMaskView", "addAnimationScanDots isViewDestroy", null);
                                return;
                            }
                            ScanPoint[] scanPointArr = x1Var222.f149759a;
                            if (scanPointArr == null) {
                                return;
                            }
                            int i16 = x1Var222.f149760b;
                            for (int i17 = 0; i17 < i16; i17++) {
                                ScanPoint scanPoint = (ScanPoint) ph5.z.Q(scanPointArr, i17);
                                if (scanPoint != null) {
                                    scanPoint.getId();
                                }
                                if (scanPoint != null) {
                                    scanPoint.getX();
                                }
                                if (scanPoint != null) {
                                    scanPoint.getY();
                                }
                            }
                            ScanAnimationDotsView scanAnimationDotsView = scanGoodsMaskView.f150300w;
                            if (scanAnimationDotsView == null) {
                                kotlin.jvm.internal.o.o("animationDotsView");
                                throw null;
                            }
                            eo3.g gVar = scanAnimationDotsView.f150287d;
                            if (gVar != null) {
                                ((eo3.b) gVar).b(x1Var222);
                            }
                        }
                    }
                }
            }

            public AnonymousClass17() {
            }

            @Override // jn3.d
            public void a(long j16222, long j17222) {
                ScanUIRectView.this.post(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.17.2

                    /* renamed from: d */
                    public final /* synthetic */ long f150105d;

                    /* renamed from: e */
                    public final /* synthetic */ long f150106e;

                    public AnonymousClass2(long j162222, long j172222) {
                        j = j162222;
                        j = j172222;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        ScanUIRectView scanUIRectView = ScanUIRectView.this;
                        long j162222 = scanUIRectView.f150065w;
                        if (j162222 != j || j162222 == 0) {
                            return;
                        }
                        scanUIRectView.k(j);
                    }
                });
            }

            @Override // jn3.d
            public void b(long j16222, Bundle bundle222) {
                if (bundle222 == null || !bundle222.getBoolean("result_is_best_img", false)) {
                    return;
                }
                ScanUIRectView.this.post(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.17.1

                    /* renamed from: d */
                    public final /* synthetic */ long f150102d;

                    /* renamed from: e */
                    public final /* synthetic */ Bundle f150103e;

                    public AnonymousClass1(long j162222, Bundle bundle2222) {
                        j = j162222;
                        bundle = bundle2222;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        ScanCallBack scanCallBack;
                        ScanUIRectView scanUIRectView = ScanUIRectView.this;
                        long j162222 = scanUIRectView.f150065w;
                        if (j != j162222 || j162222 == 0 || (scanCallBack = scanUIRectView.f150067x) == null) {
                            return;
                        }
                        scanCallBack.a(j162222, bundle);
                    }
                });
            }

            @Override // jn3.d
            public void c(com.tencent.mm.plugin.scanner.model.x1 x1Var222) {
                ScanUIRectView.this.post(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.17.3

                    /* renamed from: d */
                    public final /* synthetic */ com.tencent.mm.plugin.scanner.model.x1 f150108d;

                    public AnonymousClass3(com.tencent.mm.plugin.scanner.model.x1 x1Var2222) {
                        x1Var = x1Var2222;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        com.tencent.mm.plugin.scanner.model.x1 x1Var2222 = x1Var;
                        if (x1Var2222 != null) {
                            BaseScanMaskView baseScanMaskView = ScanUIRectView.this.f150055r;
                            if (baseScanMaskView instanceof ScanGoodsMaskView) {
                                ScanGoodsMaskView scanGoodsMaskView = (ScanGoodsMaskView) baseScanMaskView;
                                scanGoodsMaskView.getClass();
                                if (scanGoodsMaskView.isViewDestroy) {
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanGoodsMaskView", "addAnimationScanDots isViewDestroy", null);
                                    return;
                                }
                                ScanPoint[] scanPointArr = x1Var2222.f149759a;
                                if (scanPointArr == null) {
                                    return;
                                }
                                int i162 = x1Var2222.f149760b;
                                for (int i17 = 0; i17 < i162; i17++) {
                                    ScanPoint scanPoint = (ScanPoint) ph5.z.Q(scanPointArr, i17);
                                    if (scanPoint != null) {
                                        scanPoint.getId();
                                    }
                                    if (scanPoint != null) {
                                        scanPoint.getX();
                                    }
                                    if (scanPoint != null) {
                                        scanPoint.getY();
                                    }
                                }
                                ScanAnimationDotsView scanAnimationDotsView = scanGoodsMaskView.f150300w;
                                if (scanAnimationDotsView == null) {
                                    kotlin.jvm.internal.o.o("animationDotsView");
                                    throw null;
                                }
                                eo3.g gVar = scanAnimationDotsView.f150287d;
                                if (gVar != null) {
                                    ((eo3.b) gVar).b(x1Var2222);
                                }
                            }
                        }
                    }
                });
            }
        };
        this.H1 = new IListener<ScanFlashSwitchEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.19
            public AnonymousClass19(androidx.lifecycle.y yVar) {
                super(yVar);
                this.__eventId = 208336003;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                int i162 = ((ScanFlashSwitchEvent) iEvent).f52076g.f214181a;
                ScanUIRectView scanUIRectView = ScanUIRectView.this;
                if (i162 == 1) {
                    int i17 = ScanUIRectView.L1;
                    dn3.a aVar = (dn3.a) scanUIRectView.f201916e;
                    if (!aVar.f422480j) {
                        aVar.t();
                    }
                } else {
                    int i18 = ScanUIRectView.L1;
                    dn3.a aVar2 = (dn3.a) scanUIRectView.f201916e;
                    if (aVar2.f422480j) {
                        aVar2.q();
                    }
                }
                return true;
            }
        };
        this.I1 = new GestureDetector(new GestureDetector.SimpleOnGestureListener() { // from class: com.tencent.mm.plugin.scanner.ui.ScanUIRectView.20
            public AnonymousClass20() {
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
            public boolean onContextClick(MotionEvent motionEvent) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(motionEvent);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/scanner/ui/ScanUIRectView$20", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z", this, array);
                boolean zOnContextClick = super.onContextClick(motionEvent);
                ie0.a.i(zOnContextClick, this, "com/tencent/mm/plugin/scanner/ui/ScanUIRectView$20", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z");
                return zOnContextClick;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(motionEvent);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/scanner/ui/ScanUIRectView$20", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
                motionEvent.getActionIndex();
                motionEvent.getX(motionEvent.getActionIndex());
                motionEvent.getY(motionEvent.getActionIndex());
                int i162 = ScanUIRectView.L1;
                ScanUIRectView scanUIRectView = ScanUIRectView.this;
                xc5.e0 e0Var = scanUIRectView.f201916e;
                if (((dn3.a) e0Var).f422482l != ((dn3.a) e0Var).f422483m) {
                    ((dn3.a) e0Var).o(1);
                    com.tencent.mm.plugin.scanner.model.l2.z(scanUIRectView.f150059t, 6, scanUIRectView.f150048l1);
                } else {
                    ((dn3.a) e0Var).o(4);
                    com.tencent.mm.plugin.scanner.model.l2.z(scanUIRectView.f150059t, 5, scanUIRectView.f150048l1);
                }
                ie0.a.i(true, this, "com/tencent/mm/plugin/scanner/ui/ScanUIRectView$20", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
                int i162;
                int i17;
                ScanUIRectView scanUIRectView = ScanUIRectView.this;
                boolean z16 = scanUIRectView.f150047J;
                boolean z17 = scanUIRectView.I;
                if (!scanUIRectView.N && z17 && Math.abs(f16) > Math.abs(f17)) {
                    if (f16 < -1200.0f && scanUIRectView.f150047J) {
                        fo3.s1 s1Var = scanUIRectView.H;
                        if (s1Var != null && (i17 = s1Var.f232472d + 1) >= 0 && i17 < s1Var.f232471c.size()) {
                            s1Var.f232472d = i17;
                            ScanScrollTabView scanScrollTabView = s1Var.f232470b;
                            if (scanScrollTabView != null) {
                                scanScrollTabView.j(i17, 3);
                            }
                        }
                        scanUIRectView.f150047J = false;
                    } else if (f16 > 1200.0f && scanUIRectView.f150047J) {
                        fo3.s1 s1Var2 = scanUIRectView.H;
                        if (s1Var2 != null && s1Var2.f232472d - 1 >= 0 && i162 < s1Var2.f232471c.size()) {
                            s1Var2.f232472d = i162;
                            ScanScrollTabView scanScrollTabView2 = s1Var2.f232470b;
                            if (scanScrollTabView2 != null) {
                                scanScrollTabView2.j(i162, 3);
                            }
                        }
                        scanUIRectView.f150047J = false;
                    }
                }
                return super.onFling(motionEvent, motionEvent2, f16, f17);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent motionEvent) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(motionEvent);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/scanner/ui/ScanUIRectView$20", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
                super.onLongPress(motionEvent);
                ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/ScanUIRectView$20", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(motionEvent);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/scanner/ui/ScanUIRectView$20", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
                boolean zOnSingleTapUp = super.onSingleTapUp(motionEvent);
                ie0.a.i(zOnSingleTapUp, this, "com/tencent/mm/plugin/scanner/ui/ScanUIRectView$20", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
                return zOnSingleTapUp;
            }
        });
        this.K1 = new TakeShotByTextureHandler(Looper.getMainLooper());
    }
}
