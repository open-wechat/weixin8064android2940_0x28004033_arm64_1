package op3;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ h f321341d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar) {
        super(1);
        this.f321341d = hVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Object tag = ((TextView) it.findViewById(R.id.ojr)).getTag(R.id.mnv);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        int iIntValue = num != null ? num.intValue() : -1;
        h hVar = this.f321341d;
        if (iIntValue == 1) {
            String string = hVar.getContext().getString(R.string.dd);
            kotlin.jvm.internal.o.d(string);
            return string;
        }
        if (iIntValue != 2) {
            return ((TextView) it.findViewById(R.id.ojw)).getText().toString();
        }
        String string2 = hVar.getContext().getString(R.string.boc);
        kotlin.jvm.internal.o.d(string2);
        return string2;
    }
}
