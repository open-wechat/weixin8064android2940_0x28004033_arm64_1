package ip0;

import android.view.View;
import android.widget.TextView;
import java.util.Arrays;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final b f271790a;

    /* renamed from: b, reason: collision with root package name */
    public final View f271791b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f271792c;

    /* renamed from: d, reason: collision with root package name */
    public float f271793d;

    public a(b type, float f16, View rootView, TextView valueTv) {
        o.g(type, "type");
        o.g(rootView, "rootView");
        o.g(valueTv, "valueTv");
        this.f271790a = type;
        this.f271791b = rootView;
        this.f271792c = valueTv;
        this.f271793d = f16;
        a(f16);
    }

    public final void a(float f16) {
        this.f271793d = f16;
        if (Math.abs(f16) <= 0.01d) {
            this.f271793d = 0.0f;
        }
        int iCompare = Float.compare(this.f271793d, 0);
        TextView textView = this.f271792c;
        if (iCompare == 0) {
            textView.setText("");
            return;
        }
        String str = String.format("%+d", Arrays.copyOf(new Object[]{Integer.valueOf((int) (this.f271793d * 100))}, 1));
        o.f(str, "format(...)");
        textView.setText(str);
    }
}
