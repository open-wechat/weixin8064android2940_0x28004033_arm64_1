package d35;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.xa;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class j0 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public String f207886d;

    /* renamed from: e, reason: collision with root package name */
    public String f207887e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.storage.e2 f207888f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f207889g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f207890h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f207886d = "";
        this.f207887e = "";
        this.f207890h = oh5.h.a(new g0(this));
    }

    public static final void I3(j0 j0Var, int i16) {
        ft4.f stateCenter;
        BaseMvvmActivity baseMvvmActivityC3 = j0Var.C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.v(new x25.r(i16));
    }

    public final hl.i1 J3() {
        return (hl.i1) ((oh5.n) this.f207890h).getValue();
    }

    public final void K3(x25.l0 state) {
        kotlin.jvm.internal.o.g(state, "state");
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) activity;
        StringBuilder sb6 = new StringBuilder("updateMenu: ");
        LinkedList linkedList = state.f419610o;
        sb6.append(linkedList.size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiSelectModeUIC", sb6.toString(), null);
        linkedList.size();
        linkedList.contains(this.f207887e);
        mMActivity.setBackBtnVisible(false);
        mMActivity.getController().y0(getResources().getString(R.string.f46319sg), new h0(this));
        mMActivity.updateOptionMenuStyle(1, xa.GREEN);
        mMActivity.updateOptionMenuListener(1, new i0(this), null);
        if (linkedList.size() > 0) {
            mMActivity.updateOptionMenuText(1, getString(R.string.f46412v5) + '(' + linkedList.size() + ')');
        } else {
            mMActivity.updateOptionMenuText(1, getString(R.string.f46412v5));
        }
        if (linkedList.size() > state.f419608m) {
            mMActivity.enableOptionMenu(1, true);
            this.f207889g = false;
        } else {
            mMActivity.enableOptionMenu(1, false);
            this.f207889g = true;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public boolean onClickDialogSpaceOnHalfScreenMode() {
        return this.f207889g;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        ft4.f stateCenter2;
        String stringExtra = getIntent().getStringExtra("msgQuoteName");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f207887e = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("chatroomName");
        this.f207886d = stringExtra2 != null ? stringExtra2 : "";
        this.f207888f = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(this.f207886d);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null && (stateCenter2 = baseMvvmActivityC3.getStateCenter()) != null) {
            stateCenter2.r(getActivity(), new e0(this, h0Var));
        }
        BaseMvvmActivity baseMvvmActivityC32 = C3();
        if (baseMvvmActivityC32 == null || (stateCenter = baseMvvmActivityC32.getStateCenter()) == null) {
            return;
        }
        stateCenter.l3(getActivity(), f0.f207857d);
    }
}
