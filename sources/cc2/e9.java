package cc2;

import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class e9 extends dc2.c {

    /* renamed from: h */
    public final String f22222h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e9(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22222h = "audience.more.morefunction.gifteffect";
    }

    public static final void t(p8 p8Var, MMSwitchBtn mMSwitchBtn, boolean z16) {
        String string = p8Var.f22521d.getString(R.string.dhq);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        MMActivity mMActivity = p8Var.f22521d;
        if (z16) {
            mMSwitchBtn.setContentDescription(mMActivity.getString(R.string.efy, string));
        } else {
            mMSwitchBtn.setContentDescription(mMActivity.getString(R.string.efx, string));
        }
    }

    @Override // dc2.e
    public String g() {
        return this.f22222h;
    }

    @Override // dc2.c, dc2.e
    public boolean l() {
        return true;
    }

    @Override // dc2.c
    public void q(p8 p8Var, com.tencent.mm.plugin.finder.view.w2 bottomSheet, Integer num) throws JSONException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) bottomSheet.f125216f.findViewById(R.id.nti);
        mMSwitchBtn.setCheck(!((zd2.v0) p8Var.c(zd2.v0.class)).f444170j5);
        c7.d(c7.f22139a, 4, 0, 2, 1, null, 16, null);
        t(p8Var, mMSwitchBtn, mMSwitchBtn.f197967x);
        mMSwitchBtn.setSwitchListener(new d9(p8Var, this, mMSwitchBtn));
    }

    @Override // dc2.c
    public Integer r() {
        return Integer.valueOf(R.id.grg);
    }
}
