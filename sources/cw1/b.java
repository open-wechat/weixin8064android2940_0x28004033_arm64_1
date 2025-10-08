package cw1;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class b extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        ViewSetter viewSetterDesc = view(R.id.dj7, R.id.dj7).desc(R.string.a6x);
        ViewType viewType = ViewType.Button;
        viewSetterDesc.type(viewType);
        view(R.id.f40835dj2, R.id.f40835dj2).desc(R.string.c57).type(viewType);
    }
}
