package q02;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ l f332050d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar) {
        super(1);
        this.f332050d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String string = this.f332050d.getContext().getString(R.string.cdd);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
