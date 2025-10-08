package wk2;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class v0 extends c75.r0 {

    /* renamed from: e, reason: collision with root package name */
    public q0 f393116e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f393117f;

    /* renamed from: g, reason: collision with root package name */
    public final WeImageView f393118g;

    /* renamed from: h, reason: collision with root package name */
    public final LinearLayout f393119h;

    /* renamed from: i, reason: collision with root package name */
    public final LinearLayout f393120i;

    /* renamed from: m, reason: collision with root package name */
    public final ConstraintLayout f393121m;

    /* renamed from: n, reason: collision with root package name */
    public p0 f393122n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(View itemView, boolean z16) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        TextView textView = (TextView) itemView.findViewById(R.id.obc);
        h12.f fVar = h12.f.f257991a;
        Context context = itemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        h12.f.a(fVar, context, textView, 14.0f, 0.0f, 8, null);
        this.f393117f = textView;
        this.f393118g = (WeImageView) itemView.findViewById(R.id.jqq);
        this.f393119h = (LinearLayout) itemView.findViewById(R.id.f39432lf);
        TextView textView2 = (TextView) itemView.findViewById(R.id.f39433lg);
        Context context2 = itemView.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        h12.f.a(fVar, context2, textView2, 14.0f, 0.0f, 8, null);
        this.f393120i = (LinearLayout) itemView.findViewById(R.id.f42235jb3);
        TextView textView3 = (TextView) itemView.findViewById(R.id.f42236jb4);
        Context context3 = itemView.getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        h12.f.a(fVar, context3, textView3, 14.0f, 0.0f, 8, null);
        this.f393121m = (ConstraintLayout) itemView.findViewById(R.id.cg7);
        this.f393122n = p0.f393033e;
    }
}
