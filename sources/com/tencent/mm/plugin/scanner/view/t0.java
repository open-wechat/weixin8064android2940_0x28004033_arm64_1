package com.tencent.mm.plugin.scanner.view;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.hardware.Camera;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ScanPassportResultEvent;
import com.tencent.mm.plugin.scanner.ui.m1;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.scanlib.ui.ScanView;
import com.tencent.stubs.logger.Log;
import com.tencent.wevision2.modules.ocr.CertificateDetector;
import dl.ws;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;
import org.json.JSONException;
import org.json.JSONObject;
import tw4.e1;

/* loaded from: classes13.dex */
public final class t0 extends ScanView {

    /* renamed from: l1 */
    public static final /* synthetic */ int f150615l1 = 0;
    public int A;
    public boolean B;
    public byte[] C;
    public int D;
    public boolean E;
    public boolean F;
    public byte[] G;
    public int H;
    public e4 I;

    /* renamed from: J */
    public boolean f150616J;
    public boolean K;
    public boolean L;
    public byte[] M;
    public int N;
    public e4 P;
    public boolean Q;
    public RelativeLayout R;
    public TextView S;
    public AnimatorSet T;
    public int U;
    public int V;
    public int W;

    /* renamed from: o */
    public final String f150617o;

    /* renamed from: p */
    public long f150618p;

    /* renamed from: p0 */
    public boolean f150619p0;

    /* renamed from: q */
    public Map f150620q;

    /* renamed from: r */
    public u f150621r;

    /* renamed from: s */
    public View f150622s;

    /* renamed from: t */
    public TextView f150623t;

    /* renamed from: u */
    public al4.d f150624u;

    /* renamed from: v */
    public e4 f150625v;

    /* renamed from: w */
    public boolean f150626w;

    /* renamed from: x */
    public final ArrayList f150627x;

    /* renamed from: x0 */
    public boolean f150628x0;

    /* renamed from: y */
    public final float f150629y;

    /* renamed from: y0 */
    public final t f150630y0;

    /* renamed from: z */
    public final float f150631z;

    public t0(Context context) {
        super(context);
        this.f150617o = "MicroMsg.ScanPassportView";
        this.f150620q = ph5.q0.f327432d;
        this.f150626w = true;
        this.f150627x = new ArrayList();
        this.f150629y = 0.33f;
        this.f150631z = 1.4394367f;
        this.D = Integer.MAX_VALUE;
        this.H = Integer.MAX_VALUE;
        this.N = Integer.MAX_VALUE;
        this.f150630y0 = new t();
    }

    private final int getScreenOrientation() {
        Object systemService = getContext().getSystemService("window");
        WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
        if (windowManager != null) {
            return windowManager.getDefaultDisplay().getRotation();
        }
        return 0;
    }

