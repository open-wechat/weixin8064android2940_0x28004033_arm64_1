package com.tencent.mm.plugin.scanner.view;

import android.animation.Animator;
import android.content.Context;
import android.hardware.Camera;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.scanner.api.BaseScanRequest;
import com.tencent.mm.plugin.scanner.model.p2;
import com.tencent.mm.sdk.platformtools.m2;
import go3.z2;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u001b\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\b\f\u0010\rB#\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u00a2\u0006\u0004\b\f\u0010\u000fJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/plugin/scanner/view/ScanTranslationMaskView;", "Lcom/tencent/mm/plugin/scanner/view/BaseScanMaskView;", "Lcom/tencent/mm/plugin/scanner/api/BaseScanRequest;", "Landroid/hardware/Camera$PreviewCallback;", "", "bottomHeight", "Loh5/f0;", "setBottomExtraHeight", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "scan-translation_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class ScanTranslationMaskView extends BaseScanMaskView<BaseScanRequest> implements Camera.PreviewCallback {
    public p2 A;

    /* renamed from: w, reason: collision with root package name */
    public View f150549w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f150550x;

    /* renamed from: y, reason: collision with root package name */
    public final long[] f150551y;

    /* renamed from: z, reason: collision with root package name */
    public long f150552z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScanTranslationMaskView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // com.tencent.mm.plugin.scanner.view.BaseScanMaskView, com.tencent.mm.plugin.scanner.view.b
    public void g(Animator.AnimatorListener animatorListener) {
        synchronized (Boolean.valueOf(this.f150550x)) {
            this.f150550x = true;
        }
        z2.a(this, 1.0f, 0.0f, 200L, animatorListener);
    }

    @Override // com.tencent.mm.plugin.scanner.view.BaseScanMaskView
    public void k(int i16) {
        super.k(i16);
        m2.j("MicroMsg.ScanTranslationMaskView", "onNetworkChange state: %d, currentNetworkAvailable: %b", Integer.valueOf(i16), Boolean.valueOf(getCurrentNetworkAvailable()));
        u();
    }

    @Override // com.tencent.mm.plugin.scanner.view.BaseScanMaskView
    public void m(boolean z16) {
        super.m(z16);
        View view = this.f150549w;
        if (view == null) {
            kotlin.jvm.internal.o.o("captureBtn");
            throw null;
        }
        view.setEnabled(true);
        this.f150551y[0] = System.currentTimeMillis();
        setVisibility(0);
        if (getCurrentNetworkAvailable()) {
            z2.a(this, 0.0f, 1.0f, 200L, null);
        }
    }

    @Override // com.tencent.mm.plugin.scanner.view.BaseScanMaskView
    public void n() {
        m2.j("MicroMsg.ScanTranslationMaskView", "onResume", null);
        this.f150551y[0] = System.currentTimeMillis();
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        Object[] objArr = new Object[1];
        objArr[0] = bArr != null ? Integer.valueOf(bArr.length) : null;
        m2.j("MicroMsg.ScanTranslationMaskView", "onPreviewFrame data size: %d", objArr);
        if (bArr == null) {
            return;
        }
        if (!(true ^ (bArr.length == 0)) || getScanCamera() == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putByteArray("key_translate_yuv_byte_array", bArr);
        dn3.a scanCamera = getScanCamera();
        kotlin.jvm.internal.o.d(scanCamera);
        bundle.putParcelable("key_translate_camera_resolution", scanCamera.f422474d);
        dn3.a scanCamera2 = getScanCamera();
        kotlin.jvm.internal.o.d(scanCamera2);
        bundle.putInt("key_translate_camera_rotation", scanCamera2.f422479i);
        bundle.putLong("key_translate_capture_time", this.f150552z);
        p2 p2Var = this.A;
        if (p2Var != null) {
            p2Var.b(System.currentTimeMillis(), bundle);
        }
    }

    @Override // com.tencent.mm.plugin.scanner.view.BaseScanMaskView
    public void r() {
        super.r();
        synchronized (Boolean.valueOf(this.f150550x)) {
            this.f150550x = false;
        }
        u();
    }

    @Override // com.tencent.mm.plugin.scanner.view.BaseScanMaskView
    public void setBottomExtraHeight(int i16) {
        super.setBottomExtraHeight(i16);
        View view = this.f150549w;
        if (view == null) {
            kotlin.jvm.internal.o.o("captureBtn");
            throw null;
        }
        if (view == null) {
            kotlin.jvm.internal.o.o("captureBtn");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = is4.a.b(getContext(), 24) + getMBottomExtraHeight();
        }
        view.setLayoutParams(layoutParams);
    }

    public final void u() {
        if (getCurrentNetworkAvailable()) {
            View view = this.f150549w;
            if (view == null) {
                kotlin.jvm.internal.o.o("captureBtn");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/scanner/view/ScanTranslationMaskView", "updateViewByNetwork", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/scanner/view/ScanTranslationMaskView", "updateViewByNetwork", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.f150549w;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("captureBtn");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/view/ScanTranslationMaskView", "updateViewByNetwork", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/scanner/view/ScanTranslationMaskView", "updateViewByNetwork", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanTranslationMaskView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f150551y = new long[2];
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.boz, this);
        kotlin.jvm.internal.o.d(viewInflate);
        View viewFindViewById = viewInflate.findViewById(R.id.m_b);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f150549w = viewFindViewById;
        viewFindViewById.setEnabled(false);
        View view = this.f150549w;
        if (view == null) {
            kotlin.jvm.internal.o.o("captureBtn");
            throw null;
        }
        view.setOnClickListener(new x0(this));
        this.A = new p2(context);
    }
}
