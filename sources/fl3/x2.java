package fl3;

import c75.r;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerMvvmDBDemoUI;
import fl3.c;

/* loaded from: classes4.dex */
public final class x2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMvvmDBDemoUI f231515d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(RepairerMvvmDBDemoUI repairerMvvmDBDemoUI) {
        super(0);
        this.f231515d = repairerMvvmDBDemoUI;
    }

    @Override // di5.a
    public Object invoke() {
        return new pb3.t0((MvvmList) ((oh5.n) this.f231515d.g).getValue(), new c75.s() { // from class: com.tencent.mm.plugin.repairer.ui.demo.RepairerMvvmDBDemoUI$buildItemConvertFactory$1
            @Override // c75.s
            public r getItemConvert(int type) {
                return new c();
            }
        }, false, 4, null);
    }
}
