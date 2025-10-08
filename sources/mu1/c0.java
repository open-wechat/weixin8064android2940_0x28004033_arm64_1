package mu1;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import java.util.List;

/* loaded from: classes10.dex */
public final class c0 extends m {

    /* renamed from: f, reason: collision with root package name */
    public final TextView f306993f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f306994g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(View itemView) {
        super(itemView, null);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.mzc);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f306993f = (TextView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.mzb);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f306994g = (TextView) viewFindViewById2;
    }

    @Override // mu1.m
    public void h(n0 item, List payloads) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        super.h(item, payloads);
        w0 w0Var = item instanceof w0 ? (w0) item : null;
        TextView textView = this.f306993f;
        oj.p0(textView.getPaint());
        textView.setText(w0Var != null ? w0Var.f307101a : null);
        String str = w0Var != null ? w0Var.f307102b : null;
        TextView textView2 = this.f306994g;
        textView2.setText(str);
        if (kotlin.jvm.internal.o.b(w0Var != null ? w0Var.f307102b : null, "")) {
            textView2.setVisibility(8);
        }
    }
}
