package th3;

import android.view.View;
import com.tencent.mm.R;
import java.util.Arrays;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class k extends q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ l f364580d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar) {
        super(1);
        this.f364580d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        o.g(it, "it");
        String strR = is4.a.r(this.f364580d.getActivity(), R.string.g_);
        o.f(strR, "getString(...)");
        String str = String.format(strR, Arrays.copyOf(new Object[]{it.getTag(R.id.nl)}, 1));
        o.f(str, "format(...)");
        return str;
    }
}
