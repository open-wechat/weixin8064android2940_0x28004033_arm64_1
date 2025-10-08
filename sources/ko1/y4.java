package ko1;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class y4 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public final TextView f292559d;

    /* renamed from: e */
    public final /* synthetic */ a5 f292560e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y4(a5 a5Var, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f292560e = a5Var;
        View viewFindViewById = itemView.findViewById(R.id.hh9);
        kotlin.jvm.internal.o.d(viewFindViewById);
        TextView textView = (TextView) viewFindViewById;
        this.f292559d = textView;
        textView.setOnClickListener(new x4(this, a5Var.f291833e, a5Var));
    }
}
