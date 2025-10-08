package h12;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f258043d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(Context context) {
        super(1);
        this.f258043d = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String string;
        CharSequence text;
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        TextView textView = it instanceof TextView ? (TextView) it : null;
        if (textView == null || (text = textView.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        Context context = this.f258043d;
        String string2 = context.getString(R.string.f47392d81);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        String string3 = context.getString(R.string.efz, wk5.i0.r(string, "**", string2, false));
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        return string3;
    }
}
