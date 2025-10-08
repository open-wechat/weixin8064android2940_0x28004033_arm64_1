package fl3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerMvvmDBDemoUI;

/* loaded from: classes4.dex */
public final class a3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMvvmDBDemoUI f231316d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(RepairerMvvmDBDemoUI repairerMvvmDBDemoUI) {
        super(1);
        this.f231316d = repairerMvvmDBDemoUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o oVar;
        kt4.c event = (kt4.c) obj;
        kotlin.jvm.internal.o.g(event, "event");
        kt4.b bVar = kt4.b.f294020c;
        kt4.b bVar2 = event.f294025a;
        boolean zB = kotlin.jvm.internal.o.b(bVar2, bVar);
        RepairerMvvmDBDemoUI repairerMvvmDBDemoUI = this.f231316d;
        if (zB) {
            o oVar2 = (o) event.f294028d;
            if (oVar2 != null) {
                MvvmList.p((MvvmList) ((oh5.n) repairerMvvmDBDemoUI.g).getValue(), new j(oVar2), false, 2, null);
            }
        } else if (kotlin.jvm.internal.o.b(bVar2, kt4.b.f294021d)) {
            o oVar3 = (o) event.f294028d;
            if (oVar3 != null) {
                MvvmList.z((MvvmList) ((oh5.n) repairerMvvmDBDemoUI.g).getValue(), new j(oVar3), false, 2, null);
            }
        } else if (kotlin.jvm.internal.o.b(bVar2, kt4.b.f294022e) && (oVar = (o) event.f294028d) != null) {
            ((MvvmList) ((oh5.n) repairerMvvmDBDemoUI.g).getValue()).t(new j(oVar));
        }
        return oh5.f0.f319900a;
    }
}
