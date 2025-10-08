package th3;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class d extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f364574d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar) {
        super(1);
        this.f364574d = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        o.g(it, "it");
        TextView textView = (TextView) it.findViewById(R.id.f43340nm4);
        CharSequence text = textView != null ? textView.getText() : null;
        if (text == null) {
            text = "";
        }
        Object tag = it.getTag(R.id.e7_);
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        g gVar = this.f364574d;
        if (zBooleanValue) {
            String string = gVar.getContext().getString(R.string.f3i, text);
            o.d(string);
            return string;
        }
        String string2 = gVar.getContext().getString(R.string.f9a, text);
        o.d(string2);
        return string2;
    }
}
