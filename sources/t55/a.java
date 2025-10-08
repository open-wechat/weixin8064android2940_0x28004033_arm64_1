package t55;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f361670a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f361671b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f361672c;

    public a(boolean z16, boolean z17, float f16) {
        this.f361670a = z16;
        this.f361671b = z17;
        this.f361672c = f16;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        o.g(view, "view");
        o.g(outline, "outline");
        boolean z16 = this.f361671b;
        boolean z17 = this.f361670a;
        if (z17 && z16) {
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f361672c);
            return;
        }
        if (!z17) {
            if (z16) {
                outline.setRoundRect(0, (int) (0 - this.f361672c), view.getWidth(), view.getHeight(), this.f361672c);
            }
        } else {
            int width = view.getWidth();
            float height = view.getHeight();
            float f16 = this.f361672c;
            outline.setRoundRect(0, 0, width, (int) (height + f16), f16);
        }
    }
}
