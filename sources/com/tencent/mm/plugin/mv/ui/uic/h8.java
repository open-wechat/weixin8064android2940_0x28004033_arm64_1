package com.tencent.mm.plugin.mv.ui.uic;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class h8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f142379d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f142380e;

    public h8(View view, int i16) {
        this.f142379d = view;
        this.f142380e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f142379d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(this.f142380e));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/uic/VisibleRecord$Companion$simpleSettingMethod$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/mv/ui/uic/VisibleRecord$Companion$simpleSettingMethod$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
