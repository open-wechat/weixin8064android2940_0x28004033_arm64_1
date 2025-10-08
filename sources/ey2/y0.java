package ey2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes.dex */
public class y0 extends MMBaseAccessibilityConfig {
    public y0(AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        ViewSetter viewSetterDesc = root(R.layout.bjr).view(R.id.h4e).desc(R.id.h4e);
        ViewType viewType = ViewType.Button;
        viewSetterDesc.type(viewType);
        root(R.id.f41736h44).view(R.id.h2q).desc(new w0(this)).type(viewType);
        root(R.id.h4k).view(R.id.f41737h45).desc(R.id.h46).type(viewType);
    }
}
