package h12;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ l f258003d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar) {
        super(1);
        this.f258003d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String string;
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        i12.a aVar = i12.b.f266201d;
        CharSequence charSequenceC = aVar.c(it, R.id.e79);
        CharSequence charSequenceC2 = aVar.c(it, R.id.e61);
        CharSequence charSequenceC3 = aVar.c(it, R.id.e5o);
        int iB = aVar.b(it, R.id.e5i);
        int iB2 = aVar.b(it, R.id.e73);
        Object tag = it.getTag(R.id.e5v);
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        f fVar = f.f257991a;
        l lVar = this.f258003d;
        CharSequence charSequenceB = fVar.b(lVar.getContext(), iB);
        CharSequence charSequenceE = fVar.e(lVar.getContext(), iB2);
        if (((String) charSequenceE).length() == 0) {
            return "";
        }
        if (zBooleanValue) {
            string = "";
        } else {
            string = lVar.getContext().getString(R.string.ci6);
            kotlin.jvm.internal.o.f(string, "getString(...)");
        }
        String string2 = lVar.getContext().getString(R.string.f2e, charSequenceC, charSequenceE, charSequenceB, string, charSequenceC2, charSequenceC3);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        return string2;
    }
}
