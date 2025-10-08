package d35;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.ui.MMActivity;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class o4 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f207939d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f207939d = oh5.h.a(new n4(activity));
    }

    public final void I3(x25.l0 state) {
        kotlin.jvm.internal.o.g(state, "state");
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) activity;
        StringBuilder sb6 = new StringBuilder("updateMenu: ");
        LinkedList linkedList = state.f419610o;
        sb6.append(linkedList.size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactTopMenuUIC", sb6.toString(), null);
        if (linkedList.size() > 0) {
            mMActivity.updateOptionMenuText(1, getString(R.string.f46412v5) + '(' + linkedList.size() + ')');
        } else {
            mMActivity.updateOptionMenuText(1, getString(R.string.f46412v5));
        }
        if (linkedList.size() > state.f419608m) {
            mMActivity.enableOptionMenu(1, true);
        } else {
            mMActivity.enableOptionMenu(1, false);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new m4(this));
    }
}
