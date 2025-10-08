package dw4;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;
import com.tencent.mm.plugin.multitask.p1;

/* loaded from: classes.dex */
public final class j0 extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.c2h);
        configHelperRoot.view(R.id.gxv).desc(R.string.f48377gz1);
        configHelperRoot.view(R.id.a_4).disable();
        ViewSetter viewSetterDesc = root(R.layout.f44010bf).view(R.id.jga).desc(R.string.h2e);
        ViewType viewType = ViewType.Button;
        viewSetterDesc.type(viewType);
        root(R.layout.e1h).view(R.id.f40573cj0).desc(new g0(this));
        root(R.id.huj).view(R.id.nvt).checkOn(h0.f216894d, i0.f216896d);
        root(R.id.j99).view(R.id.bp9).disable();
        root(R.id.j99).focusOrder();
        root(R.id.f39176ei).view(R.id.actionbar_up_indicator_btn).desc(((p1) ((com.tencent.mm.plugin.multitask.l0) bv4.n0.c(com.tencent.mm.plugin.multitask.l0.class))).da() ? R.string.f48391o11 : R.string.h0x);
        root(R.layout.f44693xq).view(R.id.bkd).descFormat(R.string.f46818b02).valueByView(R.id.f39438ll);
        root(R.layout.f44692xp).view(R.id.bhg).descFormat(R.string.f45793co).valueByView(R.id.f39438ll);
        root(R.layout.brn).view(R.id.ifk).type(viewType).desc(R.string.fe7);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.layout.brp);
        configHelperRoot2.view(R.id.ifg).descFormat(R.string.gfv).valueByView(R.id.ifm).valueByView(R.id.ife);
        configHelperRoot2.view(R.id.ifh).type(viewType).desc(R.string.b9a);
        root(R.layout.f44495s3).view(R.id.b1n).type(viewType).desc(R.string.b9a);
        root(R.layout.cxq).view(R.id.f40186b02).type(viewType).desc(R.string.fe7);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot3 = root(R.layout.f44701xz);
        configHelperRoot3.view(R.id.mgy).descFormat(R.string.ied).valueByView(R.id.bqk);
        configHelperRoot3.view(R.id.bqj).type(viewType).desc(R.string.b5w);
        configHelperRoot3.view(R.id.bqi).type(viewType).desc(R.string.b9a);
        root(R.layout.f44662wx).view(R.id.lgx).descFormat(R.string.gzc).valueByView(R.id.bjp).valueByKey("quote_img");
        root(R.layout.f44612vc).view(R.id.lgx).descFormat(R.string.gzc).valueByView(R.id.bjp).valueByKey("quote_img");
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot4 = root(R.layout.f44633w0);
        configHelperRoot4.view(R.id.bkg).desc(R.id.o_k);
        configHelperRoot4.view(R.id.i1b).desc(R.string.a6x);
        root(R.layout.f44005ba).view(R.id.obq).disableChildren().desc(new b0(this));
        root(R.layout.e8u).view(R.id.lgy).desc(c0.f216883d);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot5 = root(R.layout.f44643wc);
        configHelperRoot5.view(R.id.a3q).disable();
        configHelperRoot5.view(R.id.a3r).disable();
        configHelperRoot5.view(R.id.bkg).disable();
        configHelperRoot5.view(R.id.a3t).desc(R.string.b4f);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot6 = root(R.layout.f44593ur);
        configHelperRoot6.view(R.id.a3q).disable();
        configHelperRoot6.view(R.id.a3r).disable();
        configHelperRoot6.view(R.id.bkg).disable();
        configHelperRoot6.view(R.id.a3t).desc(R.string.b4f);
        root(R.layout.f44680xd).view(R.id.bkg).desc(new d0(this));
        root(R.layout.f44627vu).view(R.id.bkg).desc(new e0(this));
        root(R.layout.f44598ux).view(R.id.bkg).descFormat(R.string.cvp).valueByView(R.id.bnp);
        root(R.layout.f44647wh).view(R.id.bkg).descFormat(R.string.cvp).valueByView(R.id.bnp);
        root(R.layout.f44671e02).view(R.id.bkg).desc(R.id.bjy);
        root(R.layout.dzp).view(R.id.bkg).desc(R.id.bjy);
        root(R.id.f40345bn1).view(R.id.bkf).clickAs(R.id.bpa);
        root(R.layout.f44685xi).view(R.id.bru).desc(f0.f216890d);
    }
}
