package com.tencent.mm.plugin.appbrand.jsapi.camera;

import android.content.Context;
import android.util.AttributeSet;
import android.view.Surface;
import com.tencent.mm.plugin.appbrand.jsapi.scanner.p;
import com.tencent.mm.plugin.mmsight.api.MMSightRecordView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import p41.b0;
import p41.m;
import p41.v0;

/* loaded from: classes8.dex */
public class SameLayerCameraView extends AppBrandCameraView implements b0 {

    /* renamed from: l1 */
    public static final /* synthetic */ int f75671l1 = 0;

    /* renamed from: y0 */
    public Surface f75672y0;

    public SameLayerCameraView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.camera.AppBrandCameraView
    public MMSightRecordView e(Context context, int i16, int i17) {
        return new MMSightRecordView(context, this.f75672y0, i16, i17);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.camera.AppBrandCameraView
    public m j(String str) {
        return (x8.K0(str) || !str.equals(p.NAME)) ? super.j(str) : new v0(this);
    }

    @Override // p41.b0
    public void setCustomSurface(Surface surface) {
        m2.j("MicroMsg.SameLayerCameraView", "setCustomSurface:%s", surface);
        this.f75672y0 = surface;
    }

    public SameLayerCameraView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
