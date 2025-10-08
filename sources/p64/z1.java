package p64;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* loaded from: classes3.dex */
public final class z1 extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f325519a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f325520b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f325521c;

    public z1(boolean z16, boolean z17, float f16) {
        this.f325519a = z16;
        this.f325520b = z17;
        this.f325521c = f16;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(outline, "outline");
        boolean z16 = this.f325520b;
        boolean z17 = this.f325519a;
        if (z17 && z16) {
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f325521c);
            return;
        }
        if (!z17) {
            if (z16) {
                outline.setRoundRect(0, (int) (0 - this.f325521c), view.getWidth(), view.getHeight(), this.f325521c);
            }
        } else {
            int width = view.getWidth();
            float height = view.getHeight();
            float f16 = this.f325521c;
            outline.setRoundRect(0, 0, width, (int) (height + f16), f16);
        }
    }
}
