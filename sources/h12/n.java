package h12;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ t f258014d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(t tVar) {
        super(1);
        this.f258014d = tVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        i12.a aVar = i12.b.f266201d;
        String string = this.f258014d.getContext().getString(R.string.cpp, aVar.c(it, R.id.e79), aVar.c(it, R.id.e5n), aVar.c(it, R.id.e5l), Integer.valueOf(aVar.b(it, R.id.e61)));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
