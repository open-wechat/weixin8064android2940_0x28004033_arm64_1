package dw4;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f216922d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(b1 b1Var) {
        super(1);
        this.f216922d = b1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String string = this.f216922d.getContext().getString(R.string.gtp);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
