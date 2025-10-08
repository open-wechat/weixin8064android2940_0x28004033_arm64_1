package gl3;

import android.view.View;
import com.tencent.mm.R;
import di5.l;
import java.util.Arrays;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class e extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final e f254269d = new e();

    public e() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        o.g(it, "it");
        Object parent = it.getParent();
        View view = parent instanceof View ? (View) parent : null;
        String str = String.format("\u8fd9\u662f%s\u7684\u5934\u50cf", Arrays.copyOf(new Object[]{String.valueOf(view != null ? view.getTag(R.id.nwn) : null)}, 1));
        o.f(str, "format(...)");
        return str;
    }
}
