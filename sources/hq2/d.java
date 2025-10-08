package hq2;

import android.view.View;
import android.widget.TextView;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class d extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final d f264340d = new d();

    public d() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        o.g(it, "it");
        TextView textView = it instanceof TextView ? (TextView) it : null;
        return Boolean.valueOf(!(String.valueOf(textView != null ? textView.getText() : null).length() == 0));
    }
}
