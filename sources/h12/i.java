package h12;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ l f257999d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar) {
        super(1);
        this.f257999d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String string = this.f257999d.getContext().getString(R.string.f8p, i12.b.f266201d.c(it, R.id.e7l));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
