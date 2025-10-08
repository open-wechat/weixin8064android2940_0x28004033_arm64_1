package h12;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f257982d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(Context context) {
        super(1);
        this.f257982d = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String string = this.f257982d.getString(R.string.f47446dh0, i12.b.f266201d.c(it, R.id.e6a));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
