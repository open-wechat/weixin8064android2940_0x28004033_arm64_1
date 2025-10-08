package fl3;

import com.tencent.mm.plugin.repairer.ui.demo.RepairerMvvmDBDemoUI;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r7;

/* loaded from: classes4.dex */
public final class d3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMvvmDBDemoUI f231339d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(RepairerMvvmDBDemoUI repairerMvvmDBDemoUI) {
        super(0);
        this.f231339d = repairerMvvmDBDemoUI;
    }

    @Override // di5.a
    public Object invoke() {
        r7 r7Var = q7.f199827a;
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(vj0.b.i0("dbdemo"), "demo.db");
        ug0.i iVar = ug0.k.f372754h;
        d dVar = (d) iVar.a(d.class);
        String strO = r6Var.o();
        kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
        dVar.B3(strO);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RepairerMvvmDBDemoUI", "create db done", null);
        k kVar = (k) ((d) iVar.a(d.class)).C3(k.class);
        RepairerMvvmDBDemoUI repairerMvvmDBDemoUI = this.f231339d;
        kVar.D3(repairerMvvmDBDemoUI, new b3(repairerMvvmDBDemoUI));
        ah0.v.V(new c3(repairerMvvmDBDemoUI));
        return oh5.f0.f319900a;
    }
}
