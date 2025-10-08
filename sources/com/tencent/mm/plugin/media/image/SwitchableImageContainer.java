package com.tencent.mm.plugin.media.image;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import be0.d;
import com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.ui.base.WxImageView;
import java.util.Arrays;
import kotlin.Metadata;
import oh5.l;
import p43.a;
import p43.o;
import p43.p;
import p43.q;
import p43.r;
import q43.c;
import q43.f;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B'\b\u0007\u0012\u0006\u0010\"\u001a\u00020!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\b\b\u0002\u0010&\u001a\u00020%\u00a2\u0006\u0004\b'\u0010(J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016R$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010 \u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f\u00a8\u0006)"}, d2 = {"Lcom/tencent/mm/plugin/media/image/SwitchableImageContainer;", "Landroid/widget/FrameLayout;", "", "Lp43/a;", "Landroid/view/View;", "getActiveView", "Landroid/graphics/PointF;", "getTranslationValues", "getTranslationScale", "Lcom/tencent/mm/ui/base/WxImageView;", "e", "Lcom/tencent/mm/ui/base/WxImageView;", "getSampleImageView", "()Lcom/tencent/mm/ui/base/WxImageView;", "setSampleImageView", "(Lcom/tencent/mm/ui/base/WxImageView;)V", "sampleImageView", "Lq43/c;", "g", "Lq43/c;", "getInnerLoader", "()Lq43/c;", "setInnerLoader", "(Lq43/c;)V", "innerLoader", "Lp43/o;", "h", "Lp43/o;", "getListener", "()Lp43/o;", "setListener", "(Lp43/o;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-gallery_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class SwitchableImageContainer extends FrameLayout implements a {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f139785i = 0;

    /* renamed from: d, reason: collision with root package name */
    public MultiTouchImageView f139786d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public WxImageView sampleImageView;

    /* renamed from: f, reason: collision with root package name */
    public f f139788f;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public c innerLoader;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public o listener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwitchableImageContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // p43.a
    public l a(float f16, float f17) {
        MultiTouchImageView multiTouchImageView = this.f139786d;
        Float fValueOf = Float.valueOf(0.0f);
        if (multiTouchImageView != null) {
            boolean z16 = false;
            if (multiTouchImageView != null && multiTouchImageView.getVisibility() == 0) {
                z16 = true;
            }
            if (z16) {
                MultiTouchImageView multiTouchImageView2 = this.f139786d;
                if (multiTouchImageView2 != null) {
                    multiTouchImageView2.c(f16, f17);
                }
                return new l(fValueOf, fValueOf);
            }
        }
        return new l(fValueOf, fValueOf);
    }

    @Override // p43.a
    public void b() {
        SubsamplingScaleImageView subsamplingScaleImageView;
        WxImageView wxImageView = this.sampleImageView;
        if (wxImageView == null || wxImageView.getVisibility() != 0 || (subsamplingScaleImageView = wxImageView.f64219f) == null) {
            return;
        }
        subsamplingScaleImageView.refreshRequiredTiles(true);
        wxImageView.f64219f.invalidate();
    }

    @Override // p43.a
    public void c(float f16) {
        SubsamplingScaleImageView subsamplingScaleImageView;
        WxImageView wxImageView = this.sampleImageView;
        if (wxImageView == null || wxImageView.getVisibility() != 0 || (subsamplingScaleImageView = wxImageView.f64219f) == null) {
            return;
        }
        subsamplingScaleImageView.startRevertAnimation();
    }

    public final void d() {
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            if (this.f139786d == null) {
                View childAt = getChildAt(i16);
                MultiTouchImageView multiTouchImageView = childAt instanceof MultiTouchImageView ? (MultiTouchImageView) childAt : null;
                if (multiTouchImageView != null) {
                    this.f139786d = multiTouchImageView;
                }
            }
            if (this.sampleImageView == null) {
                View childAt2 = getChildAt(i16);
                WxImageView wxImageView = childAt2 instanceof WxImageView ? (WxImageView) childAt2 : null;
                if (wxImageView != null) {
                    this.sampleImageView = wxImageView;
                    wxImageView.setForceTileFlag(d.Tile);
                    WxImageView wxImageView2 = this.sampleImageView;
                    if (wxImageView2 != null) {
                        wxImageView2.setDoubleTabZoomToNormal(true);
                    }
                }
            }
        }
    }

    public void e(f param) {
        kotlin.jvm.internal.o.g(param, "param");
        if (this.f139786d == null) {
            return;
        }
        boolean zA = param.f333068f.a(param);
        StringBuilder sb6 = new StringBuilder("load start, id: ");
        String str = param.f333064b;
        sb6.append(str);
        sb6.append(" type: ");
        sb6.append(param.f333067e.name());
        sb6.append(" path: ");
        sb6.append(param.c());
        sb6.append(" opt: ");
        sb6.append(zA);
        h(sb6.toString(), new Object[0]);
        if (this.sampleImageView != null && zA) {
            h("loadBigImage " + str, new Object[0]);
            String strC = param.c();
            f fVar = this.f139788f;
            boolean zB = kotlin.jvm.internal.o.b(strC, fVar != null ? fVar.c() : null);
            this.f139788f = param;
            if (param.f333067e != q43.l.f333082d) {
                if (!(param.c().length() == 0)) {
                    if (this.innerLoader != null) {
                        f fVarB = param.b(q43.l.f333084f, q43.l.f333083e);
                        String strC2 = param.c();
                        i("checkUseBigImageOpt, result: %b, path: %s", Boolean.valueOf(param.f333068f.a(param)), param.c());
                        WxImageView wxImageView = this.sampleImageView;
                        if (wxImageView == null) {
                            return;
                        }
                        if (zB) {
                            j(true, false);
                        }
                        wxImageView.setOnImageLoadEventListener(new p(this, strC2, fVarB, param));
                        c cVar = this.innerLoader;
                        if (cVar != null) {
                            cVar.a(param, new r(this, param));
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            h("load UNKNOWN param", new Object[0]);
            return;
        }
        h("loadDirectly " + str, new Object[0]);
        this.f139788f = param;
        if (param.f333067e != q43.l.f333082d) {
            if (!(param.c().length() == 0)) {
                String strC3 = param.c();
                c cVar2 = this.innerLoader;
                Bitmap bitmapB = cVar2 != null ? cVar2.b(param) : null;
                if (bitmapB != null && !bitmapB.isRecycled() && this.f139786d != null) {
                    g("use cache, fillBitmap path : %s");
                    Arrays.copyOf(new Object[]{strC3}, 1);
                    j(false, true);
                    f(bitmapB);
                    return;
                }
                MultiTouchImageView multiTouchImageView = this.f139786d;
                if (multiTouchImageView != null) {
                    multiTouchImageView.setImageBitmap(null);
                }
                j(false, true);
                f fVarA = param.a(q43.l.f333086h);
                c cVar3 = this.innerLoader;
                if (cVar3 != null) {
                    cVar3.a(fVarA, new q(this));
                }
                c cVar4 = this.innerLoader;
                if (cVar4 != null) {
                    cVar4.a(param, new q(this));
                    return;
                }
                return;
            }
        }
        h("load UNKNOWN param", new Object[0]);
    }

    public final void f(Bitmap bitmap) {
        MultiTouchImageView multiTouchImageView = this.f139786d;
        if (multiTouchImageView == null) {
            return;
        }
        multiTouchImageView.setEnableHorLongBmpMode(false);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        multiTouchImageView.f186055o = width;
        multiTouchImageView.f186056p = height;
        o oVar = this.listener;
        if (oVar != null) {
            oVar.q(bitmap.getWidth(), bitmap.getHeight());
        }
        multiTouchImageView.setImageBitmap(null);
        multiTouchImageView.setImageBitmap(bitmap);
        multiTouchImageView.invalidate();
    }

    public final String g(String str) {
        String str2;
        StringBuilder sb6 = new StringBuilder(" ");
        sb6.append(hashCode());
        sb6.append('#');
        f fVar = this.f139788f;
        if (fVar == null || (str2 = fVar.f333064b) == null) {
            str2 = LiteAppCenter.FRAMEWORK_TYPE_NONE;
        }
        sb6.append(str2);
        return str + sb6.toString();
    }

    public final View getActiveView() {
        WxImageView wxImageView = this.sampleImageView;
        if (wxImageView != null && wxImageView.getVisibility() == 0) {
            return this.sampleImageView;
        }
        MultiTouchImageView multiTouchImageView = this.f139786d;
        if (multiTouchImageView != null && multiTouchImageView.getVisibility() == 0) {
            return this.f139786d;
        }
        return null;
    }

    public final c getInnerLoader() {
        return this.innerLoader;
    }

    public final o getListener() {
        return this.listener;
    }

    public final WxImageView getSampleImageView() {
        return this.sampleImageView;
    }

    @Override // p43.a
    public PointF getTranslationScale() {
        WxImageView wxImageView = this.sampleImageView;
        if (wxImageView != null && wxImageView.getVisibility() == 0) {
            return wxImageView.getImageViewMatrixScale();
        }
        MultiTouchImageView multiTouchImageView = this.f139786d;
        if (multiTouchImageView == null || multiTouchImageView.getVisibility() != 0) {
            return null;
        }
        return multiTouchImageView.getImageViewMatrixScale();
    }

    @Override // p43.a
    public PointF getTranslationValues() {
        MultiTouchImageView multiTouchImageView;
        WxImageView wxImageView = this.sampleImageView;
        if (wxImageView != null && wxImageView.getVisibility() == 0) {
            return wxImageView.getImageViewMatrixTranslation();
        }
        MultiTouchImageView multiTouchImageView2 = this.f139786d;
        if (multiTouchImageView2 == null || multiTouchImageView2.getVisibility() != 0 || (multiTouchImageView = this.f139786d) == null) {
            return null;
        }
        return multiTouchImageView.getImageViewMatrixTranslation();
    }

    public final void h(String str, Object... objArr) {
        m2.e("MediaGallery.SwitchableImageContainer", g(str), Arrays.copyOf(objArr, objArr.length));
    }

    public final void i(String str, Object... objArr) {
        m2.j("MediaGallery.SwitchableImageContainer", g(str), Arrays.copyOf(objArr, objArr.length));
    }

    public final void j(boolean z16, boolean z17) {
        WxImageView wxImageView = this.sampleImageView;
        if (wxImageView != null) {
            wxImageView.setVisibility(z16 ? 0 : 8);
            WxImageView wxImageView2 = this.sampleImageView;
            if (wxImageView2 != null) {
                wxImageView2.setDrawFullSampleSizeBitmap(z16);
            }
        }
        MultiTouchImageView multiTouchImageView = this.f139786d;
        if (multiTouchImageView != null) {
            multiTouchImageView.setVisibility(z17 ? 0 : 8);
            MultiTouchImageView multiTouchImageView2 = this.f139786d;
            if (multiTouchImageView2 != null) {
                multiTouchImageView2.setImageBitmap(null);
            }
        }
        g("showImageView showWxImage:" + z16 + " showMultiTouchImage:" + z17);
        Arrays.copyOf(new Object[0], 0);
    }

    public final void setInnerLoader(c cVar) {
        this.innerLoader = cVar;
    }

    public final void setListener(o oVar) {
        this.listener = oVar;
    }

    public final void setSampleImageView(WxImageView wxImageView) {
        this.sampleImageView = wxImageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchableImageContainer(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
    }
}
