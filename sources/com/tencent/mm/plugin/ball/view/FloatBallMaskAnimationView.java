package com.tencent.mm.plugin.ball.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Objects;
import ki1.w0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import rd5.t0;
import wt.g0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\b\u000b\u0010\fB#\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\b\u000b\u0010\u000fJ\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/plugin/ball/view/FloatBallMaskAnimationView;", "Landroid/widget/FrameLayout;", "Lwt/g0;", "Landroid/graphics/Bitmap;", "bitmap", "Loh5/f0;", "setMaskBitmap", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-ball_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FloatBallMaskAnimationView extends FrameLayout implements g0 {

    /* renamed from: d, reason: collision with root package name */
    public WindowManager f88076d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f88077e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f88078f;

    /* renamed from: g, reason: collision with root package name */
    public Boolean f88079g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FloatBallMaskAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public void a() {
        this.f88079g = null;
        if (getVisibility() != 8) {
            setVisibility(8);
            setScaleX(1.0f);
            setScaleY(1.0f);
            setTranslationX(0.0f);
            setTranslationY(0.0f);
            setClipToOutline(false);
        }
    }

    public void b() {
        if (!this.f88078f) {
            m2.s("MicroMsg.FloatBallMaskAnimationView", "show not attached", null);
            this.f88079g = Boolean.TRUE;
        } else if (getVisibility() != 0) {
            setVisibility(0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        m2.j("MicroMsg.FloatBallMaskAnimationView", "onAttachedToWindow", null);
        super.onAttachedToWindow();
        this.f88078f = true;
        Boolean bool = this.f88079g;
        if (bool != null) {
            bool.booleanValue();
            this.f88079g = null;
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m2.j("MicroMsg.FloatBallMaskAnimationView", "onDetachedFromWindow", null);
        this.f88078f = false;
    }

    @Override // wt.g0
    public void setMaskBitmap(Bitmap bitmap) {
        Objects.toString(bitmap);
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        ImageView imageView = this.f88077e;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
        }
        ((t0) t0.f344539d).B(new w0(this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatBallMaskAnimationView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        Object systemService = context.getSystemService("window");
        o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f88076d = (WindowManager) systemService;
        View.inflate(context, R.layout.e97, this);
        setVisibility(8);
        this.f88077e = (ImageView) findViewById(R.id.tg_);
    }
}
