package th3;

import android.view.View;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class f extends q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ g f364576d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar) {
        super(1);
        this.f364576d = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        o.g(it, "it");
        Object tag = it.getTag(R.id.e5q);
        CharSequence charSequence = tag instanceof CharSequence ? (CharSequence) tag : null;
        if (charSequence == null) {
            charSequence = "";
        }
        String string = this.f364576d.getContext().getString(R.string.clq, charSequence);
        o.f(string, "getString(...)");
        return string;
    }
}
