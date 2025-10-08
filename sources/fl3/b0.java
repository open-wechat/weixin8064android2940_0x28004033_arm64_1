package fl3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerActivityEcsTestConfigUI;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerActivityEcsTestConfigUI f231321d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(RepairerActivityEcsTestConfigUI repairerActivityEcsTestConfigUI) {
        super(0);
        this.f231321d = repairerActivityEcsTestConfigUI;
    }

    @Override // di5.a
    public Object invoke() {
        gf5.x5 x5Var = new gf5.x5();
        LinkedList linkedList = new LinkedList();
        linkedList.add("wxa");
        x5Var.f246012h = linkedList;
        boolean[] zArr = x5Var.f246018q;
        zArr[5] = true;
        gf5.u5 u5Var = new gf5.u5();
        u5Var.f244891d = "wxca8d4b8e8feedc2a";
        boolean[] zArr2 = u5Var.f244904t;
        zArr2[1] = true;
        u5Var.f244893f = "subpackages/testenv/pages/testJsApi/index.html";
        zArr2[3] = true;
        u5Var.f244896i = 2;
        zArr2[6] = true;
        x5Var.f246009e = u5Var;
        zArr[2] = true;
        bv4.m mVarC = bv4.n0.c(np.m.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        AppCompatActivity context = this.f231321d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        np.m.Zg((np.m) mVarC, new np.a(context), x5Var, null, 4, null);
        return oh5.f0.f319900a;
    }
}
