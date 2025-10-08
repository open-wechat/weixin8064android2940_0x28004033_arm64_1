package com.tencent.mm.plugin.textstatus.ui;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class w3 extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f164413a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f164414b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f164415c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f164416d;

    public w3(int i16, int i17, float f16, int i18) {
        this.f164413a = i16;
        this.f164414b = i17;
        this.f164415c = f16;
        this.f164416d = i18;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(outline, "outline");
        if (view.getWidth() != 0 && view.getHeight() != 0) {
            float f16 = this.f164415c;
            view.setScaleX((((this.f164413a / view.getWidth()) - 1.0f) * f16) + 1.0f);
            view.setScaleY((((this.f164414b / view.getHeight()) - 1.0f) * f16) + 1.0f);
            if (f16 > 0.8d) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf(1 - ((f16 - 0.8f) / 0.2f)));
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusCardFeedsActivity$handleExitAnimStyleCard$1$1$1", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(view, "com/tencent/mm/plugin/textstatus/ui/TextStatusCardFeedsActivity$handleExitAnimStyleCard$1$1$1", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            } else {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusCardFeedsActivity$handleExitAnimStyleCard$1$1$1", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(view, "com/tencent/mm/plugin/textstatus/ui/TextStatusCardFeedsActivity$handleExitAnimStyleCard$1$1$1", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
        }
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f164416d);
    }
}
