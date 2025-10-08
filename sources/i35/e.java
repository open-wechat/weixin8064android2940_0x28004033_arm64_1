package i35;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.xa;
import ft4.f;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import x25.l0;

/* loaded from: classes.dex */
public final class e extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final g f266615d;

    /* renamed from: e, reason: collision with root package name */
    public final g f266616e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f266615d = h.a(new d(this));
        this.f266616e = h.a(new c(this));
    }

    public final void I3(l0 state) {
        StringBuilder sb6;
        int size;
        o.g(state, "state");
        AppCompatActivity activity = getActivity();
        o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) activity;
        StringBuilder sb7 = new StringBuilder("updateMenu: ");
        LinkedList linkedList = state.f419610o;
        sb7.append(linkedList.size());
        m2.j("MicroMsg.SelectLabelTopMenuUIC", sb7.toString(), null);
        int size2 = linkedList.size();
        xa xaVar = xa.GREEN;
        if (size2 > 0) {
            StringBuilder sb8 = new StringBuilder();
            sb8.append(getString(R.string.f46430vn));
            if (state.f419607i > 0) {
                sb6 = new StringBuilder("(");
                sb6.append(linkedList.size());
                sb6.append('/');
                size = state.f419607i;
            } else {
                sb6 = new StringBuilder("(");
                size = linkedList.size();
            }
            sb6.append(size);
            sb6.append(')');
            sb8.append(sb6.toString());
            mMActivity.updateOptionMenuText(1, sb8.toString());
            mMActivity.updateOptionMenuStyle(1, xaVar);
        } else {
            mMActivity.updateOptionMenuText(1, getString(R.string.f46430vn));
            mMActivity.updateOptionMenuStyle(1, xaVar);
        }
        if (linkedList.size() > state.f419608m) {
            mMActivity.enableOptionMenu(1, true);
        } else {
            mMActivity.enableOptionMenu(1, false);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        f stateCenter;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new b(this));
    }
}
