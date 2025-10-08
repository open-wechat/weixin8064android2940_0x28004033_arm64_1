package fl3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerMvvmDBDemoUI;

/* loaded from: classes.dex */
public final class y2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMvvmDBDemoUI f231529d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(RepairerMvvmDBDemoUI repairerMvvmDBDemoUI) {
        super(0);
        this.f231529d = repairerMvvmDBDemoUI;
    }

    @Override // di5.a
    public Object invoke() {
        return new MvvmList(new i(), new pb3.n0(), this.f231529d, null, null, 24, null);
    }
}
