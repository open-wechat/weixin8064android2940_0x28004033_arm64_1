package h12;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ t f258029d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar) {
        super(1);
        this.f258029d = tVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String string = this.f258029d.getContext().getString(R.string.f9k, i12.b.f266201d.c(it, R.id.e7g));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
