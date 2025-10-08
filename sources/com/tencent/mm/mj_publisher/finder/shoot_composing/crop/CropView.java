package com.tencent.mm.mj_publisher.finder.shoot_composing.crop;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.maas.camstudio.MJCamSpatialDesc;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.media.s5;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import g4.a1;
import g4.o1;
import java.util.WeakHashMap;
import js4.m;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import zq0.b;
import zq0.d;
import zq0.e;
import zq0.f;
import zq0.j;
import zq0.k;
import zq0.n;
import zq0.p;
import zq0.q;
import zq0.r;
import zq0.s;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010'\u001a\u00020&\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(\u0012\b\b\u0002\u0010+\u001a\u00020*\u00a2\u0006\u0004\b,\u0010-J\u001a\u0010\u0006\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002R\u001b\u0010\f\u001a\u00020\u00078BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\r8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00128BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0019\u001a\u00020\u00128BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\t\u001a\u0004\b\u0018\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00128BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\t\u001a\u0004\b\u001b\u0010\u0015R\u001b\u0010\u001f\u001a\u00020\u00128BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001d\u0010\t\u001a\u0004\b\u001e\u0010\u0015R\u001b\u0010\"\u001a\u00020\u00128BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b \u0010\t\u001a\u0004\b!\u0010\u0015R\u001b\u0010%\u001a\u00020\u00128BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b#\u0010\t\u001a\u0004\b$\u0010\u0015\u00a8\u0006."}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/shoot_composing/crop/CropView;", "Landroid/widget/FrameLayout;", "Lkotlin/Function1;", "Lcom/tencent/maas/camstudio/MJCamSpatialDesc;", "Loh5/f0;", "onExitListener", "setExitOnClickListener", "Lcom/tencent/mm/mj_publisher/finder/shoot_composing/crop/CropDrawView;", "d", "Loh5/g;", "getCropDraw", "()Lcom/tencent/mm/mj_publisher/finder/shoot_composing/crop/CropDrawView;", "cropDraw", "Landroid/widget/ImageView;", "e", "getCropImage", "()Landroid/widget/ImageView;", s5.NAME, "Landroid/view/View;", "f", "getBottomContainer", "()Landroid/view/View;", "bottomContainer", "g", "getRotateBtn", "rotateBtn", "h", "getMirrorBtn", "mirrorBtn", "i", "getResetText", "resetText", "m", "getCancelBtn", "cancelBtn", "n", "getOkBtn", "okBtn", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-vlog-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class CropView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final g cropDraw;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final g cropImage;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final g bottomContainer;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final g rotateBtn;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final g mirrorBtn;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final g resetText;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public final g cancelBtn;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public final g okBtn;

    /* renamed from: o, reason: collision with root package name */
    public MJCamSpatialDesc f65553o;

    /* renamed from: p, reason: collision with root package name */
    public MJCamSpatialDesc f65554p;

    /* renamed from: q, reason: collision with root package name */
    public long f65555q;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CropView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(com.tencent.mm.mj_publisher.finder.shoot_composing.crop.CropView r18) {
        /*
            Method dump skipped, instructions count: 792
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_publisher.finder.shoot_composing.crop.CropView.b(com.tencent.mm.mj_publisher.finder.shoot_composing.crop.CropView):void");
    }

    public static final void c(CropView cropView, float f16) {
        cropView.getClass();
        float f17 = m.a(a3.f181960a).getDisplayMetrics().density * 30.0f * 2.0f;
        float width = cropView.getCropDraw().getWidth() - f17;
        float height = (cropView.getCropDraw().getHeight() - f17) - cropView.getBottomContainer().getHeight();
        float left = (cropView.getCropDraw().getLeft() + cropView.getCropDraw().getRight()) / 2.0f;
        float top = ((cropView.getCropDraw().getTop() + cropView.getCropDraw().getBottom()) - cropView.getBottomContainer().getHeight()) / 2.0f;
        float f18 = f16 * height;
        if (width > f18) {
            width = f18;
        } else {
            height = width / f16;
        }
        CropDrawView cropDraw = cropView.getCropDraw();
        float f19 = width / 2.0f;
        float f26 = height / 2.0f;
        cropDraw.clipRect.set(left - f19, top - f26, left + f19, top + f26);
        cropDraw.invalidate();
    }

    private final View getBottomContainer() {
        Object value = this.bottomContainer.getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    private final View getCancelBtn() {
        Object value = this.cancelBtn.getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CropDrawView getCropDraw() {
        Object value = this.cropDraw.getValue();
        o.f(value, "getValue(...)");
        return (CropDrawView) value;
    }

    private final ImageView getCropImage() {
        Object value = this.cropImage.getValue();
        o.f(value, "getValue(...)");
        return (ImageView) value;
    }

    private final View getMirrorBtn() {
        Object value = this.mirrorBtn.getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    private final View getOkBtn() {
        Object value = this.okBtn.getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    private final View getResetText() {
        Object value = this.resetText.getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    private final View getRotateBtn() {
        Object value = this.rotateBtn.getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d() {
        /*
            Method dump skipped, instructions count: 772
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_publisher.finder.shoot_composing.crop.CropView.d():void");
    }

    public final boolean e() {
        if (getVisibility() != 0) {
            return false;
        }
        setVisibility(8);
        getCancelBtn().callOnClick();
        return true;
    }

    public final void f(MJCamSpatialDesc desc, Bitmap bitmap) {
        o.g(desc, "desc");
        o.g(bitmap, "bitmap");
        this.f65553o = desc;
        this.f65554p = new MJCamSpatialDesc(desc.getViewPointSize().m40clone(), desc.getScaleMode(), desc.getRotationMode(), desc.getFlipMode(), desc.getScale(), desc.getPosition().m40clone());
        ImageView cropImage = getCropImage();
        ViewGroup.LayoutParams layoutParams = getCropImage().getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(bitmap.getWidth());
        sb6.append(':');
        sb6.append(bitmap.getHeight());
        String string = sb6.toString();
        m2.j("MicroMsg.CropView", "cropImage ratio: " + string, null);
        layoutParams2.B = string;
        cropImage.setLayoutParams(layoutParams2);
        getCropImage().setImageBitmap(bitmap);
        getCropImage().setScaleType(ImageView.ScaleType.FIT_XY);
        WeakHashMap weakHashMap = o1.f235921a;
        if (!a1.c(this) || isLayoutRequested()) {
            addOnLayoutChangeListener(new q(this, desc));
        } else {
            c(this, desc.getViewPointSize().f29312x / desc.getViewPointSize().f29313y);
            d();
        }
    }

    public final void setExitOnClickListener(l onExitListener) {
        o.g(onExitListener, "onExitListener");
        getOkBtn().setOnClickListener(new r(onExitListener, this));
        getCancelBtn().setOnClickListener(new s(onExitListener, this));
    }

    public /* synthetic */ CropView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CropView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        oh5.i iVar = oh5.i.f319905f;
        this.cropDraw = h.b(iVar, new j(this));
        this.cropImage = h.b(iVar, new k(this));
        this.bottomContainer = h.b(iVar, new zq0.h(this));
        this.rotateBtn = h.b(iVar, new p(this));
        this.mirrorBtn = h.b(iVar, new zq0.m(this));
        this.resetText = h.b(iVar, new zq0.o(this));
        this.cancelBtn = h.b(iVar, new zq0.i(this));
        this.okBtn = h.b(iVar, new n(this));
        LayoutInflater.from(context).inflate(R.layout.dxz, this);
        getRotateBtn().setOnClickListener(new b(this));
        getMirrorBtn().setOnClickListener(new d(this));
        getResetText().setOnClickListener(new e(this));
        getCropDraw().setOnTouchListener(new f(new mo0.h(context, new zq0.l(this))));
    }
}
