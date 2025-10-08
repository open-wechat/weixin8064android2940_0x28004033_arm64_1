package com.tencent.mm.pluginsdk.ui.chat;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class b6 extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f179894a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f179895b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f179896c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f179897d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f179898e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f179899f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f179900g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f179901h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f179902i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ n7 f179903j;

    public b6(int i16, float f16, int i17, int i18, int i19, int i26, int i27, float f17, float f18, n7 n7Var) {
        this.f179894a = i16;
        this.f179895b = f16;
        this.f179896c = i17;
        this.f179897d = i18;
        this.f179898e = i19;
        this.f179899f = i26;
        this.f179900g = i27;
        this.f179901h = f17;
        this.f179902i = f18;
        this.f179903j = n7Var;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(outline, "outline");
        int i16 = this.f179894a;
        float f16 = this.f179895b;
        float f17 = i16 + ((0 - i16) * f16);
        float f18 = this.f179896c + ((0 - r0) * f16);
        float width = this.f179897d + ((view.getWidth() - r0) * f16);
        float height = this.f179898e + ((view.getHeight() - r0) * f16);
        float f19 = this.f179899f + ((this.f179900g - r14) * f16);
        float f26 = this.f179902i;
        float f27 = this.f179901h;
        float f28 = f27 + ((f26 - f27) * f16);
        outline.setRoundRect((int) f17, (int) f18, (int) width, (int) height, f19);
        Object value = ((oh5.n) this.f179903j.f180126h).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        View view2 = (View) value;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f28));
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper$animOpen$1$1$1", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/pluginsdk/ui/chat/FullScreenEditHelper$animOpen$1$1$1", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}
