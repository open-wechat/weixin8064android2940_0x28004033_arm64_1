package fl3;

import com.tencent.mm.plugin.repairer.ui.demo.RepairerMvvmMainDBDemoUI;
import gl.e7;

/* loaded from: classes.dex */
public final class w3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMvvmMainDBDemoUI f231508d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3(RepairerMvvmMainDBDemoUI repairerMvvmMainDBDemoUI) {
        super(0);
        this.f231508d = repairerMvvmMainDBDemoUI;
    }

    @Override // di5.a
    public Object invoke() {
        e7.createTable(rg0.j1.u().f345459f);
        com.tencent.mm.sdk.platformtools.m2.j(this.f231508d.e, "create table done", null);
        return oh5.f0.f319900a;
    }
}
