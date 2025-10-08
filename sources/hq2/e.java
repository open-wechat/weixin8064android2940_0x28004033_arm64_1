package hq2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.type.ViewType;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class e extends MMBaseAccessibilityConfig {

    /* renamed from: d, reason: collision with root package name */
    public String f264341d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f264341d = "";
    }

    @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
    public void initConfig() {
        root(R.layout.f44846aa3).view(R.id.g7w).type(ViewType.Button).desc(R.string.b9a);
        MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.layout.f44847aa4);
        configHelperRoot.view(R.id.g89).talkOn(new b(this));
        configHelperRoot.view(R.id.g88).talkOn(new c(this));
        root(R.layout.f44848aa5).view(R.id.dnt).talkOn(d.f264340d);
    }
}
