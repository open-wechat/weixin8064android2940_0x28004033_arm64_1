package te2;

import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import org.json.JSONException;
import qb2.nc;
import tw4.u7;
import wq4.zz1;
import y62.ta;

/* loaded from: classes.dex */
public final class n1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f363987d;

    public n1(o2 o2Var) {
        this.f363987d = o2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, NumberFormatException {
        boolean z16;
        ta taVar;
        Editable text;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback$initView$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        if (z16) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback$initView$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Integer[] numArr = {2, 3};
        o2 o2Var = this.f363987d;
        f fVar = o2Var.f363997f;
        if (!ph5.z.E(numArr, fVar != null ? Integer.valueOf(((x0) fVar).f364124y.b()) : null)) {
            EditText editText = o2Var.F;
            String string = (editText == null || (text = editText.getText()) == null) ? null : text.toString();
            if (string == null || string.length() == 0) {
                MMActivity mMActivity = o2Var.f363996e;
                u7.makeText(mMActivity, mMActivity.getString(R.string.drm), 0).show();
                ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback$initView$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
        }
        f fVar2 = o2Var.f363997f;
        if (fVar2 != null && ((x0) fVar2).f364124y.b() == 2) {
            if (fVar2 != null) {
                us4.i.c(new LifecycleScope("FinderLiveLotteryCreateViewCallback", o2Var.f363996e, 0, 4, null), null, new m1(o2Var, ((x0) fVar2).r(), null), 1, null);
            }
        } else if (fVar2 != null) {
            x0 x0Var = (x0) fVar2;
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_LOTTERY_LICENSE_BOOLEAN_SYNC, Boolean.TRUE);
            if (x0Var.f364123x == 0) {
                x0Var.i(null, 0);
            } else {
                x0Var.t();
            }
        }
        LiveRoomControllerStore liveRoomControllerStore = nc.F;
        if (liveRoomControllerStore != null && (taVar = (ta) liveRoomControllerStore.controller(ta.class)) != null) {
            taVar.T3(zz1.kActionType_CreateLottery);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback$initView$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
