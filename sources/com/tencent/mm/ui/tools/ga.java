package com.tencent.mm.ui.tools;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class ga implements gw4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f197142a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f197143b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ShowVideoUI f197144c;

    public ga(ShowVideoUI showVideoUI, int i16, View view) {
        this.f197144c = showVideoUI;
        this.f197142a = i16;
        this.f197143b = view;
    }

    @Override // gw4.a
    public void a(float f16) {
        float f17 = 1.0f - f16;
        this.f197144c.K.setTranslationY(-(this.f197142a * f17));
        View view = this.f197143b;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f17));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/tools/ShowVideoUI$19", "onUpdate", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/ui/tools/ShowVideoUI$19", "onUpdate", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}
