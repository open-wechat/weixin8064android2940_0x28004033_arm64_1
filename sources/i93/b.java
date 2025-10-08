package i93;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import di5.l;
import java.util.Arrays;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class b extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f268581d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar) {
        super(1);
        this.f268581d = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        TextView textView;
        TextView textView2;
        View it = (View) obj;
        o.g(it, "it");
        Object parent = it.getParent().getParent();
        View view = parent instanceof View ? (View) parent : null;
        String strValueOf = String.valueOf((view == null || (textView2 = (TextView) view.findViewById(R.id.jvj)) == null) ? null : textView2.getText());
        Object parent2 = it.getParent().getParent();
        View view2 = parent2 instanceof View ? (View) parent2 : null;
        String strValueOf2 = String.valueOf((view2 == null || (textView = (TextView) view2.findViewById(R.id.jvl)) == null) ? null : textView.getText());
        Object tag = it.getTag(R.id.jxk);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        int iIntValue = num != null ? num.intValue() : 0;
        c cVar = this.f268581d;
        String str = String.format(cVar.getString(R.string.h3f), Arrays.copyOf(new Object[]{cVar.getString(R.string.b9a), cVar.B3(iIntValue), strValueOf2, strValueOf}, 4));
        o.f(str, "format(...)");
        return str;
    }
}
