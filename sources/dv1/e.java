package dv1;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;
import wq4.dw3;
import yu1.r;

/* loaded from: classes10.dex */
public final class e extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, View itemView) {
        super(fVar, itemView);
        o.g(itemView, "itemView");
    }

    @Override // dv1.a
    public void h(int i16, dw3 info) {
        o.g(info, "info");
        TextView textView = (TextView) this.itemView.findViewById(R.id.da_);
        yu1.l lVar = r.f439752p;
        if (o.b(info, r.f439756t)) {
            textView.setText(R.string.bv6);
        } else if (o.b(info, r.f439758v)) {
            textView.setText(R.string.bv9);
        }
    }
}
