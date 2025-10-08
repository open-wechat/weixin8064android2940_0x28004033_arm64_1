package op3;

import android.view.View;
import com.tencent.mm.plugin.setting.ui.widget.FontSelectorView;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f321338d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str) {
        super(1);
        this.f321338d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FontSelectorView fontSelectorView = it instanceof FontSelectorView ? (FontSelectorView) it : null;
        if (fontSelectorView == null) {
            return "";
        }
        String str = String.format(this.f321338d, Arrays.copyOf(new Object[]{Integer.valueOf(fontSelectorView.getSliderIndex() + 1)}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        return str;
    }
}
