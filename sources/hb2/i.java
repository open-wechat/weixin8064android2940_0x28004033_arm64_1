package hb2;

import android.content.Context;
import com.tencent.mm.R;
import wa2.o0;

/* loaded from: classes3.dex */
public class i extends n {
    /* JADX WARN: Illegal instructions before constructor call */
    public i(Context context, o0 o0Var, int i16, kotlin.jvm.internal.i iVar) {
        o0Var = (i16 & 2) != 0 ? null : o0Var;
        kotlin.jvm.internal.o.g(context, "context");
        super(context, o0Var);
    }

    @Override // hb2.n, wa2.i
    public void l(be2.a widgetMode, l92.a data) {
        kotlin.jvm.internal.o.g(widgetMode, "widgetMode");
        kotlin.jvm.internal.o.g(data, "data");
        super.l(widgetMode, data);
        getViewBinding().f379666a.setBackground(o() ? getContext().getResources().getDrawable(R.drawable.cq6) : getContext().getResources().getDrawable(R.drawable.cq5));
    }
}
