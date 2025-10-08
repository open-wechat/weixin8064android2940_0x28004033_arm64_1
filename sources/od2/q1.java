package od2;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class q1 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f318474d;

    /* renamed from: e, reason: collision with root package name */
    public final View f318475e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f318476f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(View mItemView) {
        super(mItemView);
        kotlin.jvm.internal.o.g(mItemView, "mItemView");
        this.f318474d = mItemView;
        this.f318475e = this.itemView.findViewById(R.id.f43086qa3);
        this.f318476f = (ImageView) this.itemView.findViewById(R.id.f43085qa2);
    }
}
