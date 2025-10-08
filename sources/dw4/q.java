package dw4;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ u f216907d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(u uVar) {
        super(1);
        this.f216907d = uVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String string = ((TextView) it.findViewById(R.id.obn)).getText().toString();
        View viewFindViewById = it.findViewById(R.id.k10);
        u uVar = this.f216907d;
        String string2 = uVar.getString(R.string.cj);
        Object[] objArr = new Object[2];
        objArr[0] = string;
        objArr[1] = viewFindViewById.getVisibility() == 0 ? uVar.getString(R.string.blb) : "";
        String str = String.format(string2, Arrays.copyOf(objArr, 2));
        kotlin.jvm.internal.o.f(str, "format(...)");
        return str;
    }
}
