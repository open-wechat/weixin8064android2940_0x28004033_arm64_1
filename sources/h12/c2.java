package h12;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class c2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ d2 f257983d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(d2 d2Var) {
        super(1);
        this.f257983d = d2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return this.f257983d.getContext().getString(R.string.cur) + i12.b.f266201d.b(it, R.id.e7i);
    }
}
