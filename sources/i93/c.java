package i93;

import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.plugin.multitask.i1;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class c extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    public final String B3(int i16) {
        if (i16 == 1) {
            return getString(R.string.gvb);
        }
        if (i16 != 2) {
            if (i16 == 3) {
                return getString(R.string.gve);
            }
            if (i16 == 4) {
                return getString(R.string.gvc);
            }
            if (i16 == 5) {
                return getString(R.string.gvi);
            }
            if (i16 == 8) {
                return getString(R.string.gvg);
            }
            if (i16 != 22) {
                if (i16 == 30) {
                    return getString(R.string.o0a);
                }
                if (i16 != 25) {
                    if (i16 != 26) {
                        return "";
                    }
                }
            }
            return getString(R.string.gvh);
        }
        return getString(R.string.gvi);
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        root(R.layout.f45337c45).view(R.id.jxs).desc(((i1) n0.c(i1.class)).ga() ? R.string.f48411o13 : R.string.h3h);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.bxn);
        configHelperRoot.view(R.id.hhd).desc(new a(this));
        configHelperRoot.view(R.id.jvf).desc(new b(this));
    }
}
