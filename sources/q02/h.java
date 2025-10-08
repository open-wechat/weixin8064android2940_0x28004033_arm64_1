package q02;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ l f332047d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(l lVar) {
        super(1);
        this.f332047d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String string = this.f332047d.getContext().getString(R.string.cd1);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
