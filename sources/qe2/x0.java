package qe2;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class x0 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public final TextView f336311d;

    /* renamed from: e */
    public final TextView f336312e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(y0 y0Var, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        TextView textView = (TextView) itemView.findViewById(R.id.bx8);
        h12.f fVar = h12.f.f257991a;
        Context context = textView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        h12.f.a(fVar, context, textView, 14.0f, 0.0f, 8, null);
        this.f336311d = textView;
        TextView textView2 = (TextView) itemView.findViewById(R.id.bwv);
        Context context2 = textView2.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        h12.f.a(fVar, context2, textView2, 14.0f, 0.0f, 8, null);
        this.f336312e = textView2;
    }
}
