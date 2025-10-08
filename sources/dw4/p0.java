package dw4;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.type.ViewType;

/* loaded from: classes.dex */
public final class p0 extends MMBaseAccessibilityConfig {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() throws Resources.NotFoundException {
        String string = getResources().getString(R.string.f46327so);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = getResources().getString(R.string.f45986ig);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        kotlin.jvm.internal.o.f(getResources().getString(R.string.f46530yg), "getString(...)");
        view(R.id.actionbar_up_indicator, R.id.actionbar_up_indicator).type(ViewType.Button).desc(new o0(string, string2));
    }
}
