package j52;

import com.tencent.mm.ui.widget.MMSwitchBtn;
import qb2.nc;

/* loaded from: classes.dex */
public final class j4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q4 f277060d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j4(q4 q4Var) {
        super(1);
        this.f277060d = q4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        q4 q4Var = this.f277060d;
        if (zBooleanValue) {
            nc.A = false;
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LIVE_RECENT_WATCH_SETTING_BOOLEAN_SYNC, Boolean.FALSE);
            MMSwitchBtn mMSwitchBtn = q4Var.f277190d;
            if (mMSwitchBtn == null) {
                kotlin.jvm.internal.o.o("switchBtn");
                throw null;
            }
            mMSwitchBtn.setCheck(false);
        } else {
            MMSwitchBtn mMSwitchBtn2 = q4Var.f277190d;
            if (mMSwitchBtn2 == null) {
                kotlin.jvm.internal.o.o("switchBtn");
                throw null;
            }
            mMSwitchBtn2.setCheck(true);
        }
        return oh5.f0.f319900a;
    }
}
