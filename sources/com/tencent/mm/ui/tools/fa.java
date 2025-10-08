package com.tencent.mm.ui.tools;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class fa implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f197125d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShowVideoUI f197126e;

    public fa(ShowVideoUI showVideoUI, View view) {
        this.f197126e = showVideoUI;
        this.f197125d = view;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        ShowVideoUI showVideoUI = this.f197126e;
        showVideoUI.G = true;
        this.f197125d.setBackgroundColor(showVideoUI.getResources().getColor(R.color.f35393an));
        View view = this.f197125d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/tools/ShowVideoUI$18", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/ui/tools/ShowVideoUI$18", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        showVideoUI.L6(showVideoUI.getWindow(), true, false);
        new g4.b3(showVideoUI.getWindow(), showVideoUI.getWindow().getDecorView()).f235877a.f(2);
    }
}
