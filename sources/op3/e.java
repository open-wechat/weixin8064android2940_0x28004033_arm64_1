package op3;

import android.view.View;
import com.tencent.mm.plugin.setting.ui.widget.FontSelectorView;
import oh5.f0;

/* loaded from: classes.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final e f321340d = new e();

    public e() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FontSelectorView fontSelectorView = it instanceof FontSelectorView ? (FontSelectorView) it : null;
        if (fontSelectorView != null) {
            fontSelectorView.setSliderIndex(fontSelectorView.getSliderIndex() + 1);
            fontSelectorView.requestLayout();
            it.announceForAccessibility(String.valueOf(fontSelectorView.getSliderIndex() + 1));
        }
        return f0.f319900a;
    }
}
