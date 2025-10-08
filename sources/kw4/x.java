package kw4;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* loaded from: classes3.dex */
public final class x extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f294437a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f294438b;

    public x(boolean z16, float f16) {
        this.f294437a = z16;
        this.f294438b = f16;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        int height;
        int height2;
        int height3;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(outline, "outline");
        if (view.getWidth() == 0 || view.getHeight() == 0) {
            return;
        }
        if (this.f294437a) {
            height3 = view.getHeight();
            height = 0;
            height2 = 0;
        } else {
            height = view.getHeight();
            height2 = view.getHeight();
            height3 = view.getHeight();
        }
        float f16 = this.f294438b;
        outline.setRect(0, (int) (height + ((0 - height) * f16)), view.getWidth(), (int) (height2 + ((height3 - height2) * f16)));
    }
}
