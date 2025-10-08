package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.e2;
import com.tencent.mm.storage.f2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.xa;
import java.util.LinkedList;
import rg0.j1;

/* loaded from: classes.dex */
public final class n0 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public String f196166d;

    /* renamed from: e, reason: collision with root package name */
    public String f196167e;

    /* renamed from: f, reason: collision with root package name */
    public e2 f196168f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f196169g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f196170h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f196166d = "";
        this.f196167e = "";
        this.f196170h = oh5.h.a(new j0(this));
    }

    public final void I3(x25.l0 state) {
        kotlin.jvm.internal.o.g(state, "state");
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) activity;
        StringBuilder sb6 = new StringBuilder("updateMenu: ");
        LinkedList linkedList = state.f419610o;
        sb6.append(linkedList.size());
        m2.j("MicroMsg.TopMenuUIC", sb6.toString(), null);
        linkedList.size();
        linkedList.contains(this.f196167e);
        if (!state.e()) {
            this.f196169g = false;
            mMActivity.setBackBtnVisible(true);
            mMActivity.updateOptionMenuStyle(1, xa.TRANSPARENT);
            mMActivity.updateOptionMenuListener(1, new m0(this), null);
            mMActivity.updateOptionMenuText(1, getString(R.string.f46464wm));
            mMActivity.enableOptionMenu(1, true);
            return;
        }
        mMActivity.setBackBtnVisible(false);
        mMActivity.getController().y0(getResources().getString(R.string.f46319sg), new k0(this));
        mMActivity.updateOptionMenuStyle(1, xa.GREEN);
        mMActivity.updateOptionMenuListener(1, new l0(this), null);
        if (linkedList.size() > 0) {
            mMActivity.updateOptionMenuText(1, getString(R.string.f46412v5) + '(' + linkedList.size() + ')');
        } else {
            mMActivity.updateOptionMenuText(1, getString(R.string.f46412v5));
        }
        if (linkedList.size() > state.f419608m) {
            mMActivity.enableOptionMenu(1, true);
            this.f196169g = false;
        } else {
            mMActivity.enableOptionMenu(1, false);
            this.f196169g = true;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public boolean onClickDialogSpaceOnHalfScreenMode() {
        return this.f196169g;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        ft4.f stateCenter2;
        f2 f2VarA;
        String stringExtra = getIntent().getStringExtra("msgQuoteName");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f196167e = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("chatroomName");
        this.f196166d = stringExtra2 != null ? stringExtra2 : "";
        ao1.f fVar = (ao1.f) j1.s(ao1.f.class);
        this.f196168f = (fVar == null || (f2VarA = ((zn1.a) fVar).a()) == null) ? null : f2VarA.G0(this.f196166d);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null && (stateCenter2 = baseMvvmActivityC3.getStateCenter()) != null) {
            stateCenter2.r(getActivity(), new h0(this, h0Var));
        }
        BaseMvvmActivity baseMvvmActivityC32 = C3();
        if (baseMvvmActivityC32 == null || (stateCenter = baseMvvmActivityC32.getStateCenter()) == null) {
            return;
        }
        stateCenter.l3(getActivity(), i0.f196156d);
    }
}
