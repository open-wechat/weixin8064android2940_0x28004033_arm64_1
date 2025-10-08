package xh1;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* loaded from: classes3.dex */
public final class r extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f423773a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f423774b;

    public r(float f16, float f17) {
        this.f423773a = f16;
        this.f423774b = f17;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(outline, "outline");
        float f16 = this.f423773a;
        outline.setRoundRect(0, (int) f16, view.getWidth(), view.getHeight() - ((int) f16), this.f423774b);
    }
}
