package fl3;

import com.tencent.mm.plugin.mvvmlist.MapItemConvertFactory;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerMvvmListDemoUI;
import java.util.List;

/* loaded from: classes.dex */
public final class n3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMvvmListDemoUI f231440d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(RepairerMvvmListDemoUI repairerMvvmListDemoUI) {
        super(0);
        this.f231440d = repairerMvvmListDemoUI;
    }

    @Override // di5.a
    public Object invoke() {
        RepairerMvvmListDemoUI repairerMvvmListDemoUI = this.f231440d;
        return new pb3.t0(new qb3.i(((List) ((oh5.n) repairerMvvmListDemoUI.f).getValue()).size(), new m3(repairerMvvmListDemoUI)), repairerMvvmListDemoUI, new MapItemConvertFactory(ph5.b1.d(new oh5.l(0, h.class)), h.class), false);
    }
}
