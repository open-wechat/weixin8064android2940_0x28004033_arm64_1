package h12;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f258007d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar) {
        super(1);
        this.f258007d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        i12.a aVar = i12.b.f266201d;
        CharSequence charSequenceC = aVar.c(it, R.id.e79);
        CharSequence charSequenceC2 = aVar.c(it, R.id.e5o);
        CharSequence charSequenceC3 = aVar.c(it, R.id.e5n);
        int iB = aVar.b(it, R.id.e76);
        l lVar = this.f258007d;
        if (kotlin.jvm.internal.o.b(charSequenceC, lVar.getContext().getString(R.string.cqn))) {
            if (iB > 0) {
                String string = lVar.getContext().getString(R.string.cqu, charSequenceC2);
                kotlin.jvm.internal.o.d(string);
                return string;
            }
            String string2 = lVar.getContext().getString(R.string.cqt, charSequenceC2);
            kotlin.jvm.internal.o.d(string2);
            return string2;
        }
        if (kotlin.jvm.internal.o.b(charSequenceC, lVar.getContext().getString(R.string.cqo))) {
            if (iB > 0) {
                String string3 = lVar.getContext().getString(R.string.cqs, charSequenceC2);
                kotlin.jvm.internal.o.d(string3);
                return string3;
            }
            String string4 = lVar.getContext().getString(R.string.cqr, charSequenceC2);
            kotlin.jvm.internal.o.d(string4);
            return string4;
        }
        if (iB > 0) {
            String string5 = lVar.getContext().getString(R.string.cqq, Integer.valueOf(iB), charSequenceC, charSequenceC2, charSequenceC3);
            kotlin.jvm.internal.o.d(string5);
            return string5;
        }
        String string6 = lVar.getContext().getString(R.string.cqp, charSequenceC, charSequenceC2, charSequenceC3);
        kotlin.jvm.internal.o.d(string6);
        return string6;
    }
}
