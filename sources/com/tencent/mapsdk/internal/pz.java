package com.tencent.mapsdk.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mapsdk.internal.eu;
import com.tencent.mapsdk.internal.qa;
import com.tencent.tencentmap.mapsdk.maps.TencentMapContext;

/* loaded from: classes11.dex */
public final class pz extends es {

    /* renamed from: a, reason: collision with root package name */
    TextView f32280a;

    /* renamed from: b, reason: collision with root package name */
    public qa.a f32281b;

    /* renamed from: c, reason: collision with root package name */
    private Context f32282c;

    public pz(Context context, TencentMapContext tencentMapContext) {
        this.f32282c = context;
        this.f32280a = new nb(this.f32282c, tencentMapContext);
    }

    private Bitmap e() {
        this.f32280a.setTextSize(18.0f);
        this.f32280a.setTextColor(-16777216);
        this.f32280a.setText("\u9274\u6743\u5931\u8d25,\u8bf7\u68c0\u67e5\u4f60\u7684key");
        return hl.a(this.f32280a);
    }

    @Override // com.tencent.mapsdk.internal.eu
    public final void a(eu.b bVar) {
    }

    @Override // com.tencent.mapsdk.internal.fn
    public final void b(int i16, int i17) {
    }

    @Override // com.tencent.mapsdk.internal.eu
    public final void c() {
    }

    @Override // com.tencent.mapsdk.internal.eu
    public final eu.b d() {
        return null;
    }

    @Override // com.tencent.mapsdk.internal.es
    public final View[] b() {
        return new View[0];
    }

    @Override // com.tencent.mapsdk.internal.eu
    public final boolean a(final ViewGroup viewGroup, Bundle bundle) {
        if (viewGroup == null || this.f32280a == null) {
            return false;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        this.f32280a.setLayoutParams(layoutParams);
        int measuredWidth = viewGroup.getMeasuredWidth();
        int measuredHeight = viewGroup.getMeasuredHeight();
        this.f32280a.setTextSize(18.0f);
        this.f32280a.setTextColor(-16777216);
        this.f32280a.setText("\u9274\u6743\u5931\u8d25,\u8bf7\u68c0\u67e5\u4f60\u7684key");
        Bitmap bitmapA = hl.a(this.f32280a);
        ko.a(new Runnable() { // from class: com.tencent.mapsdk.internal.pz.1
            @Override // java.lang.Runnable
            public final void run() {
                viewGroup.addView(pz.this.f32280a);
            }
        });
        qa.a aVar = this.f32281b;
        if (aVar == null) {
            return true;
        }
        aVar.a(bitmapA, measuredWidth, measuredHeight);
        return true;
    }

    private void a(qa.a aVar) {
        this.f32281b = aVar;
    }
}
