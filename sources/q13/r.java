package q13;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.prepare.WxaLuckyMoneyPrepareUI;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class r implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaLuckyMoneyPrepareUI f332287d;

    public r(WxaLuckyMoneyPrepareUI wxaLuckyMoneyPrepareUI) {
        this.f332287d = wxaLuckyMoneyPrepareUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/appbrand/ui/prepare/WxaLuckyMoneyPrepareUI$4", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 0) {
            WxaLuckyMoneyPrepareUI wxaLuckyMoneyPrepareUI = this.f332287d;
            wxaLuckyMoneyPrepareUI.hideTenpayKB();
            wxaLuckyMoneyPrepareUI.hideVKB();
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/luckymoney/appbrand/ui/prepare/WxaLuckyMoneyPrepareUI$4", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
