package dh3;

import android.content.res.Resources;
import android.os.Message;
import android.view.View;
import android.view.animation.Animation;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class m0 extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n0 f211544a;

    public m0(n0 n0Var) {
        this.f211544a = n0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message msg) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(msg, "msg");
        Object obj = msg.obj;
        if (obj instanceof View) {
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type android.view.View");
            View view = (View) obj;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/radar/ui/RadarViewController$AvatarAnimator$delayShowHandler$1", "handleMessage", "(Landroid/os/Message;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/radar/ui/RadarViewController$AvatarAnimator$delayShowHandler$1", "handleMessage", "(Landroid/os/Message;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.clearAnimation();
            n0 n0Var = this.f211544a;
            if (n0Var.f211547b) {
                return;
            }
            Object tag = view.getTag(n0Var.f211549d.f145834v);
            Animation animationA = tag instanceof Animation ? (Animation) tag : null;
            if (animationA == null) {
                animationA = n0Var.a();
            }
            view.startAnimation(animationA);
        }
    }
}
