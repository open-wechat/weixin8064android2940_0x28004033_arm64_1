package h12;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.lk;

/* loaded from: classes.dex */
public class b1 extends i12.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        Context context = a3.f181960a;
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.id.ig1);
        ViewSetter viewSetterDesc = configHelperRoot.view(R.id.ifw).desc(R.string.egk);
        ViewType viewType = ViewType.TextView;
        viewSetterDesc.type(viewType).disExpand();
        configHelperRoot.view(R.id.ify).disExpand().desc(new t0(context));
        root(R.id.fbf).view(R.id.fbf).disableChildren().desc(R.string.dx7);
        root(R.id.ih2).view(R.id.ih2).disableChildren().clickAs(R.id.igy).desc(R.string.d_e);
        root(R.id.ihj).view(R.id.ihj).disableChildren().clickAs(R.id.ihi).desc(R.string.dwf);
        root(R.id.i95).view(R.id.i92).desc(new w0(context)).disableChildren().disExpand();
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.id.eva);
        configHelperRoot2.view(R.id.i8m).desc(new x0(context, this));
        configHelperRoot2.view(R.id.ev_).disable().disExpand();
        configHelperRoot2.view(R.id.i8o).valueByView(R.id.i8p).disableChildren();
        configHelperRoot2.view(R.id.b1u).desc(new y0(context));
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot3 = root(R.id.ibe);
        configHelperRoot3.view(R.id.f9p).desc(R.string.d_d);
        configHelperRoot3.view(R.id.f9n).desc(R.string.dts);
        configHelperRoot3.view(R.id.f6k).desc(new z0(context));
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot4 = root(R.id.f85);
        configHelperRoot4.view(R.id.f84).desc(R.string.dpy);
        configHelperRoot4.view(R.id.cjn).disable();
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot5 = root(R.id.f86);
        configHelperRoot5.view(R.id.bys).desc(R.string.d_d).type(viewType);
        configHelperRoot5.view(R.id.a6b).disExpand();
        configHelperRoot5.view(R.id.b6y).desc(new a1(context));
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot6 = root(R.id.flv);
        configHelperRoot6.view(R.id.flf).desc(R.string.d_d);
        configHelperRoot6.view(R.id.flm).expand(12, 12, 12, 12);
        configHelperRoot6.view(R.id.flw).expand(12, 12, 12, 12);
        configHelperRoot6.view(R.id.flr).expand(12, 12, 12, 12);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot7 = root(R.id.fll);
        configHelperRoot7.view(R.id.fll).desc(new u0(context));
        configHelperRoot7.view(R.id.l6m).disable();
        configHelperRoot7.view(R.id.l6c).disExpand();
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot8 = root(R.layout.dau);
        int iA = lk.a(context, 8);
        configHelperRoot8.view(R.id.bys).desc(R.string.d_d).type(viewType).expand(iA, iA, iA, iA);
        configHelperRoot8.view(R.id.bzl).desc(R.string.d_d).type(viewType);
        configHelperRoot8.view(R.id.fm5).desc(new v0(context));
        configHelperRoot8.view(R.id.l6m).disable();
        root(R.layout.by0).view(R.id.h62).disable();
        root(R.id.i95).view(R.id.evl).disable();
        root(R.id.f8v).view(R.id.iy7).desc(R.string.dsl);
        root(R.id.fqe).view(R.id.iap).disable();
    }
}
