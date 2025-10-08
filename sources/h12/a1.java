package h12;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f257974d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(Context context) {
        super(1);
        this.f257974d = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        i12.a aVar = i12.b.f266201d;
        String string = this.f257974d.getString(R.string.doz, aVar.c(it, R.id.e6g).toString(), aVar.c(it, R.id.e6i), aVar.c(it, R.id.e6h), aVar.c(it, R.id.e6d), aVar.c(it, R.id.e6e), aVar.c(it, R.id.e6f));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
