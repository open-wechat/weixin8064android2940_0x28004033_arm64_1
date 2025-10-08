package hp1;

import android.view.View;
import android.view.animation.AnimationSet;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.collect.ui.CollectMainUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public class i2 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f263956a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedList f263957b = new LinkedList();

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CollectMainUI f263958c;

    public i2(CollectMainUI collectMainUI, c1 c1Var) {
        this.f263958c = collectMainUI;
    }

    public void a() {
        boolean z16 = this.f263956a;
        LinkedList linkedList = this.f263957b;
        if (z16) {
            linkedList.size();
            return;
        }
        if (linkedList.isEmpty()) {
            return;
        }
        f2 f2Var = (f2) linkedList.poll();
        this.f263956a = true;
        int i16 = CollectMainUI.Y1;
        CollectMainUI collectMainUI = this.f263958c;
        collectMainUI.e7();
        collectMainUI.D.setLayoutParams(new LinearLayout.LayoutParams(collectMainUI.f90999z.getWidth(), collectMainUI.f90999z.getHeight() + is4.a.b(collectMainUI.getContext(), 8)));
        TextView textView = collectMainUI.F;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        AppCompatActivity context = collectMainUI.getContext();
        String str = f2Var.f222760n;
        float textSize = collectMainUI.F.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize));
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(collectMainUI.E, f2Var.f222753d);
        collectMainUI.G.setText(com.tencent.mm.wallet_core.ui.r1.n(f2Var.f222755f, f2Var.f222756g));
        View view = collectMainUI.D;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        int i17 = 0;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/collect/ui/CollectMainUI$ToastAnimationHelper", "doAnimation", "(Lcom/tencent/mm/plugin/collect/ui/CollectMainUI$PayerMsgWrapper;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/collect/ui/CollectMainUI$ToastAnimationHelper", "doAnimation", "(Lcom/tencent/mm/plugin/collect/ui/CollectMainUI$PayerMsgWrapper;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        AnimationSet animationSet = new AnimationSet(false);
        animationSet.addAnimation(new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f, 1, 0.5f, 1, 0.5f));
        int i18 = 0;
        while (true) {
            List list = collectMainUI.S;
            if (i17 >= ((LinkedList) list).size()) {
                break;
            }
            if (((f2) ((LinkedList) list).get(i17)).f222754e.equals(f2Var.f222754e)) {
                i18 = i17;
            }
            i17++;
        }
        float f16 = CollectMainUI.Z1;
        float height = (collectMainUI.f90999z.getHeight() / 2) + 0.0f;
        if (collectMainUI.f90991w.getVisibility() == 0) {
            height += collectMainUI.f90991w.getHeight();
        }
        int i19 = CollectMainUI.f90968a2;
        float f17 = height + (i18 * i19) + (i19 / 2);
        collectMainUI.f90999z.getLocationInWindow(new int[2]);
        animationSet.addAnimation(new TranslateAnimation(0.0f, f16, 0.0f, (int) (f17 + (r4[1] - CollectMainUI.Y1))));
        animationSet.setDuration(300L);
        animationSet.setInterpolator(new DecelerateInterpolator());
        animationSet.setAnimationListener(new g2(this, f2Var));
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(300L);
        scaleAnimation.setInterpolator(new LinearInterpolator());
        scaleAnimation.setAnimationListener(new h2(this, animationSet));
        collectMainUI.D.startAnimation(scaleAnimation);
    }
}
