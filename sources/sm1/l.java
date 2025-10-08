package sm1;

import android.view.View;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StringBuilder f357386d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(StringBuilder sb6) {
        super(1);
        this.f357386d = sb6;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View labelView = (View) obj;
        kotlin.jvm.internal.o.g(labelView, "labelView");
        if (labelView instanceof TextView) {
            TextView textView = (TextView) labelView;
            if (textView.isShown()) {
                this.f357386d.append(textView.getText());
            }
        }
        return oh5.f0.f319900a;
    }
}
