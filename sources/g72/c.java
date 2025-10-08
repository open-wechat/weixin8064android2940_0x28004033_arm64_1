package g72;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class c extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f236542d;

    /* renamed from: e, reason: collision with root package name */
    public final View f236543e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f236544f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f236545g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(View mItemView) {
        super(mItemView);
        kotlin.jvm.internal.o.g(mItemView, "mItemView");
        this.f236542d = mItemView;
        this.f236543e = mItemView.findViewById(R.id.rt8);
        this.f236544f = (ImageView) mItemView.findViewById(R.id.f41893rt4);
        this.f236545g = (TextView) mItemView.findViewById(R.id.rt7);
    }
}
