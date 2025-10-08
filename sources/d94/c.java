package d94;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* loaded from: classes3.dex */
public final class c extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f209257a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f209258b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f209259c;

    public c(boolean z16, boolean z17, float f16) {
        this.f209257a = z16;
        this.f209258b = z17;
        this.f209259c = f16;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(outline, "outline");
        boolean z16 = this.f209258b;
        boolean z17 = this.f209257a;
        if (z17 && z16) {
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f209259c);
            return;
        }
        if (!z17) {
            if (z16) {
                outline.setRoundRect(0, (int) (0 - this.f209259c), view.getWidth(), view.getHeight(), this.f209259c);
            }
        } else {
            int width = view.getWidth();
            float height = view.getHeight();
            float f16 = this.f209259c;
            outline.setRoundRect(0, 0, width, (int) (height + f16), f16);
        }
    }
}
