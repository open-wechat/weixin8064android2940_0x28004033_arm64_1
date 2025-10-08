package h12;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;

/* loaded from: classes.dex */
public final class x1 extends i12.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        root(R.id.g1v).view(R.id.bzh).desc(R.string.cnu);
        root(R.id.g1v).view(R.id.g1v).desc(new v1(this));
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.id.f42355js1);
        configHelperRoot.view(R.id.f42355js1).desc(R.string.f8e);
        configHelperRoot.view(R.id.jqm).desc(R.string.eor);
        root(R.id.fsw).view(R.id.fsw).desc(new w1(this)).disableChildren();
        focusFirst(R.id.f42355js1);
        focusOrder().next(R.id.f42355js1).next(R.id.jqm).next(R.id.h0r).next(R.id.f43376ns4);
    }
}
