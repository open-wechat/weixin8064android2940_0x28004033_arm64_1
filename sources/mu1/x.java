package mu1;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import java.util.List;

/* loaded from: classes10.dex */
public final class x extends m {

    /* renamed from: f, reason: collision with root package name */
    public final TextView f307103f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(View itemView, p0 p0Var) {
        super(itemView, p0Var);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.deq);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f307103f = (TextView) viewFindViewById;
    }

    @Override // mu1.m
    public void h(n0 item, List payloads) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        this.f307044e = item;
        l0 l0Var = item instanceof l0 ? (l0) item : null;
        String str = l0Var != null ? l0Var.f307041a : null;
        TextView textView = this.f307103f;
        textView.setText(str);
        oj.p0(textView.getPaint());
    }
}
