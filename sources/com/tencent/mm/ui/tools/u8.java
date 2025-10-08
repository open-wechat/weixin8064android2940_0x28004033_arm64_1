package com.tencent.mm.ui.tools;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class u8 implements gw4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f197448a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ShowImageUI f197449b;

    public u8(ShowImageUI showImageUI, View view) {
        this.f197449b = showImageUI;
        this.f197448a = view;
    }

    @Override // gw4.a
    public void a(float f16) {
        float f17 = 1.0f - f16;
        this.f197449b.f196956s.setAlpha(f17);
        View view = this.f197448a;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f17));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/tools/ShowImageUI$14", "onUpdate", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/ui/tools/ShowImageUI$14", "onUpdate", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}
