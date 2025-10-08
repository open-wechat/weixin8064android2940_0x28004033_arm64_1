package com.tencent.mm.pluginsdk.ui.chat;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class y5 extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f180337a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f180338b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f180339c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f180340d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f180341e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f180342f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f180343g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f180344h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f180345i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ n7 f180346j;

    public y5(int i16, float f16, int i17, int i18, int i19, int i26, int i27, float f17, float f18, n7 n7Var) {
        this.f180337a = i16;
        this.f180338b = f16;
        this.f180339c = i17;
        this.f180340d = i18;
        this.f180341e = i19;
        this.f180342f = i26;
        this.f180343g = i27;
        this.f180344h = f17;
        this.f180345i = f18;
        this.f180346j = n7Var;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(outline, "outline");
        int width = view.getWidth();
        int height = view.getHeight();
        float f16 = 0;
        float f17 = this.f180337a - 0;
        float f18 = this.f180338b;
        float f19 = width + ((this.f180340d - width) * f18);
        float f26 = height + ((this.f180341e - height) * f18);
        float f27 = this.f180342f + ((this.f180343g - r2) * f18);
        float f28 = this.f180345i;
        float f29 = this.f180344h;
        float f36 = f29 + ((f28 - f29) * f18);
        outline.setRoundRect((int) ((f17 * f18) + f16), (int) (f16 + ((this.f180339c - 0) * f18)), (int) f19, (int) f26, f27);
        Object value = ((oh5.n) this.f180346j.f180126h).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        View view2 = (View) value;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f36));
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper$animClose$2$1$1", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper$animClose$2$1$1", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}
