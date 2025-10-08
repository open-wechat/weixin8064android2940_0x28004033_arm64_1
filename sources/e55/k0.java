package e55;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class k0 extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f218820a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f218821b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f218822c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f218823d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f218824e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f218825f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f218826g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f218827h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f218828i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ c1 f218829j;

    public k0(int i16, float f16, int i17, int i18, int i19, int i26, int i27, float f17, float f18, c1 c1Var) {
        this.f218820a = i16;
        this.f218821b = f16;
        this.f218822c = i17;
        this.f218823d = i18;
        this.f218824e = i19;
        this.f218825f = i26;
        this.f218826g = i27;
        this.f218827h = f17;
        this.f218828i = f18;
        this.f218829j = c1Var;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(outline, "outline");
        int i16 = this.f218820a;
        float f16 = this.f218821b;
        float f17 = i16 + ((0 - i16) * f16);
        float f18 = this.f218822c + ((0 - r0) * f16);
        float width = this.f218823d + ((view.getWidth() - r0) * f16);
        float height = this.f218824e + ((view.getHeight() - r0) * f16);
        float f19 = this.f218825f + ((this.f218826g - r14) * f16);
        float f26 = this.f218828i;
        float f27 = this.f218827h;
        float f28 = f27 + ((f26 - f27) * f16);
        outline.setRoundRect((int) f17, (int) f18, (int) width, (int) height, f19);
        Object value = ((oh5.n) this.f218829j.f218728j).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        View view2 = (View) value;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f28));
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/widget/cedit/edit/FullScreenEditHelperHalfScreen$animOpen$1$1$1", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/ui/widget/cedit/edit/FullScreenEditHelperHalfScreen$animOpen$1$1$1", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}
