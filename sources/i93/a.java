package i93;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import di5.l;
import java.util.Arrays;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class a extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ c f268580d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar) {
        super(1);
        this.f268580d = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        o.g(it, "it");
        String string = ((TextView) it.findViewById(R.id.jvj)).getText().toString();
        String string2 = ((TextView) it.findViewById(R.id.jvl)).getText().toString();
        Object tag = it.getTag(R.id.jxl);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        int iIntValue = num != null ? num.intValue() : 0;
        c cVar = this.f268580d;
        String str = String.format(cVar.getString(R.string.h3g), Arrays.copyOf(new Object[]{cVar.B3(iIntValue), string2, string}, 3));
        o.f(str, "format(...)");
        return str;
    }
}
