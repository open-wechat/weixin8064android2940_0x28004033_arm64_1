package wf2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class a extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f391593d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        super(1);
        this.f391593d = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str;
        View it = (View) obj;
        o.g(it, "it");
        i12.a aVar = i12.b.f266201d;
        CharSequence charSequenceC = aVar.c(it, R.id.e6t);
        int iB = aVar.b(it, R.id.e5i);
        CharSequence charSequenceC2 = aVar.c(it, R.id.e79);
        CharSequence charSequenceC3 = aVar.c(it, R.id.e6s);
        Context context = this.f391593d;
        if (iB == 1) {
            str = "," + context.getString(R.string.clw);
        } else if (iB != 2) {
            str = "";
        } else {
            str = "," + context.getString(R.string.clt);
        }
        String string = context.getString(R.string.eqx, charSequenceC, str, charSequenceC2, charSequenceC3);
        o.f(string, "getString(...)");
        return string;
    }
}
