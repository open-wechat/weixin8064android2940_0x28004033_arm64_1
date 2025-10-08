package c35;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.AtUserSelectionStruct;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.e2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.xa;
import java.util.LinkedList;
import nt0.w1;
import rg0.j1;

/* loaded from: classes.dex */
public final class n extends ob3.a {

    /* renamed from: d */
    public int f19409d;

    /* renamed from: e */
    public int f19410e;

    /* renamed from: f */
    public int f19411f;

    /* renamed from: g */
    public int f19412g;

    /* renamed from: h */
    public String f19413h;

    /* renamed from: i */
    public String f19414i;

    /* renamed from: m */
    public e2 f19415m;

    /* renamed from: n */
    public int f19416n;

    /* renamed from: o */
    public boolean f19417o;

    /* renamed from: p */
    public final oh5.g f19418p;

    /* renamed from: q */
    public final oh5.g f19419q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f19413h = "";
        this.f19414i = "";
        this.f19418p = oh5.h.a(new j(this));
        this.f19419q = oh5.h.a(new i(this));
    }

    public final void I3(int i16) {
        AtUserSelectionStruct atUserSelectionStruct = new AtUserSelectionStruct();
        long j16 = 1;
        long j17 = !x8.K0(this.f19414i) ? 1L : 2L;
        e2 e2Var = this.f19415m;
        boolean z16 = false;
        if (!(e2Var != null && e2Var.R0(w1.s()))) {
            e2 e2Var2 = this.f19415m;
            if (e2Var2 != null && e2Var2.O0(w1.s())) {
                z16 = true;
            }
            j16 = z16 ? 2L : 3L;
        }
        atUserSelectionStruct.f52635e = j16;
        atUserSelectionStruct.f52637g = i16;
        atUserSelectionStruct.f52634d = atUserSelectionStruct.b("ChatName", this.f19413h, true);
        atUserSelectionStruct.f52636f = this.f19415m != null ? r12.field_memberCount : 0L;
        atUserSelectionStruct.f52639i = this.f19410e;
        atUserSelectionStruct.f52638h = this.f19409d;
        atUserSelectionStruct.f52640j = j17;
        atUserSelectionStruct.f52641k = this.f19411f;
        atUserSelectionStruct.f52642l = this.f19412g;
        atUserSelectionStruct.f52643m = this.f19416n;
        atUserSelectionStruct.k();
        atUserSelectionStruct.o();
    }

    public final void J3(x25.l0 state) {
        kotlin.jvm.internal.o.g(state, "state");
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) activity;
        StringBuilder sb6 = new StringBuilder("updateMenu: ");
        LinkedList linkedList = state.f419610o;
        sb6.append(linkedList.size());
        m2.j("MicroMsg.AtSomeOneTopMenuUIC", sb6.toString(), null);
        this.f19411f = linkedList.size();
        if (linkedList.contains(this.f19414i)) {
            this.f19412g = 1;
        }
        if (!state.e()) {
            this.f19417o = false;
            mMActivity.setBackBtnVisible(true);
            mMActivity.updateOptionMenuStyle(1, xa.TRANSPARENT);
            mMActivity.updateOptionMenuListener(1, new m(this), null);
            mMActivity.updateOptionMenuText(1, getString(R.string.wm));
            mMActivity.enableOptionMenu(1, true);
            return;
        }
        mMActivity.setBackBtnVisible(false);
        mMActivity.getController().y0(getResources().getString(R.string.sg), new k(this));
        mMActivity.updateOptionMenuStyle(1, xa.GREEN);
        mMActivity.updateOptionMenuListener(1, new l(this), null);
        if (linkedList.size() > 0) {
            mMActivity.updateOptionMenuText(1, getString(R.string.v5) + '(' + linkedList.size() + ')');
        } else {
            mMActivity.updateOptionMenuText(1, getString(R.string.v5));
        }
        if (linkedList.size() > state.f419608m) {
            mMActivity.enableOptionMenu(1, true);
            this.f19417o = false;
        } else {
            mMActivity.enableOptionMenu(1, false);
            this.f19417o = true;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public boolean onClickDialogSpaceOnHalfScreenMode() {
        I3(3);
        return this.f19417o;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        ft4.f stateCenter2;
        String stringExtra = getIntent().getStringExtra("msgQuoteName");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f19414i = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("chatroomName");
        this.f19413h = stringExtra2 != null ? stringExtra2 : "";
        this.f19416n = getIntent().getIntExtra("showSource", 0);
        this.f19415m = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().G0(this.f19413h);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null && (stateCenter2 = baseMvvmActivityC3.getStateCenter()) != null) {
            stateCenter2.r(getActivity(), new g(this, h0Var));
        }
        BaseMvvmActivity baseMvvmActivityC32 = C3();
        if (baseMvvmActivityC32 == null || (stateCenter = baseMvvmActivityC32.getStateCenter()) == null) {
            return;
        }
        stateCenter.l3(getActivity(), h.f19396d);
    }
}
