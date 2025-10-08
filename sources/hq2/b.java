package hq2;

import android.view.View;
import android.widget.TextView;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class b extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ e f264338d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(e eVar) {
        super(1);
        this.f264338d = eVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16;
        View it = (View) obj;
        o.g(it, "it");
        e eVar = this.f264338d;
        String str = eVar.f264341d;
        boolean z17 = it instanceof TextView;
        TextView textView = z17 ? (TextView) it : null;
        if (o.b(str, String.valueOf(textView != null ? textView.getText() : null))) {
            z16 = false;
        } else {
            TextView textView2 = z17 ? (TextView) it : null;
            eVar.f264341d = String.valueOf(textView2 != null ? textView2.getText() : null);
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
