package com.tencent.mm.plugin.game.chatroom.view;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public abstract class m {
    public static final void a(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(v16, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/view/BaseItemAnimatorKt", "clear", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        v16.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(v16, "com/tencent/mm/plugin/game/chatroom/view/BaseItemAnimatorKt", "clear", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        v16.setScaleY(1.0f);
        v16.setScaleX(1.0f);
        v16.setTranslationY(0.0f);
        v16.setTranslationX(0.0f);
        v16.setRotation(0.0f);
        v16.setRotationY(0.0f);
        v16.setRotationX(0.0f);
        v16.setPivotY(v16.getMeasuredHeight() / 2.0f);
        v16.setPivotX(v16.getMeasuredWidth() / 2.0f);
        v16.animate().setInterpolator(null).setStartDelay(0L);
    }
}
