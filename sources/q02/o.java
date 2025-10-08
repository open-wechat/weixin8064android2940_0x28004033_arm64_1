package q02;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes.dex */
public final class o extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        ViewSetter viewSetterView = view(R.id.f39223fq, R.id.f39223fq);
        ViewType viewType = ViewType.Button;
        viewSetterView.type(viewType).desc(new m(this));
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.c88);
        configHelperRoot.view(R.id.qkz).desc(R.string.h_f);
        configHelperRoot.view(R.id.f41763ql0).desc(R.string.lyq);
        configHelperRoot.view(R.id.f41764ql1).desc(R.string.lyr);
        configHelperRoot.view(R.id.qkx).desc(R.string.h_g);
        configHelperRoot.view(R.id.qkw).desc(R.string.h_e);
        configHelperRoot.view(R.id.qky).desc(R.string.h_i);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.layout.c8b);
        configHelperRoot2.view(R.id.f42510kf1).desc(R.string.l_v).type(viewType).clickAs(R.id.f42509kf0).disableChildren();
        configHelperRoot2.view(R.id.d68).desc(R.string.h_f).type(viewType).clickAs(R.id.d67).disableChildren();
        configHelperRoot2.view(R.id.p0m).desc(R.string.l_r).type(viewType).clickAs(R.id.p0l).disableChildren();
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot3 = root(R.id.p5y);
        configHelperRoot3.view(R.id.f43739p60).desc(R.string.k9i).type(viewType);
        configHelperRoot3.view(R.id.f43743p64).desc(n.f332053d);
        ViewSetter viewSetterDesc = configHelperRoot3.view(R.id.f43742p63).desc(R.string.k9j);
        ViewType viewType2 = ViewType.TextView;
        viewSetterDesc.type(viewType2).clickAs(R.id.f43740p61).disableChildren();
        configHelperRoot3.view(R.id.p5y).desc(R.string.ha7).type(viewType2);
    }
}
