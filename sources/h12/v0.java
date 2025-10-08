package h12;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f258034d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(Context context) {
        super(1);
        this.f258034d = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        i12.a aVar = i12.b.f266201d;
        String string = this.f258034d.getString(R.string.f47714ed1, aVar.c(it, R.id.e6w).toString(), aVar.c(it, R.id.e6u), aVar.c(it, R.id.e6x), aVar.c(it, R.id.e6v));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
