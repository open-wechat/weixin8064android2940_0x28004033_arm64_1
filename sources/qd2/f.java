package qd2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import c75.s0;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class f extends s0 {

    /* renamed from: n, reason: collision with root package name */
    public final ImageView f335576n;

    /* renamed from: o, reason: collision with root package name */
    public final TextView f335577o;

    /* renamed from: p, reason: collision with root package name */
    public final TextView f335578p;

    /* renamed from: q, reason: collision with root package name */
    public final View f335579q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f335576n = (ImageView) itemView.findViewById(R.id.qor);
        this.f335577o = (TextView) itemView.findViewById(R.id.qot);
        this.f335578p = (TextView) itemView.findViewById(R.id.qou);
        this.f335579q = itemView.findViewById(R.id.qhx);
    }
}
