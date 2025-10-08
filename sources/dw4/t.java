package dw4;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ u f216913d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar) {
        super(1);
        this.f216913d = uVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        CharSequence text = ((TextView) ((ViewGroup) it).findViewById(R.id.boy)).getText();
        kotlin.jvm.internal.o.f(text, "getText(...)");
        List listB0 = wk5.n0.b0(text, new String[]{":"}, false, 0, 6, null);
        int size = listB0.size();
        u uVar = this.f216913d;
        if (size != 2) {
            return uVar.getString(R.string.k8l);
        }
        String str = String.format(uVar.getString(R.string.k7p), Arrays.copyOf(new Object[]{listB0.get(0), listB0.get(1)}, 2));
        kotlin.jvm.internal.o.f(str, "format(...)");
        return str;
    }
}
