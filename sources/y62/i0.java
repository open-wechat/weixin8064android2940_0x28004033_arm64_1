package y62;

import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes3.dex */
public final class i0 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ k0 f430870d;

    public i0(k0 k0Var) {
        this.f430870d = k0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        MMSwitchBtn mMSwitchBtn = this.f430870d.f431067p;
        if (mMSwitchBtn == null) {
            return;
        }
        kotlin.jvm.internal.o.d(bool);
        mMSwitchBtn.setCheck(bool.booleanValue());
    }
}
