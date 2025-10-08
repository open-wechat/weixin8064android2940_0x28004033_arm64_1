package wk2;

import android.view.View;
import java.io.IOException;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class w4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u5 f393133d;

    public w4(u5 u5Var) {
        this.f393133d = u5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, IOException {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder$checkShopWindow$setShopWindowJump$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        if (z16) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder$checkShopWindow$setShopWindowJump$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        yc2.u3 u3Var = yc2.u3.B;
        u5 u5Var = this.f393133d;
        u5.b(u5Var, u3Var);
        u5.a(u5Var);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/holder/ShoppingPanelHeaderHolder$checkShopWindow$setShopWindowJump$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
