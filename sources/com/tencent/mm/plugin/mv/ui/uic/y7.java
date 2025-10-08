package com.tencent.mm.plugin.mv.ui.uic;

import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class y7 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f142743d;

    public y7(TextView textView) {
        this.f142743d = textView;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/uic/MusicMvSongInfoUIC$update$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (kotlin.jvm.internal.o.b(view, this.f142743d)) {
            int action = motionEvent.getAction();
            if (action == 0) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(Float.valueOf(0.3f));
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvSongInfoUIC$update$2", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(view, "com/tencent/mm/plugin/mv/ui/uic/MusicMvSongInfoUIC$update$2", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
            } else if (action == 1) {
                view.performClick();
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList3);
                ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvSongInfoUIC$update$2", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList3.get(0)).floatValue());
                ie0.a.f(view, "com/tencent/mm/plugin/mv/ui/uic/MusicMvSongInfoUIC$update$2", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
            } else if (action == 3) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList4.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList4);
                ie0.a.d(view, arrayList4.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvSongInfoUIC$update$2", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList4.get(0)).floatValue());
                ie0.a.f(view, "com/tencent/mm/plugin/mv/ui/uic/MusicMvSongInfoUIC$update$2", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/mv/ui/uic/MusicMvSongInfoUIC$update$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
