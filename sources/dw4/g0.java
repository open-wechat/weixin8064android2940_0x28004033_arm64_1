package dw4;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.NoMeasuredTextView;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ j0 f216892d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(j0 j0Var) {
        super(1);
        this.f216892d = j0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        String str;
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String string = it.findViewById(R.id.sj5).getVisibility() == 0 ? ((TextView) it.findViewById(R.id.sj4)).getText().toString() : ((NoMeasuredTextView) it.findViewById(R.id.kbq)).getText().toString();
        String string2 = ((NoMeasuredTextView) it.findViewById(R.id.ht5)).getText().toString();
        String string3 = ((TextView) it.findViewById(R.id.otg)).getText().toString();
        TextView textView = (TextView) it.findViewById(R.id.o_u);
        View viewFindViewById = it.findViewById(R.id.h_5);
        Object parent = it.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
        boolean zB = kotlin.jvm.internal.o.b(((View) parent).getTag(R.id.ciq), Boolean.TRUE);
        j0 j0Var = this.f216892d;
        String string4 = j0Var.getString(R.string.bl8);
        Object[] objArr = new Object[6];
        objArr[0] = string;
        if (textView.getVisibility() != 0 || textView.getText().toString().compareTo("0") <= 0) {
            str = "";
        } else {
            str = String.format(j0Var.getString(R.string.bld), Arrays.copyOf(new Object[]{textView.getText()}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
        }
        objArr[1] = str;
        objArr[2] = string2;
        objArr[3] = string3;
        objArr[4] = viewFindViewById.getVisibility() == 0 ? j0Var.getString(R.string.blb) : "";
        objArr[5] = zB ? j0Var.getString(R.string.blc) : "";
        String str2 = String.format(string4, Arrays.copyOf(objArr, 6));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        return str2;
    }
}
