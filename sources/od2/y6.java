package od2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.ui.widget.button.WeButton;

/* loaded from: classes9.dex */
public final class y6 extends c75.r0 {

    /* renamed from: e, reason: collision with root package name */
    public final TextView f318725e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f318726f;

    /* renamed from: g, reason: collision with root package name */
    public final MMRoundCornerImageView f318727g;

    /* renamed from: h, reason: collision with root package name */
    public final WeButton f318728h;

    /* renamed from: i, reason: collision with root package name */
    public final MMProcessBar f318729i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f318730m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y6(d7 d7Var, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f318725e = (TextView) itemView.findViewById(R.id.jyj);
        this.f318726f = (TextView) itemView.findViewById(R.id.qg7);
        this.f318727g = (MMRoundCornerImageView) itemView.findViewById(R.id.f41106qf5);
        this.f318728h = (WeButton) itemView.findViewById(R.id.ref);
        this.f318729i = (MMProcessBar) itemView.findViewById(R.id.ree);
        this.f318730m = (TextView) itemView.findViewById(R.id.s9i);
    }
}
