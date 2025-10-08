package b23;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.luckymoney.sns.SnsLuckyMoneyPrepareUI;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class x implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ SnsLuckyMoneyPrepareUI f11323d;

    public x(SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI) {
        this.f11323d = snsLuckyMoneyPrepareUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI$6", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 0) {
            SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI = this.f11323d;
            snsLuckyMoneyPrepareUI.hideTenpayKB();
            snsLuckyMoneyPrepareUI.hideVKB();
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI$6", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
