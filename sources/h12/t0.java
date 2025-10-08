package h12;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f258030d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(Context context) {
        super(1);
        this.f258030d = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        TextView textView = it instanceof TextView ? (TextView) it : null;
        CharSequence text = textView != null ? textView.getText() : null;
        String str = "";
        if (text == null) {
            text = "";
        }
        int iB = i12.b.f266201d.b(it, R.id.f40976e62);
        Context context = this.f258030d;
        if (iB == 1) {
            str = "," + context.getString(R.string.clw);
        } else if (iB == 2) {
            str = "," + context.getString(R.string.clt);
        }
        if (!(str.length() > 0)) {
            return text.toString();
        }
        return ((Object) text) + str;
    }
}
