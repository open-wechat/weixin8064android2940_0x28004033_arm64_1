package fl3;

import com.tencent.mm.plugin.mvvmlist.SingleItemConvertFactory;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerMvvmListDemoUI;
import java.util.List;

/* loaded from: classes.dex */
public final class l3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMvvmListDemoUI f231414d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(RepairerMvvmListDemoUI repairerMvvmListDemoUI) {
        super(0);
        this.f231414d = repairerMvvmListDemoUI;
    }

    @Override // di5.a
    public Object invoke() {
        RepairerMvvmListDemoUI repairerMvvmListDemoUI = this.f231414d;
        return new pb3.t0(new f((List) ((oh5.n) repairerMvvmListDemoUI.f).getValue()), repairerMvvmListDemoUI, new SingleItemConvertFactory(h.class), false);
    }
}
