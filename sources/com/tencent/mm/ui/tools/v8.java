package com.tencent.mm.ui.tools;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class v8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f197464d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f197465e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ShowImageUI f197466f;

    public v8(ShowImageUI showImageUI, View view, View view2) {
        this.f197466f = showImageUI;
        this.f197464d = view;
        this.f197465e = view2;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        ShowImageUI showImageUI = this.f197466f;
        showImageUI.f196954q = true;
        this.f197464d.setBackgroundColor(showImageUI.getResources().getColor(R.color.f35393an));
        View view = this.f197464d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/tools/ShowImageUI$15", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/ui/tools/ShowImageUI$15", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        showImageUI.f196956s.setAlpha(1.0f);
        this.f197465e.setBackgroundColor(showImageUI.getResources().getColor(R.color.BW_0_Alpha_0_5));
        showImageUI.L6(showImageUI.getWindow(), true, false);
        new g4.b3(showImageUI.getWindow(), showImageUI.getWindow().getDecorView()).f235877a.f(2);
    }
}
