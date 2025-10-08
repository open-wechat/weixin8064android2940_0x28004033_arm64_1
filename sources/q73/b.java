package q73;

import android.view.View;
import com.tencent.mm.R;
import di5.l;
import java.util.Arrays;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class b extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ d f333580d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar) {
        super(1);
        this.f333580d = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        o.g(it, "it");
        Object parent = it.getParent();
        View view = parent instanceof View ? (View) parent : null;
        String str = String.format(this.f333580d.getString(R.string.h12), Arrays.copyOf(new Object[]{String.valueOf(view != null ? view.getTag(R.id.nwv) : null)}, 1));
        o.f(str, "format(...)");
        return str;
    }
}
