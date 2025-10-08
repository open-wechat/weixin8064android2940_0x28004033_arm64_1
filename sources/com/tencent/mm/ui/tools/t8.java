package com.tencent.mm.ui.tools;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class t8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f197423d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f197424e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ShowImageUI f197425f;

    public t8(ShowImageUI showImageUI, View view, View view2) {
        this.f197425f = showImageUI;
        this.f197423d = view;
        this.f197424e = view2;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        ShowImageUI showImageUI = this.f197425f;
        showImageUI.f196954q = false;
        this.f197423d.setBackgroundColor(showImageUI.getResources().getColor(R.color.f35550f3));
        View view = this.f197423d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/tools/ShowImageUI$13", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/ui/tools/ShowImageUI$13", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        showImageUI.f196956s.setAlpha(0.0f);
        this.f197424e.setBackgroundColor(showImageUI.getResources().getColor(R.color.BW_0_Alpha_0_5));
        showImageUI.L6(showImageUI.getWindow(), true, true);
        new g4.b3(showImageUI.getWindow(), showImageUI.getWindow().getDecorView()).f235877a.a(2);
    }
}
