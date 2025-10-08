package dw4;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final p f216906d = new p();

    public p() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CharSequence text;
        String string;
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        TextView textView = (TextView) it.findViewById(R.id.bjp);
        return (textView == null || (text = textView.getText()) == null || (string = text.toString()) == null) ? "" : string;
    }
}
