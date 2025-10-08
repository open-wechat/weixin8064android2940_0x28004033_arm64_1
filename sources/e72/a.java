package e72;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class a extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f219509d;

    /* renamed from: e, reason: collision with root package name */
    public final WeImageView f219510e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f219511f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(View mItemView) {
        super(mItemView);
        kotlin.jvm.internal.o.g(mItemView, "mItemView");
        this.f219509d = mItemView;
        this.f219510e = (WeImageView) mItemView.findViewById(R.id.rpu);
        this.f219511f = (TextView) mItemView.findViewById(R.id.rpx);
    }
}
