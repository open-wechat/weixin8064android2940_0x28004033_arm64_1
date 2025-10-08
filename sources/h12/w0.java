package h12;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f258037d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(Context context) {
        super(1);
        this.f258037d = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        i12.a aVar = i12.b.f266201d;
        boolean zA = aVar.a(it, R.id.e6n);
        CharSequence charSequenceC = aVar.c(it, R.id.e6o);
        it.setClickable(zA);
        if (!zA) {
            return charSequenceC.toString();
        }
        String string = this.f258037d.getString(R.string.dfp, charSequenceC);
        kotlin.jvm.internal.o.d(string);
        return string;
    }
}
