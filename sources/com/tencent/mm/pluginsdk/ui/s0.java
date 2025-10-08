package com.tencent.mm.pluginsdk.ui;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class s0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f180647d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f180648e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f180649f;

    public s0(View view, View view2, int i16) {
        this.f180647d = view;
        this.f180648e = view2;
        this.f180649f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f180647d;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        View view2 = this.f180648e;
        layoutParams.height = view2.getHeight();
        layoutParams.width = view2.getWidth();
        view.setLayoutParams(layoutParams);
        View view3 = this.f180647d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/FilePreviewItemConvert$onBindViewHolder$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/pluginsdk/ui/FilePreviewItemConvert$onBindViewHolder$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.f180647d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/FilePreviewItemConvert$onBindViewHolder$1$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view4.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view4, "com/tencent/mm/pluginsdk/ui/FilePreviewItemConvert$onBindViewHolder$1$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.animate().alpha(0.0f).setDuration(1000L).setListener(new r0(view, this.f180649f)).start();
    }
}
