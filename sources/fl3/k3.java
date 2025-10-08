package fl3;

import com.tencent.mm.plugin.repairer.ui.demo.RepairerMvvmDBDemoUI;

/* loaded from: classes.dex */
public final class k3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMvvmDBDemoUI f231405d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(RepairerMvvmDBDemoUI repairerMvvmDBDemoUI) {
        super(0);
        this.f231405d = repairerMvvmDBDemoUI;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = RepairerMvvmDBDemoUI.m;
        return new hl.q1(this.f231405d.getContentView());
    }
}
