package q73;

import android.view.View;
import com.tencent.mm.R;
import di5.l;
import java.util.Arrays;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class c extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f333581d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar) {
        super(1);
        this.f333581d = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        o.g(it, "it");
        Object parent = it.getParent();
        View view = parent instanceof View ? (View) parent : null;
        String str = String.format(this.f333581d.getString(R.string.f48396h13), Arrays.copyOf(new Object[]{String.valueOf(view != null ? view.getTag(R.id.nwv) : null)}, 1));
        o.f(str, "format(...)");
        return str;
    }
}
