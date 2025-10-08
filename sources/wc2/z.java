package wc2;

import com.tencent.mm.ui.widget.MMSwitchBtn;
import oh5.f0;

/* loaded from: classes.dex */
public final class z extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ e0 f390532d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(e0 e0Var) {
        super(1);
        this.f390532d = e0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            e0 e0Var = this.f390532d;
            MMSwitchBtn mMSwitchBtn = e0Var.f390468g;
            if (mMSwitchBtn == null) {
                kotlin.jvm.internal.o.o("switchBtn");
                throw null;
            }
            mMSwitchBtn.setCheck(false);
            e0.a(e0Var, false);
        }
        return f0.f319900a;
    }
}
