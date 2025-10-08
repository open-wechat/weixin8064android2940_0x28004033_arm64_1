package com.tencent.mm.media.camera.view.control;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Range;
import android.view.GestureDetector;
import android.widget.RelativeLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wxmm.v2helper;
import fm0.a;
import fm0.b;
import fm0.g;
import fm0.i;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u000b\bB\u001b\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u000bJ\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\u0010\u001a\u00020\r\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/mm/media/camera/view/control/CameraFocusAndMeteringView;", "Landroid/widget/RelativeLayout;", "Lam0/b;", "setting", "Loh5/f0;", "setCameraAbilitySetting", "Lam0/i;", "setCameraUISetting", "Lfm0/b;", "callback", "setTouchCallback", "Lfm0/a;", "setExpoDataCallback", "", "orientation", "setCurrentOrientation", "getCurrentExpo", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-camera_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class CameraFocusAndMeteringView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public b f64873d;

    /* renamed from: e, reason: collision with root package name */
    public long f64874e;

    /* renamed from: f, reason: collision with root package name */
    public float f64875f;

    /* renamed from: g, reason: collision with root package name */
    public int f64876g;

    /* renamed from: h, reason: collision with root package name */
    public i f64877h;

    /* renamed from: i, reason: collision with root package name */
    public float f64878i;

    /* renamed from: m, reason: collision with root package name */
    public float f64879m;

    /* renamed from: n, reason: collision with root package name */
    public float f64880n;

    /* renamed from: o, reason: collision with root package name */
    public float f64881o;

    /* renamed from: p, reason: collision with root package name */
    public Range f64882p;

    /* renamed from: q, reason: collision with root package name */
    public int f64883q;

    /* renamed from: r, reason: collision with root package name */
    public int f64884r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f64885s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f64886t;

    /* renamed from: u, reason: collision with root package name */
    public a f64887u;

    /* renamed from: v, reason: collision with root package name */
    public final x0 f64888v;

    /* renamed from: w, reason: collision with root package name */
    public q2 f64889w;

    /* renamed from: x, reason: collision with root package name */
    public int f64890x;

    /* renamed from: y, reason: collision with root package name */
    public am0.b f64891y;

    /* renamed from: z, reason: collision with root package name */
    public final GestureDetector f64892z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraFocusAndMeteringView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f64875f = -1.0f;
        this.f64886t = true;
        this.f64888v = y0.a(((b3) r3.a(null, 1, null)).plus(p1.f293216c));
        this.f64891y = new am0.b(false, false, false, false, false, 31, null);
        GestureDetector gestureDetector = new GestureDetector(getContext(), new g(this));
        this.f64892z = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
    }

    public final boolean a() {
        Range range;
        if (this.f64891y.f4291c && (range = this.f64882p) != null) {
            o.d(range);
            int iIntValue = ((Number) range.getUpper()).intValue();
            Range range2 = this.f64882p;
            o.d(range2);
            Object lower = range2.getLower();
            o.f(lower, "getLower(...)");
            if (iIntValue - ((Number) lower).intValue() > 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: getCurrentExpo, reason: from getter */
    public final int getF64884r() {
        return this.f64884r;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a4  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 577
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.media.camera.view.control.CameraFocusAndMeteringView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.view.View, android.view.ViewGroup, com.tencent.mm.media.camera.view.control.CameraFocusAndMeteringView] */
    /* JADX WARN: Type inference failed for: r3v6, types: [com.tencent.mm.media.camera.view.control.ImproveCameraFocusView] */
    public final void setCameraAbilitySetting(am0.b bVar) {
        if (bVar != null) {
            this.f64891y = bVar;
            CameraFocusView improveCameraFocusView = bVar.f4291c ? new ImproveCameraFocusView(getContext()) : new CameraFocusView(getContext());
            this.f64877h = improveCameraFocusView;
            addView(improveCameraFocusView);
            int iB = is4.a.b(getContext(), 120);
            improveCameraFocusView.c(iB, iB);
            this.f64878i = iB / 4.0f;
        }
    }

    public final void setCameraUISetting(am0.i iVar) {
        i iVar2;
        m2.j("MicroMsg.Camera.CameraFocusAndMeteringView", "setCameraUISetting:" + iVar, null);
        if (iVar == null || (iVar2 = this.f64877h) == null) {
            return;
        }
        iVar2.setFocusColor(iVar.f4311a);
    }

    public final void setCurrentOrientation(int i16) {
        int i17 = (i16 + v2helper.VOIP_ENC_HEIGHT_LV1) % v2helper.VOIP_ENC_HEIGHT_LV1;
        i iVar = this.f64877h;
        if (iVar != null) {
            iVar.setOrientation(i17);
        }
        if (this.f64890x != i17) {
            this.f64890x = i17;
        }
    }

    public final void setExpoDataCallback(a callback) {
        o.g(callback, "callback");
        this.f64887u = callback;
    }

    public final void setTouchCallback(b bVar) {
        this.f64873d = bVar;
    }
}
