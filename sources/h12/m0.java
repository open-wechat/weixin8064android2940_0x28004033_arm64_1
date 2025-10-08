package h12;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f258012d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(Context context) {
        super(1);
        this.f258012d = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String string = this.f258012d.getString(R.string.f47741eg4, i12.b.f266201d.c(it, R.id.f40982e72));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
