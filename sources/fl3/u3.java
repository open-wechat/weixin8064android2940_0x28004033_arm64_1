package fl3;

import com.tencent.mm.plugin.repairer.ui.demo.RepairerMvvmListDemoUI;

/* loaded from: classes10.dex */
public final class u3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMvvmListDemoUI f231492d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(RepairerMvvmListDemoUI repairerMvvmListDemoUI) {
        super(0);
        this.f231492d = repairerMvvmListDemoUI;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = RepairerMvvmListDemoUI.m;
        return new hl.r1(this.f231492d.getContentView());
    }
}
