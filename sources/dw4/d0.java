package dw4;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ j0 f216886d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(j0 j0Var) {
        super(1);
        this.f216886d = j0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        CharSequence text = ((TextView) ((ViewGroup) it).findViewById(R.id.boy)).getText();
        kotlin.jvm.internal.o.f(text, "getText(...)");
        List listB0 = wk5.n0.b0(text, new String[]{":"}, false, 0, 6, null);
        int size = listB0.size();
        j0 j0Var = this.f216886d;
        if (size != 2) {
            return j0Var.getString(R.string.k8l);
        }
        String str = String.format(j0Var.getString(R.string.k7p), Arrays.copyOf(new Object[]{listB0.get(0), listB0.get(1)}, 2));
        kotlin.jvm.internal.o.f(str, "format(...)");
        return str;
    }
}
