package od2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class a extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f317966d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f317967e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f317968f;

    /* renamed from: g, reason: collision with root package name */
    public qd2.k f317969g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f317966d = (TextView) itemView.findViewById(R.id.gpb);
        this.f317967e = (TextView) itemView.findViewById(R.id.gjf);
        this.f317968f = (ImageView) itemView.findViewById(R.id.gln);
    }
}
