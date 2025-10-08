package am1;

import android.widget.TextView;

/* loaded from: classes.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final k f4370d = new k();

    public k() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        TextView textView = (TextView) obj;
        kotlin.jvm.internal.o.d(textView);
        String strT = ym5.l.t(textView.getText().toString(), 0, 1);
        return strT == null ? "" : strT;
    }
}
