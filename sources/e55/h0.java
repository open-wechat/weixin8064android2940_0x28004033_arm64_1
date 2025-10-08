package e55;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class h0 extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f218798a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f218799b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f218800c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f218801d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f218802e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f218803f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f218804g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f218805h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f218806i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ c1 f218807j;

    public h0(int i16, float f16, int i17, int i18, int i19, int i26, int i27, float f17, float f18, c1 c1Var) {
        this.f218798a = i16;
        this.f218799b = f16;
        this.f218800c = i17;
        this.f218801d = i18;
        this.f218802e = i19;
        this.f218803f = i26;
        this.f218804g = i27;
        this.f218805h = f17;
        this.f218806i = f18;
        this.f218807j = c1Var;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(outline, "outline");
        int width = view.getWidth();
        int height = view.getHeight();
        float f16 = 0;
        float f17 = this.f218798a - 0;
        float f18 = this.f218799b;
        float f19 = width + ((this.f218801d - width) * f18);
        float f26 = height + ((this.f218802e - height) * f18);
        float f27 = this.f218803f + ((this.f218804g - r2) * f18);
        float f28 = this.f218806i;
        float f29 = this.f218805h;
        float f36 = f29 + ((f28 - f29) * f18);
        outline.setRoundRect((int) ((f17 * f18) + f16), (int) (f16 + ((this.f218800c - 0) * f18)), (int) f19, (int) f26, f27);
        Object value = ((oh5.n) this.f218807j.f218728j).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        View view2 = (View) value;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f36));
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/widget/cedit/edit/FullScreenEditHelperHalfScreen$animClose$2$1$1", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/ui/widget/cedit/edit/FullScreenEditHelperHalfScreen$animClose$2$1$1", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}
