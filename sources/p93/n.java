package p93;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* loaded from: classes3.dex */
public final class n extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f325866a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f325867b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f325868c;

    public n(boolean z16, boolean z17, float f16) {
        this.f325866a = z16;
        this.f325867b = z17;
        this.f325868c = f16;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(outline, "outline");
        boolean z16 = this.f325867b;
        boolean z17 = this.f325866a;
        if (z17 && z16) {
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f325868c);
            return;
        }
        if (!z17) {
            if (z16) {
                outline.setRoundRect(0, (int) (0 - this.f325868c), view.getWidth(), view.getHeight(), this.f325868c);
            }
        } else {
            int width = view.getWidth();
            float height = view.getHeight();
            float f16 = this.f325868c;
            outline.setRoundRect(0, 0, width, (int) (height + f16), f16);
        }
    }
}
