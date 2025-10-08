package xq0;

import android.view.View;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final /* synthetic */ class t5 extends kotlin.jvm.internal.m implements di5.a {
    public t5(Object obj) {
        super(0, obj, ShootComposingPluginLayout.class, "onFirstFramePresent", "onFirstFramePresent()V", 0);
    }

    @Override // di5.a
    public Object invoke() {
        View view = ((ShootComposingPluginLayout) this.receiver).P;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingPluginLayout", "onFirstFramePresent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingPluginLayout", "onFirstFramePresent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
