package com.tencent.mm.ui.tools;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class ia implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f197170d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f197171e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ShowVideoUI f197172f;

    public ia(ShowVideoUI showVideoUI, View view, View view2) {
        this.f197172f = showVideoUI;
        this.f197170d = view;
        this.f197171e = view2;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        ShowVideoUI showVideoUI = this.f197172f;
        showVideoUI.G = false;
        this.f197170d.setBackgroundColor(showVideoUI.getResources().getColor(R.color.f35550f3));
        View view = this.f197170d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/tools/ShowVideoUI$20", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/ui/tools/ShowVideoUI$20", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        this.f197171e.setBackgroundColor(showVideoUI.getResources().getColor(R.color.BW_0_Alpha_0_5));
        showVideoUI.L6(showVideoUI.getWindow(), true, true);
        new g4.b3(showVideoUI.getWindow(), showVideoUI.getWindow().getDecorView()).f235877a.a(2);
    }
}
