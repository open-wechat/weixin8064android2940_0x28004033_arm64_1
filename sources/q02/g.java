package q02;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ l f332046d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(l lVar) {
        super(1);
        this.f332046d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        l lVar = this.f332046d;
        if (lVar.f332051d) {
            String string = lVar.getContext().getString(R.string.cd2);
            kotlin.jvm.internal.o.d(string);
            return string;
        }
        String string2 = lVar.getContext().getString(R.string.cd_);
        kotlin.jvm.internal.o.d(string2);
        return string2;
    }
}
