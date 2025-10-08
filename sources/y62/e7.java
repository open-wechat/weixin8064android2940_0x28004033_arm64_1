package y62;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import java.util.ArrayList;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.mp3;
import wq4.rx3;

/* loaded from: classes3.dex */
public final class e7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j7 f430518d;

    public e7(j7 j7Var) {
        this.f430518d = j7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        LinkedList list;
        mp3 mp3Var;
        LiveMutableData liveMutableData;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/GiftFundingCardController$sendGiftListener$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j7 j7Var = this.f430518d;
        rx3 rx3Var = j7Var.f430980s;
        if (rx3Var != null && (list = rx3Var.getList(2)) != null && (mp3Var = (mp3) ph5.n0.X(list)) != null) {
            if (mp3Var.getInteger(3) == 2) {
                com.tencent.mm.plugin.finder.live.plugin.rk rkVar = (com.tencent.mm.plugin.finder.live.plugin.rk) j7Var.E3(com.tencent.mm.plugin.finder.live.plugin.rk.class);
                if (rkVar != null) {
                    Bundle bundle = new Bundle();
                    String string = rx3Var.getString(5);
                    bundle.putString("PARAM_FINDER_LIVE_SEND_GIFT_FUNDING_TASK_ID", string != null ? string : "");
                    rkVar.f108140w1 = bundle;
                }
                zd2.k2 k2Var = (zd2.k2) j7Var.business(zd2.k2.class);
                if (k2Var != null && (liveMutableData = k2Var.f443866f) != null) {
                    liveMutableData.postValue(new zd2.i2(true, 0, 2, null));
                }
                j7Var.X3(2);
            } else {
                Bundle bundle2 = new Bundle();
                bundle2.putString("PARAM_FINDER_LIVE_GIFT_ID", mp3Var.getString(0));
                bundle2.putBoolean("PARAM_FINDER_LIVE_SHOW_SEND_BTN", false);
                String string2 = rx3Var.getString(5);
                bundle2.putString("PARAM_FINDER_LIVE_SEND_GIFT_FUNDING_TASK_ID", string2 != null ? string2 : "");
                j7Var.L3(aj0.b.T1, bundle2);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/GiftFundingCardController$sendGiftListener$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
