package p62;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class c4 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public final View f324671d;

    /* renamed from: e */
    public final ImageView f324672e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(e4 e4Var, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.tyh);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f324671d = viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.tyg);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f324672e = (ImageView) viewFindViewById2;
    }
}
