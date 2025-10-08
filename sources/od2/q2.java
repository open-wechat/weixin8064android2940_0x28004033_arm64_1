package od2;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class q2 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f318477d;

    /* renamed from: e, reason: collision with root package name */
    public final View f318478e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f318479f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f318480g;

    /* renamed from: h, reason: collision with root package name */
    public final View f318481h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f318482i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(View mItemView) {
        super(mItemView);
        kotlin.jvm.internal.o.g(mItemView, "mItemView");
        this.f318477d = mItemView;
        View viewFindViewById = mItemView.findViewById(R.id.d66);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f318478e = viewFindViewById;
        View viewFindViewById2 = mItemView.findViewById(R.id.f40752d65);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f318479f = (ImageView) viewFindViewById2;
        View viewFindViewById3 = mItemView.findViewById(R.id.d6k);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        this.f318480g = textView;
        View viewFindViewById4 = mItemView.findViewById(R.id.d6m);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f318481h = viewFindViewById4;
        View viewFindViewById5 = mItemView.findViewById(R.id.d6n);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById5;
        this.f318482i = textView2;
        h12.f fVar = h12.f.f257991a;
        Context context = mItemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        h12.f.a(fVar, context, textView, 12.0f, 0.0f, 8, null);
        Context context2 = mItemView.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        h12.f.a(fVar, context2, textView2, 12.0f, 0.0f, 8, null);
    }
}
