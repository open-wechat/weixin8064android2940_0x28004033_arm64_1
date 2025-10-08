package od2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class v extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f318623d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f318624e;

    /* renamed from: f, reason: collision with root package name */
    public final MMRoundCornerImageView f318625f;

    /* renamed from: g, reason: collision with root package name */
    public final WeImageView f318626g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(y yVar, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f318623d = (TextView) itemView.findViewById(R.id.jyj);
        this.f318624e = (TextView) itemView.findViewById(R.id.qg7);
        this.f318625f = (MMRoundCornerImageView) itemView.findViewById(R.id.f41106qf5);
        this.f318626g = (WeImageView) itemView.findViewById(R.id.dta);
    }
}
