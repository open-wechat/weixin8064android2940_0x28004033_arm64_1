package od2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class w2 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public final TextView f318654d;

    /* renamed from: e */
    public final ImageView f318655e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(y2 y2Var, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.crx);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f318654d = (TextView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.crt);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f318655e = (ImageView) viewFindViewById2;
    }
}
