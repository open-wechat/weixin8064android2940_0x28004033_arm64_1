package od2;

import android.view.View;

/* loaded from: classes3.dex */
public final class p5 extends e5 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5(f6 f6Var, View itemView) {
        super(f6Var, itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        itemView.setOnClickListener(new o5(f6Var));
    }
}
