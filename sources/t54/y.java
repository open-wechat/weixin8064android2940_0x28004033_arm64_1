package t54;

import android.content.Context;
import android.widget.TextView;
import bv4.n0;

/* loaded from: classes9.dex */
public final class y extends r {

    /* renamed from: d, reason: collision with root package name */
    public final s44.c f361666d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(String userName, TextView iconTV, s44.c iconScene) {
        super(iconTV, userName, null, 4, null);
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(iconTV, "iconTV");
        kotlin.jvm.internal.o.g(iconScene, "iconScene");
        this.f361666d = iconScene;
        b();
    }

    @Override // t54.r
    public void b() {
        Object obj = a().get();
        TextView textView = obj instanceof TextView ? (TextView) obj : null;
        if (textView == null) {
            return;
        }
        CharSequence charSequenceN = p64.i.a().N(textView, this.f361650a, textView.getText(), (int) textView.getTextSize(), s44.d.OUTLINED, this.f361666d);
        if (charSequenceN == null || kotlin.jvm.internal.o.b(textView.getText(), charSequenceN)) {
            return;
        }
        x90.x xVar = (x90.x) n0.c(x90.x.class);
        Context context = textView.getContext();
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.n(context, charSequenceN, textSize));
    }
}
