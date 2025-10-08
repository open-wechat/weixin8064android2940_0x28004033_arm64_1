package dw4;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes.dex */
public final class u extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        root(R.layout.f44662wx).view(R.id.lgx).descFormat(R.string.gzc).valueByView(R.id.bjp).valueByKey("quote_img");
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.f44633w0);
        configHelperRoot.view(R.id.bkg).desc(R.id.o_k);
        configHelperRoot.view(R.id.i1b).desc(R.string.a6x);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.layout.f44643wc);
        configHelperRoot2.view(R.id.a3q).disable();
        configHelperRoot2.view(R.id.a3r).disable();
        configHelperRoot2.view(R.id.bkg).disable();
        configHelperRoot2.view(R.id.a3t).desc(R.string.b4f);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot3 = root(R.layout.f44593ur);
        configHelperRoot3.view(R.id.a3q).disable();
        configHelperRoot3.view(R.id.a3r).disable();
        configHelperRoot3.view(R.id.bkg).disable();
        configHelperRoot3.view(R.id.a3t).desc(R.string.b4f);
        root(R.layout.e8u).view(R.id.lgy).desc(p.f216906d);
        root(R.layout.f44005ba).view(R.id.obq).desc(new q(this)).disable(r.f216909d);
        root(R.layout.f44680xd).view(R.id.bkg).desc(new s(this));
        root(R.layout.f44627vu).view(R.id.bkg).desc(new t(this));
        root(R.layout.f44598ux).view(R.id.bkg).descFormat(R.string.cvp).valueByView(R.id.bnp);
        root(R.layout.f44647wh).view(R.id.bkg).descFormat(R.string.cvp).valueByView(R.id.bnp);
        root(R.layout.f44671e02).view(R.id.bkg).desc(R.id.bjy);
        root(R.layout.dzp).view(R.id.bkg).desc(R.id.bjy);
        root(R.layout.f44495s3).view(R.id.b1n).type(ViewType.Button).desc(R.string.b9a);
        root(R.id.f40345bn1).view(R.id.bkf).clickAs(R.id.bpa);
        root(R.layout.f44685xi).view(R.id.bru).desc(o.f216903d);
    }
}
