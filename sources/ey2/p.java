package ey2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes.dex */
public class p extends MMBaseAccessibilityConfig {
    public p(AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        ViewSetter viewSetterDesc = root(R.id.f41730h34).view(R.id.h38).desc(new p$$a());
        ViewType viewType = ViewType.Button;
        viewSetterDesc.type(viewType);
        root(R.layout.bjn).view(R.id.h2l).desc(new q(this)).type(viewType);
        root(R.layout.bjl).view(R.id.h2u).desc(R.string.fwl).type(viewType);
    }
}
