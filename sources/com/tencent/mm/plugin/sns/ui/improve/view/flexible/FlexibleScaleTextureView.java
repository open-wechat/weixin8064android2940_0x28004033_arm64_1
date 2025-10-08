package com.tencent.mm.plugin.sns.ui.improve.view.flexible;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.RelativeLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.thumbplayer.view.MMTextureView;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.pluginsdk.ui.tools.j8;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import tz3.u0;
import w64.r;
import wq4.q84;
import wq4.s84;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B%\b\u0016\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\b\u0014\u0010\u0015B\u001d\b\u0016\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\b\u0014\u0010\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/improve/view/flexible/FlexibleScaleTextureView;", "Lcom/tencent/mm/plugin/thumbplayer/view/MMTextureView;", "Ltz3/u0;", "Landroid/view/TextureView$SurfaceTextureListener;", "Lcom/tencent/mm/pluginsdk/ui/k1;", "type", "Loh5/f0;", "setScaleType", "Lwq4/q84;", "media", "setupPlayerPositionAndSize", "Lw64/r;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setFlexibleSurfaceListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class FlexibleScaleTextureView extends MMTextureView implements u0, TextureView.SurfaceTextureListener {

    /* renamed from: h, reason: collision with root package name */
    public final j8 f159304h;

    /* renamed from: i, reason: collision with root package name */
    public int f159305i;

    /* renamed from: m, reason: collision with root package name */
    public int f159306m;

    /* renamed from: n, reason: collision with root package name */
    public r f159307n;

    /* renamed from: o, reason: collision with root package name */
    public Surface f159308o;

    public FlexibleScaleTextureView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f159304h = new j8();
        setSurfaceTextureListener(this);
    }

    public void k(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("setupPlayerPositionAndSize", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleTextureView");
        if (i16 == 0 || i17 == 0) {
            SnsMethodCalculate.markEndTimeMs("setupPlayerPositionAndSize", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleTextureView");
            return;
        }
        if (this.f159306m == i16 && this.f159305i == i17) {
            SnsMethodCalculate.markEndTimeMs("setupPlayerPositionAndSize", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleTextureView");
            return;
        }
        this.f159306m = i16;
        this.f159305i = i17;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
        if (layoutParams == null) {
            SnsMethodCalculate.markEndTimeMs("setupPlayerPositionAndSize", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleTextureView");
            return;
        }
        layoutParams.addRule(13);
        requestLayout();
        SnsMethodCalculate.markEndTimeMs("setupPlayerPositionAndSize", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleTextureView");
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onMeasure", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleTextureView");
        if (this.f159306m == 0 || this.f159305i == 0) {
            setMeasuredDimension(1, 1);
            SnsMethodCalculate.markEndTimeMs("onMeasure", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleTextureView");
            return;
        }
        int defaultSize = View.getDefaultSize(1, i16);
        int defaultSize2 = View.getDefaultSize(1, i17);
        int i18 = this.f159306m;
        int i19 = this.f159305i;
        j8 j8Var = this.f159304h;
        j8Var.a(defaultSize, defaultSize2, i18, i19);
        setMeasuredDimension(j8Var.f181289g, j8Var.f181290h);
        SnsMethodCalculate.markEndTimeMs("onMeasure", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleTextureView");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture texture, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onSurfaceTextureAvailable", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleTextureView");
        o.g(texture, "texture");
        Surface surface = new Surface(texture);
        this.f159308o = surface;
        r rVar = this.f159307n;
        if (rVar != null) {
            rVar.b(surface, i16, i17, 1);
        }
        SnsMethodCalculate.markEndTimeMs("onSurfaceTextureAvailable", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleTextureView");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture texture) {
        r rVar;
        SnsMethodCalculate.markStartTimeMs("onSurfaceTextureDestroyed", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleTextureView");
        o.g(texture, "texture");
        Surface surface = this.f159308o;
        if (surface != null && (rVar = this.f159307n) != null) {
            rVar.a(surface);
        }
        this.f159308o = null;
        SnsMethodCalculate.markEndTimeMs("onSurfaceTextureDestroyed", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleTextureView");
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onSurfaceTextureSizeChanged", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleTextureView");
        o.g(surface, "surface");
        SnsMethodCalculate.markEndTimeMs("onSurfaceTextureSizeChanged", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleTextureView");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        SnsMethodCalculate.markStartTimeMs("onSurfaceTextureUpdated", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleTextureView");
        o.g(surface, "surface");
        SnsMethodCalculate.markEndTimeMs("onSurfaceTextureUpdated", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleTextureView");
    }

    @Override // tz3.u0
    public void setFlexibleSurfaceListener(r listener) {
        SnsMethodCalculate.markStartTimeMs("setFlexibleSurfaceListener", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleTextureView");
        o.g(listener, "listener");
        this.f159307n = listener;
        Surface surface = this.f159308o;
        boolean z16 = false;
        if (surface != null && surface.isValid()) {
            z16 = true;
        }
        if (z16) {
            Surface surface2 = this.f159308o;
            o.d(surface2);
            listener.b(surface2, getWidth(), getHeight(), 1);
        }
        SnsMethodCalculate.markEndTimeMs("setFlexibleSurfaceListener", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleTextureView");
    }

    @Override // tz3.u0
    public void setScaleType(k1 type) {
        SnsMethodCalculate.markStartTimeMs("setScaleType", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleTextureView");
        o.g(type, "type");
        this.f159304h.d(type);
        SnsMethodCalculate.markEndTimeMs("setScaleType", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleTextureView");
    }

    @Override // tz3.u0
    public void setupPlayerPositionAndSize(q84 media) {
        SnsMethodCalculate.markStartTimeMs("setupPlayerPositionAndSize", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleTextureView");
        o.g(media, "media");
        s84 s84Var = media.f408109p;
        if (s84Var == null) {
            SnsMethodCalculate.markEndTimeMs("setupPlayerPositionAndSize", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleTextureView");
        } else {
            k((int) s84Var.f409681d, (int) s84Var.f409682e);
            SnsMethodCalculate.markEndTimeMs("setupPlayerPositionAndSize", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleScaleTextureView");
        }
    }

    public FlexibleScaleTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f159304h = new j8();
        setSurfaceTextureListener(this);
    }

    public FlexibleScaleTextureView(Context context) {
        super(context);
        this.f159304h = new j8();
        setSurfaceTextureListener(this);
    }
}
