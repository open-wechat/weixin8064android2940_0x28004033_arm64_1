package hp1;

import android.view.View;
import android.view.animation.Animation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class g2 implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ f2 f263927a;

    /* renamed from: b */
    public final /* synthetic */ i2 f263928b;

    public g2(i2 i2Var, f2 f2Var) {
        this.f263928b = i2Var;
        this.f263927a = f2Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        i2 i2Var = this.f263928b;
        View view = i2Var.f263958c.D;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/collect/ui/CollectMainUI$ToastAnimationHelper$1", "onAnimationEnd", "(Landroid/view/animation/Animation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/collect/ui/CollectMainUI$ToastAnimationHelper$1", "onAnimationEnd", "(Landroid/view/animation/Animation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        f2 f2Var = this.f263927a;
        String str = f2Var.f222754e;
        int i16 = 0;
        while (true) {
            if (i16 >= ((LinkedList) i2Var.f263958c.S).size()) {
                break;
            }
            if (((f2) ((LinkedList) i2Var.f263958c.S).get(i16)).f222754e.equals(f2Var.f222754e)) {
                ((f2) ((LinkedList) i2Var.f263958c.S).get(i16)).f263920s = true;
                String str2 = f2Var.f222754e;
                break;
            }
            i16++;
        }
        i2Var.f263958c.e7();
        i2Var.f263956a = false;
        i2Var.a();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