    public static final void l(t0 t0Var) {
        e4 e4Var = t0Var.f150625v;
        if (e4Var != null) {
            e4Var.d();
        }
        e4 e4Var2 = t0Var.I;
        if (e4Var2 != null) {
            e4Var2.d();
        }
        e4 e4Var3 = t0Var.P;
        if (e4Var3 != null) {
            e4Var3.d();
        }
        u uVar = t0Var.f150621r;
        if (uVar != null) {
            ScanPassportResultEvent scanPassportResultEvent = new ScanPassportResultEvent();
            scanPassportResultEvent.f52079g.f214495a = 2;
            scanPassportResultEvent.e();
            ((m1) uVar).f150252a.finish();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final byte[] m(com.tencent.mm.plugin.scanner.view.t0 r26, al4.c r27, java.nio.ByteBuffer r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.view.t0.m(com.tencent.mm.plugin.scanner.view.t0, al4.c, java.nio.ByteBuffer, int, int):byte[]");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean n(com.tencent.mm.plugin.scanner.view.t0 r2, al4.c r3, int r4) {
        /*
            r2.getClass()
            r0 = 0
            if (r4 != 0) goto L7
            goto L38
        L7:
            al4.b r1 = r3.f4150b
            if (r1 == 0) goto L20
            al4.b r3 = r3.f4151c
            if (r3 == 0) goto L18
            float r3 = r2.s(r1, r3)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            goto L19
        L18:
            r3 = 0
        L19:
            if (r3 == 0) goto L20
            float r3 = r3.floatValue()
            goto L21
        L20:
            r3 = 0
        L21:
            android.view.View r1 = r2.f150622s
            if (r1 == 0) goto L2a
            int r1 = r1.getHeight()
            goto L2b
        L2a:
            r1 = r0
        L2b:
            float r1 = (float) r1
            float r4 = (float) r4
            float r4 = r1 / r4
            float r3 = r3 * r4
            float r3 = r3 / r1
            float r2 = r2.f150629y
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 >= 0) goto L38
            r0 = 1
        L38:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.view.t0.n(com.tencent.mm.plugin.scanner.view.t0, al4.c, int):boolean");
    }

    public static final void o(t0 t0Var) {
        TextView textView = t0Var.f150623t;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = t0Var.S;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        RelativeLayout relativeLayout = t0Var.R;
        if (relativeLayout != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(relativeLayout, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(1000L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(relativeLayout, "rotationX", 0.0f, 10.0f);
            objectAnimatorOfFloat2.setDuration(2000L);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(relativeLayout, "rotationX", 10.0f);
            objectAnimatorOfFloat3.setDuration(1000L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
            t0Var.T = animatorSet;
            animatorSet.addListener(new q0(t0Var, relativeLayout, animatorSet));
            animatorSet.start();
        }
    }

    public static final void p(t0 t0Var) {
        t0Var.getClass();
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_android_passport_scan_lean_front_timeout_value, 10);
        e4 e4Var = t0Var.I;
        if (e4Var != null) {
            long j16 = iSa * 1000;
            e4Var.c(j16, j16);
        }
    }

    public static final void q(t0 t0Var, String str) {
        t0Var.getClass();
        kotlinx.coroutines.o0 o0Var = p1.f293214a;
        kotlinx.coroutines.l.d(y0.a(kotlinx.coroutines.internal.b0.f293133a), null, null, new s0(t0Var, str, null), 3, null);
    }

    private final void setupFixedScanFrame(View view) {
        TextView textView;
        this.R = view != null ? (RelativeLayout) view.findViewById(R.id.q45) : null;
        int i16 = nk.b(getContext()).x;
        int i17 = nk.b(getContext()).y;
        RelativeLayout relativeLayout = this.R;
        ViewGroup.LayoutParams layoutParams = relativeLayout != null ? relativeLayout.getLayoutParams() : null;
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        if (t()) {
            layoutParams2.width = i16 - is4.a.b(getContext(), 64);
            layoutParams2.height = (int) ((i16 - is4.a.b(getContext(), 64)) * 0.7d);
            layoutParams2.addRule(13);
        } else {
            int identifier = getResources().getIdentifier("navigation_bar_height", "dimen", Platform.ANDROID);
            int measuredHeight = 0;
            int dimensionPixelSize = identifier > 0 ? getResources().getDimensionPixelSize(identifier) : 0;
            TextView textView2 = this.f150623t;
            if (!(textView2 != null && textView2.getVisibility() == 0) ? (textView = this.S) != null : (textView = this.f150623t) != null) {
                measuredHeight = textView.getMeasuredHeight();
            }
            layoutParams2.height = ((i17 - measuredHeight) - dimensionPixelSize) - is4.a.b(getContext(), 72);
            layoutParams2.width = (int) ((r1 - is4.a.b(getContext(), 72)) / 0.7d);
            layoutParams2.removeRule(13);
            layoutParams2.addRule(14);
            layoutParams2.topMargin = is4.a.b(getContext(), 56) + measuredHeight;
        }
        RelativeLayout relativeLayout2 = this.R;
        if (relativeLayout2 == null) {
            return;
        }
        relativeLayout2.setLayoutParams(layoutParams2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.lang.CharSequence] */
    private final void setupScanTv(View view) throws Resources.NotFoundException {
        TextView textView = view != null ? (TextView) view.findViewById(R.id.ni2) : null;
        this.f150623t = textView;
        if (textView != null) {
            textView.setShadowLayer(3.0f, 0.0f, 0.0f, -16777216);
        }
        TextView textView2 = this.f150623t;
        if (textView2 != null) {
            textView2.setTextSize(22.0f);
        }
        Map map = this.f150620q;
        String str = map != null ? (String) map.get("center_of_screen") : null;
        boolean zK0 = x8.K0(str);
        String string = str;
        if (zK0) {
            string = getContext().getResources().getString(R.string.n36);
        }
        TextView textView3 = this.f150623t;
        String text = string;
        if (x8.J0(textView3 != null ? textView3.getText() : null)) {
            TextView textView4 = this.f150623t;
            text = textView4 != null ? textView4.getText() : null;
        }
        TextView textView5 = this.f150623t;
        if (textView5 != null) {
            textView5.setText(text);
        }
        TextView textView6 = this.f150623t;
        oj.o0(textView6 != null ? textView6.getPaint() : null, 0.8f);
        TextView textView7 = view != null ? (TextView) view.findViewById(R.id.r_o) : null;
        this.S = textView7;
        if (textView7 != null) {
            textView7.setShadowLayer(3.0f, 0.0f, 0.0f, -16777216);
        }
        TextView textView8 = this.S;
        if (textView8 != null) {
            textView8.setTextSize(22.0f);
        }
        TextView textView9 = this.S;
        oj.o0(textView9 != null ? textView9.getPaint() : null, 0.8f);
        TextView textView10 = this.S;
        if (textView10 != null) {
            textView10.setVisibility(8);
        }
        TextView textView11 = this.f150623t;
        ViewGroup.LayoutParams layoutParams = textView11 != null ? textView11.getLayoutParams() : null;
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        if (t()) {
            layoutParams2.topMargin = is4.a.b(getContext(), 160);
        } else {
            layoutParams2.topMargin = is4.a.b(getContext(), 24);
        }
        TextView textView12 = this.f150623t;
        if (textView12 != null) {
            textView12.setLayoutParams(layoutParams2);
        }
        TextView textView13 = this.S;
        if (textView13 == null) {
            return;
        }
        textView13.setLayoutParams(layoutParams2);
    }

    @Override // com.tencent.scanlib.ui.ScanView
    public void b() {
        this.f201916e = new dn3.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01c0  */
    @Override // com.tencent.scanlib.ui.ScanView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 552
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.view.t0.d():void");
    }

    @Override // com.tencent.scanlib.ui.ScanView
    public void e() {
        super.e();
        en3.f.f222243m.d(this.f150618p);
        e4 e4Var = this.f150625v;
        if (e4Var != null) {
            e4Var.d();
        }
    }

    @Override // com.tencent.scanlib.ui.ScanView
    public void f() {
        super.f();
        if (!((xc5.c) this.f201916e).f422472b) {
            g(new l0(this));
        } else if (((xc5.c) this.f201916e).f422473c) {
            k(0L);
        } else {
            i(new m0(this));
        }
        z();
        this.B = true;
    }

    public final long getCurSession() {
        return this.f150618p;
    }

    public final Map<String, String> getScanDetailMsgMap() {
        return this.f150620q;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Point point = new Point();
        getDisplay().getSize(point);
        m2.j(this.f150617o, "screenSize %s", point);
    }

    @Override // com.tencent.scanlib.ui.ScanView, android.hardware.Camera.AutoFocusCallback
    public void onAutoFocus(boolean z16, Camera camera) {
        m2.j(this.f150617o, "onAutoFocus %s", Boolean.valueOf(z16));
        if (z16) {
            k(0L);
        }
        c(1000);
    }

    @Override // com.tencent.scanlib.ui.ScanView, android.view.View
    public void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        setupScanTv(this.f150622s);
        setupFixedScanFrame(this.f150622s);
    }

    @Override // com.tencent.scanlib.ui.ScanView, android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        byte[] bArr2;
        boolean z16;
        Camera.Parameters parameters;
        Camera.Size previewSize;
        Camera.Parameters parameters2;
        Camera.Size previewSize2;
        Camera.Parameters parameters3;
        Camera.Size previewSize3;
        Camera.Parameters parameters4;
        Camera.Size previewSize4;
        Camera.Parameters parameters5;
        Camera.Size previewSize5;
        Camera.Parameters parameters6;
        Camera.Size previewSize6;
        byte[] bArrY = bArr;
        this.f201919h = 0L;
        StringBuilder sb6 = new StringBuilder("onPreviewFrame null data:");
        sb6.append(bArrY == null);
        String string = sb6.toString();
        String str = this.f150617o;
        byte[] bArr3 = null;
        m2.j(str, string, null);
        if (bArrY != null && bArrY.length == 0) {
            m2.j(str, "onPreviewFrame empty data:", null);
            return;
        }
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        f0Var.f292775d = (camera == null || (parameters6 = camera.getParameters()) == null || (previewSize6 = parameters6.getPreviewSize()) == null) ? 0 : previewSize6.width;
        kotlin.jvm.internal.f0 f0Var2 = new kotlin.jvm.internal.f0();
        f0Var2.f292775d = (camera == null || (parameters5 = camera.getParameters()) == null || (previewSize5 = parameters5.getPreviewSize()) == null) ? 0 : previewSize5.height;
        int screenOrientation = getScreenOrientation();
        if (bArrY != null) {
            if (screenOrientation == 0) {
                bArrY = y(bArrY, f0Var.f292775d, f0Var2.f292775d, 90);
                f0Var.f292775d = (camera == null || (parameters2 = camera.getParameters()) == null || (previewSize2 = parameters2.getPreviewSize()) == null) ? 0 : previewSize2.height;
                f0Var2.f292775d = (camera == null || (parameters = camera.getParameters()) == null || (previewSize = parameters.getPreviewSize()) == null) ? 0 : previewSize.width;
            } else if (screenOrientation != 2) {
                if (screenOrientation == 3) {
                    bArrY = y(bArrY, f0Var.f292775d, f0Var2.f292775d, 180);
                }
                z16 = false;
                bArr2 = bArrY;
            } else {
                bArrY = y(bArrY, f0Var.f292775d, f0Var2.f292775d, 270);
                f0Var.f292775d = (camera == null || (parameters4 = camera.getParameters()) == null || (previewSize4 = parameters4.getPreviewSize()) == null) ? 0 : previewSize4.height;
                f0Var2.f292775d = (camera == null || (parameters3 = camera.getParameters()) == null || (previewSize3 = parameters3.getPreviewSize()) == null) ? 0 : previewSize3.width;
            }
            z16 = true;
            bArr2 = bArrY;
        } else {
            bArr2 = bArrY;
            z16 = false;
        }
        if (camera != null) {
            Camera.Size previewSize7 = camera.getParameters().getPreviewSize();
            int i16 = previewSize7.width;
            int i17 = previewSize7.height;
            if (z16) {
                i16 = i17;
                i17 = i16;
            }
            YuvImage yuvImage = new YuvImage(bArr2, 17, i16, i17, null);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            yuvImage.compressToJpeg(new Rect(0, 0, i16, i17), 80, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            int length = byteArray.length;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(length));
            arrayList.add(0);
            arrayList.add(byteArray);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/scanner/view/ScanPassportView", "toRGB", "([BLandroid/hardware/Camera;Z)[B", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray((byte[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue());
            ie0.a.e(obj, bitmapDecodeByteArray, "com/tencent/mm/plugin/scanner/view/ScanPassportView", "toRGB", "([BLandroid/hardware/Camera;Z)[B", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmapDecodeByteArray.getByteCount());
            bitmapDecodeByteArray.copyPixelsToBuffer(byteBufferAllocate);
            byte[] bArrArray = byteBufferAllocate.array();
            bArr3 = new byte[(bArrArray.length / 4) * 3];
            int iA = xh5.b.a(0, bArrArray.length - 1, 4);
            if (iA >= 0) {
                int i18 = 0;
                int i19 = 0;
                while (true) {
                    int i26 = i18 + 1;
                    bArr3[i18] = bArrArray[i19];
                    int i27 = i26 + 1;
                    bArr3[i26] = bArrArray[i19 + 1];
                    int i28 = i27 + 1;
                    bArr3[i27] = bArrArray[i19 + 2];
                    if (i19 == iA) {
                        break;
                    }
                    i19 += 4;
                    i18 = i28;
                }
            }
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArr3 != null ? bArr3.length : 0);
        kotlin.jvm.internal.o.f(byteBufferAllocateDirect, "allocateDirect(...)");
        if (bArr3 != null) {
            byteBufferAllocateDirect.put(bArr3);
        }
        byteBufferAllocateDirect.flip();
        g0 g0Var = new g0(this, byteBufferAllocateDirect, f0Var2, f0Var);
        this.A++;
        g0Var.run();
        k(0L);
        if (this.A % 10 == 9) {
            ((xc5.c) this.f201916e).j("auto");
            c(100L);
        }
    }

    public final float r(ArrayList arrayList) {
        Float fValueOf;
        Iterator it = arrayList.iterator();
        double d16 = 0.0d;
        while (it.hasNext()) {
            d16 += ((al4.b) it.next()) != null ? r5.f4147a : 0.0d;
        }
        Iterator it5 = arrayList.iterator();
        double d17 = 0.0d;
        while (it5.hasNext()) {
            d17 += ((al4.b) it5.next()) != null ? r7.f4148b : 0.0d;
        }
        float size = (float) (d16 / arrayList.size());
        float size2 = (float) (d17 / arrayList.size());
        Iterator it6 = arrayList.iterator();
        float fFloatValue = 0.0f;
        while (it6.hasNext()) {
            if (((al4.b) it6.next()) != null) {
                double d18 = 2;
                fValueOf = Float.valueOf((float) Math.sqrt(((float) Math.pow(r5.f4147a - size, d18)) + ((float) Math.pow(r5.f4148b - size2, d18))));
            } else {
                fValueOf = null;
            }
            fFloatValue += fValueOf != null ? fValueOf.floatValue() : 0.0f;
        }
        return fFloatValue / arrayList.size();
    }

    public final float s(al4.b bVar, al4.b bVar2) {
        double d16 = 2;
        return (float) Math.sqrt(((float) Math.pow(bVar2.f4147a - bVar.f4147a, d16)) + ((float) Math.pow(bVar2.f4148b - bVar.f4148b, d16)));
    }

    public final void setCurSession(long j16) {
        this.f150618p = j16;
    }

    public final void setScanCallback(u uVar) {
        this.f150621r = uVar;
    }

    public final void setScanDetailMsgMap(Map<String, String> map) {
        this.f150620q = map;
    }

    public final boolean t() {
        return getScreenOrientation() == 0 || getScreenOrientation() == 2;
    }

    public void u() {
        Log.i("ScanView", "onDestroy");
        this.f201915d.setSurfaceTextureListener(null);
    }

    public final void v() {
        com.tencent.mm.ui.widget.dialog.g0 g0VarD = e1.D(getContext(), getContext().getString(R.string.n38), "", getContext().getString(R.string.n37), false, new f0(this));
        if (g0VarD != null) {
            g0VarD.setCanceledOnTouchOutside(false);
        }
    }

    public void w() {
        Log.i("ScanView", "onStop");
        a();
        tn.n.f365950a.b();
        al4.d dVar = this.f150624u;
        if (dVar != null) {
            m2.j("MicroMsg.WCPayScanpassportManager", "release", null);
            CertificateDetector certificateDetector = dVar.f4157a;
            if (certificateDetector != null) {
                certificateDetector.destroy();
                dVar.f4157a = null;
            }
        }
        e4 e4Var = this.f150625v;
        if (e4Var != null) {
            e4Var.d();
        }
    }

    public final void x(int i16) throws JSONException {
        Bundle bundle = new Bundle();
        long jCurrentTimeMillis = System.currentTimeMillis();
        bundle.putInt("scan_detail", i16);
        bundle.putLong("scan_time", jCurrentTimeMillis);
        bundle.putInt("is_vertical_screen", t() ? 1 : 2);
        if (this.f150621r != null) {
            long j16 = this.f150618p;
            ScanPassportResultEvent scanPassportResultEvent = new ScanPassportResultEvent();
            ws wsVar = scanPassportResultEvent.f52079g;
            wsVar.f214495a = 3;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("scan_detail", Integer.valueOf(bundle.getInt("scan_detail")));
            jSONObject.put("scan_time", Long.valueOf(bundle.getLong("scan_time")));
            jSONObject.put("scan_session_id", String.valueOf(j16));
            jSONObject.put("is_vertical_screen", Integer.valueOf(bundle.getInt("is_vertical_screen")));
            wsVar.f214496b = jSONObject.toString();
            scanPassportResultEvent.e();
        }
    }

    public final byte[] y(byte[] nv21Data, int i16, int i17, int i18) {
        int i19;
        int i26;
        kotlin.jvm.internal.o.g(nv21Data, "nv21Data");
        int i27 = i16 * i17;
        if (i18 != 90) {
            if (i18 == 180) {
                byte[] bArr = new byte[nv21Data.length];
                for (int i28 = 0; i28 < i17; i28++) {
                    for (int i29 = 0; i29 < i16; i29++) {
                        bArr[(((i17 - i28) - 1) * i16) + ((i16 - i29) - 1)] = nv21Data[(i28 * i16) + i29];
                    }
                }
                int i36 = i17 / 2;
                for (int i37 = 0; i37 < i36; i37++) {
                    int i38 = i16 / 2;
                    for (int i39 = 0; i39 < i38; i39++) {
                        int i46 = (i37 * i16) + (i39 * 2);
                        int i47 = (((i36 - i37) - 1) * i16) + ((i16 - r10) - 2);
                        bArr[i27 + i47] = nv21Data[i27 + i46];
                        bArr[i47 + 1 + i27] = nv21Data[i46 + 1 + i27];
                    }
                }
                return bArr;
            }
            if (i18 != 270) {
                throw new IllegalArgumentException("Rotation degrees must be 90, 180, or 270");
            }
        }
        byte[] bArr2 = new byte[nv21Data.length];
        for (int i48 = 0; i48 < i17; i48++) {
            for (int i49 = 0; i49 < i16; i49++) {
                bArr2[i18 == 90 ? (i49 * i17) + ((i17 - i48) - 1) : (((i16 - i49) - 1) * i17) + i48] = nv21Data[(i48 * i16) + i49];
            }
        }
        int i56 = i17 / 2;
        for (int i57 = 0; i57 < i56; i57++) {
            int i58 = i16 / 2;
            for (int i59 = 0; i59 < i58; i59++) {
                int i66 = (i57 * i16) + (i59 * 2);
                int i67 = i27 + i66;
                int i68 = i66 + 1 + i27;
                if (i18 == 90) {
                    i19 = i59 * i17;
                    i26 = (i17 - (i57 * 2)) - 2;
                } else {
                    i19 = ((i16 - r13) - 2) * i17;
                    i26 = i57 * 2;
                }
                int i69 = i19 + i26 + i27;
                bArr2[i69] = nv21Data[i67];
                bArr2[i69 + 1] = nv21Data[i68];
            }
        }
        return bArr2;
    }

    public final void z() {
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_android_passport_scan_image_timeout_value, 10);
        e4 e4Var = this.f150625v;
        if (e4Var != null) {
            long j16 = iSa * 1000;
            e4Var.c(j16, j16);
        }
    }
}
