package kj3;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.gk;

/* loaded from: classes3.dex */
public final class q extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f290651d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f290652e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        ad.b(context).inflate(R.layout.dxq, this);
        View viewFindViewById = findViewById(R.id.s8l);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f290651d = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.s8m);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f290652e = (TextView) viewFindViewById2;
    }

    public final void a(int i16, int i17) throws Resources.NotFoundException {
        this.f290651d.setImageDrawable(gk.e(getContext(), i16, -16777216));
        this.f290652e.setText(is4.a.r(getContext(), i17));
    }
}
