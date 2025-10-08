package od2;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public class a4 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final WeImageView f317979d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f317980e;

    /* renamed from: f, reason: collision with root package name */
    public final FrameLayout f317981f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.i_b);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f317979d = (WeImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.i_9);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f317980e = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.i_a);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f317981f = (FrameLayout) viewFindViewById3;
    }
}
