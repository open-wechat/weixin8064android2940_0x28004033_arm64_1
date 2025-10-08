package wf2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class b extends i12.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        Context context = a3.f181960a;
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.id.k6a);
        configHelperRoot.view(R.id.k69).desc(new a(context));
        configHelperRoot.view(R.id.e_e).desc(R.string.f47214cm4);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.layout.c76);
        configHelperRoot2.view(R.id.mcb).desc(R.string.efr).disableChildren();
        configHelperRoot2.view(R.id.k6a).disable();
    }
}
