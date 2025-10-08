package h12;

import android.view.View;
import android.widget.EditText;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final n0 f258015d = new n0();

    public n0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        kotlin.jvm.internal.o.g(view, "view");
        String string = view.getContext().getString(R.string.e59, ((EditText) view.findViewById(R.id.icr)).getText());
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
