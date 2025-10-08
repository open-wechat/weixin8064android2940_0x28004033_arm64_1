package j52;

import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes.dex */
public final class s4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ d5 f277227d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4(d5 d5Var) {
        super(1);
        this.f277227d = d5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            d5 d5Var = this.f277227d;
            d5.B3(d5Var, false);
            MMSwitchBtn mMSwitchBtn = d5Var.f276961d;
            if (mMSwitchBtn == null) {
                kotlin.jvm.internal.o.o("switchBtn");
                throw null;
            }
            mMSwitchBtn.setCheck(false);
        }
        return oh5.f0.f319900a;
    }
}
