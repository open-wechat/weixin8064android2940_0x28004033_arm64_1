package com.tencent.mm.ui.tools;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class ja implements gw4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f197181a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f197182b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ShowVideoUI f197183c;

    public ja(ShowVideoUI showVideoUI, int i16, View view) {
        this.f197183c = showVideoUI;
        this.f197181a = i16;
        this.f197182b = view;
    }

    @Override // gw4.a
    public void a(float f16) {
        this.f197183c.K.setTranslationY(-(this.f197181a * f16));
        View view = this.f197182b;
        float f17 = 1.0f - f16;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f17));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/tools/ShowVideoUI$21", "onUpdate", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/ui/tools/ShowVideoUI$21", "onUpdate", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}
