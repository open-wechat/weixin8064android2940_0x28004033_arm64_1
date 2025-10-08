package th3;

import android.view.View;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class b extends q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ g f364572d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar) {
        super(1);
        this.f364572d = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        o.g(it, "it");
        Object tag = it.getTag(R.id.e7e);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        int iIntValue = num != null ? num.intValue() : 0;
        Object tag2 = it.getTag(R.id.e5x);
        Boolean bool = tag2 instanceof Boolean ? (Boolean) tag2 : null;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        g gVar = this.f364572d;
        if (zBooleanValue) {
            String string = gVar.getContext().getString(R.string.f1k, Integer.valueOf(iIntValue));
            o.d(string);
            return string;
        }
        String string2 = gVar.getContext().getString(R.string.f5y);
        o.d(string2);
        return string2;
    }
}
