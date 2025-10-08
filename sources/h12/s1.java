package h12;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;

/* loaded from: classes.dex */
public final class s1 extends i12.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.b7r);
        configHelperRoot.view(R.id.fyv).disable();
        configHelperRoot.view(R.id.fxf).desc(R.string.f47214cm4).clickAs(R.id.fxe).disableChildren();
        configHelperRoot.view(R.id.fyk).desc(i1.f258001d);
        configHelperRoot.view(R.id.fyb).desc(R.string.eyt);
        configHelperRoot.view(R.id.t4a).desc(R.string.f39);
        configHelperRoot.view(R.id.r_2).desc(R.string.m1j);
        configHelperRoot.view(R.id.qnv).desc(R.string.jyv);
        configHelperRoot.view(R.id.mld).descFormat(R.string.dfp).valueByView(R.id.f41448g03);
        configHelperRoot.view(R.id.fxa).desc(new j1(this)).disableChildren();
        configHelperRoot.view(R.id.fyq).desc(R.id.fyr).disableChildren();
        configHelperRoot.view(R.id.fyh).desc(R.id.fyi).disableChildren();
        configHelperRoot.view(R.id.jdo).desc(R.id.jdq).disableChildren();
        configHelperRoot.view(R.id.fzt).desc(R.id.fzw).disableChildren();
        configHelperRoot.view(R.id.fzj).desc(R.id.fzk).disableChildren();
        configHelperRoot.view(R.id.f41281fe4).desc(new k1(this));
        configHelperRoot.view(R.id.ffe).desc(R.string.e0x);
        configHelperRoot.view(R.id.f42751l82).desc(new l1(this));
        root(R.id.l9n).view(R.id.l9n).desc(new m1(this));
        root(R.id.l_l).view(R.id.l_l).desc(new n1(this));
        root(R.id.l9r).view(R.id.l9r).desc(new o1(this));
        root(R.id.l8t).view(R.id.l8t).desc(new p1(this));
        root(R.id.lam).view(R.id.lam).desc(new q1(this));
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.id.k2x);
        configHelperRoot2.view(R.id.jqg).desc(R.string.ez_);
        configHelperRoot2.view(R.id.t4a).desc(R.string.f39);
        root(R.id.f41076eh1).view(R.id.f41076eh1).desc(new r1(this));
        focusFirst(R.id.backBtn);
        focusOrder().next(R.id.backBtn).next(R.id.fxf).next(R.id.fzn);
    }
}
