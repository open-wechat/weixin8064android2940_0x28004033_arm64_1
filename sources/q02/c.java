package q02;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ l f332042d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(l lVar) {
        super(1);
        this.f332042d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String string = this.f332042d.getContext().getString(R.string.cdf);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
