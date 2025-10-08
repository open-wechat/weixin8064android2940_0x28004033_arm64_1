package com.tencent.mm.dynamicbackground.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kp.d;
import kp.h;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\n\u0010\u000bB!\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u0002\u00a2\u0006\u0004\b\n\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/dynamicbackground/view/GradientColorBackgroundView;", "Landroid/view/View;", "", "updateMode", "Loh5/f0;", "setUpdateMode", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "dynamicbg_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes9.dex */
public final class GradientColorBackgroundView extends View {

    /* renamed from: d, reason: collision with root package name */
    public final Paint f61796d;

    /* renamed from: e, reason: collision with root package name */
    public int f61797e;

    /* renamed from: f, reason: collision with root package name */
    public int f61798f;

    /* renamed from: g, reason: collision with root package name */
    public int f61799g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f61800h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GradientColorBackgroundView(Context context) {
        super(context);
        o.h(context, "context");
        this.f61796d = new Paint();
        this.f61797e = -5778734;
        this.f61798f = -14072734;
        new d();
        this.f61800h = true;
        b();
    }

    public final void a(boolean z16) {
        this.f61796d.setShader(new LinearGradient(0.0f, 0.0f, getWidth(), getHeight(), this.f61797e, this.f61798f, Shader.TileMode.CLAMP));
        if (z16) {
            invalidate();
        }
        this.f61800h = false;
    }

    public final void b() {
        this.f61799g = 1;
        Context context = getContext();
        o.c(context, "context");
        this.f61797e = context.getResources().getColor(R.color.f35736kb);
        Context context2 = getContext();
        o.c(context2, "context");
        this.f61798f = context2.getResources().getColor(R.color.f35735ka);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f61799g == 1) {
            if (this.f61800h) {
                a(true);
            }
        } else if (this.f61800h) {
            a(true);
        }
        if (canvas != null) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.f61796d);
        }
    }

    public final void setUpdateMode(int i16) {
        h.b("MicroMsg.GradientColorBackgroundView", "alvinluo setUpdateMode: %d", Integer.valueOf(i16));
        if (this.f61799g != i16) {
            this.f61799g = i16;
            a(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GradientColorBackgroundView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.h(context, "context");
        o.h(attributeSet, "attributeSet");
        this.f61796d = new Paint();
        this.f61797e = -5778734;
        this.f61798f = -14072734;
        new d();
        this.f61800h = true;
        b();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GradientColorBackgroundView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.h(context, "context");
        o.h(attributeSet, "attributeSet");
        this.f61796d = new Paint();
        this.f61797e = -5778734;
        this.f61798f = -14072734;
        new d();
        this.f61800h = true;
        b();
    }
}
