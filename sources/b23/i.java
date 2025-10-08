package b23;

import android.view.View;
import android.view.animation.BounceInterpolator;
import android.view.animation.ScaleAnimation;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.sns.SnsLuckyMoneyPrepareUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SnsLuckyMoneyPrepareUI f11299d;

    public i(SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI) {
        this.f11299d = snsLuckyMoneyPrepareUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI = this.f11299d;
        View view = snsLuckyMoneyPrepareUI.f137077u;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI$15", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI$15", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(800L);
        scaleAnimation.setStartOffset(200L);
        scaleAnimation.setInterpolator(new BounceInterpolator());
        snsLuckyMoneyPrepareUI.findViewById(R.id.j5h).startAnimation(scaleAnimation);
    }
}
