package com.tencent.mm.plugin.sns.ui.improve.view.flexible;

import android.content.Context;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.RelativeLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.pluginsdk.ui.tools.j8;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import tw4.e7;
import tz3.u0;
import w64.r;
import wq4.q84;
import wq4.s84;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u001d\b\u0016\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0004\b\u0016\u0010\u0017B%\b\u0016\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u00a2\u0006\u0004\b\u0016\u0010\u001aJ\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0016\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/improve/view/flexible/FlexibleScaleSurfaceView;", "Landroid/view/SurfaceView;", "Ltz3/u0;", "Landroid/view/SurfaceHolder$Callback;", "Ltw4/e7;", "Lcom/tencent/mm/pluginsdk/ui/k1;", "type", "Loh5/f0;", "setScaleType", "Lwq4/q84;", "media", "setupPlayerPositionAndSize", "Lw64/r;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setFlexibleSurfaceListener", "", "isIntercepted", "setInterceptDetach", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class FlexibleScaleSurfaceView extends SurfaceView implements u0, SurfaceHolder.Callback, e7 {

    /* renamed from: d, reason: collision with root package name */
    public final j8 f159299d;

    /* renamed from: e, reason: collision with root package name */
    public int f159300e;

    /* renamed from: f, reason: collision with root package name */
    public int f159301f;

    /* renamed from: g, reason: collision with root package name */
    public r f159302g;

    /* renamed from: h, reason: collision with root package name */
    public Surface f159303h;

    public FlexibleScaleSurfaceView(Context context) {
        super(context);
        getHolder().addCallback(this);
        this.f159299d = new j8();
    }

    public void a(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("setupPlayerPositionAndSize", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleSurfaceView");
        if (i16 == 0 || i17 == 0) {
            SnsMethodCalculate.markEndTimeMs("setupPlayerPositionAndSize", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleSurfaceView");
            return;
        }
        this.f159301f = i16;
        this.f159300e = i17;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
        if (layoutParams == null) {
            SnsMethodCalculate.markEndTimeMs("setupPlayerPositionAndSize", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleSurfaceView");
            return;
        }
        layoutParams.addRule(13);
        requestLayout();
        SnsMethodCalculate.markEndTimeMs("setupPlayerPositionAndSize", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleSurfaceView");
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onMeasure(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onMeasure", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleSurfaceView");
        if (this.f159301f == 0 || this.f159300e == 0) {
            setMeasuredDimension(1, 1);
            SnsMethodCalculate.markEndTimeMs("onMeasure", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleSurfaceView");
            return;
        }
        int defaultSize = View.getDefaultSize(1, i16);
        int defaultSize2 = View.getDefaultSize(1, i17);
        int i18 = this.f159301f;
        int i19 = this.f159300e;
        j8 j8Var = this.f159299d;
        j8Var.a(defaultSize, defaultSize2, i18, i19);
        setMeasuredDimension(j8Var.f181289g, j8Var.f181290h);
        SnsMethodCalculate.markEndTimeMs("onMeasure", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleSurfaceView");
    }

    @Override // tz3.u0
    public void setFlexibleSurfaceListener(r listener) {
        SnsMethodCalculate.markStartTimeMs("setFlexibleSurfaceListener", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleSurfaceView");
        o.g(listener, "listener");
        this.f159302g = listener;
        Surface surface = this.f159303h;
        boolean z16 = false;
        if (surface != null && surface.isValid()) {
            z16 = true;
        }
        if (z16) {
            Surface surface2 = this.f159303h;
            o.d(surface2);
            listener.b(surface2, getWidth(), getHeight(), 2);
        }
        SnsMethodCalculate.markEndTimeMs("setFlexibleSurfaceListener", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleSurfaceView");
    }

    @Override // tw4.e7
    public void setInterceptDetach(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setInterceptDetach", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleSurfaceView");
        SnsMethodCalculate.markEndTimeMs("setInterceptDetach", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleSurfaceView");
    }

    @Override // tz3.u0
    public void setScaleType(k1 type) {
        SnsMethodCalculate.markStartTimeMs("setScaleType", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleSurfaceView");
        o.g(type, "type");
        this.f159299d.d(type);
        SnsMethodCalculate.markEndTimeMs("setScaleType", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleSurfaceView");
    }

    @Override // tz3.u0
    public void setupPlayerPositionAndSize(q84 media) {
        SnsMethodCalculate.markStartTimeMs("setupPlayerPositionAndSize", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleSurfaceView");
        o.g(media, "media");
        s84 s84Var = media.f408109p;
        if (s84Var == null) {
            SnsMethodCalculate.markEndTimeMs("setupPlayerPositionAndSize", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleSurfaceView");
        } else {
            a((int) s84Var.f409681d, (int) s84Var.f409682e);
            SnsMethodCalculate.markEndTimeMs("setupPlayerPositionAndSize", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleSurfaceView");
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder holder, int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("surfaceChanged", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleSurfaceView");
        o.g(holder, "holder");
        SnsMethodCalculate.markEndTimeMs("surfaceChanged", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleSurfaceView");
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder holder) {
        SnsMethodCalculate.markStartTimeMs("surfaceCreated", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleSurfaceView");
        o.g(holder, "holder");
        this.f159303h = holder.getSurface();
        r rVar = this.f159302g;
        if (rVar != null) {
            Surface surface = holder.getSurface();
            o.f(surface, "getSurface(...)");
            rVar.b(surface, getWidth(), getHeight(), 2);
        }
        SnsMethodCalculate.markEndTimeMs("surfaceCreated", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleSurfaceView");
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder holder) {
        SnsMethodCalculate.markStartTimeMs("surfaceDestroyed", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleSurfaceView");
        o.g(holder, "holder");
        r rVar = this.f159302g;
        if (rVar != null) {
            Surface surface = holder.getSurface();
            o.f(surface, "getSurface(...)");
            rVar.a(surface);
        }
        SnsMethodCalculate.markEndTimeMs("surfaceDestroyed", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleSurfaceView");
    }

    public FlexibleScaleSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        getHolder().addCallback(this);
        this.f159299d = new j8();
    }

    public FlexibleScaleSurfaceView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        getHolder().addCallback(this);
        this.f159299d = new j8();
    }
}
