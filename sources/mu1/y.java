package mu1;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes10.dex */
public final class y extends m {

    /* renamed from: f, reason: collision with root package name */
    public final TextView f307108f;

    /* renamed from: g, reason: collision with root package name */
    public final Drawable f307109g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(Context context, View itemView, p0 p0Var) {
        super(itemView, p0Var);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.dec);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f307108f = (TextView) viewFindViewById;
        int iD = is4.a.d(context, R.color.BW_100);
        int iD2 = is4.a.d(context, R.color.BW_0_Alpha_0_0_5);
        float fA = s65.x.a(context, 8.0f);
        this.f307109g = ru1.e.f349658a.b(iD, iD2, 0.0f, 0.0f, fA, fA);
    }

    @Override // mu1.m
    public void h(n0 item, List payloads) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        super.h(item, payloads);
        k0 k0Var = (k0) this.f307044e;
        this.f307108f.setText(k0Var != null ? k0Var.f307036a : null);
        this.itemView.setBackground(this.f307109g);
    }
}
