package od2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class q3 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public final TextView f318483d;

    /* renamed from: e */
    public final ImageView f318484e;

    /* renamed from: f */
    public final TextView f318485f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(r3 r3Var, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f318483d = (TextView) itemView.findViewById(R.id.ext);
        this.f318484e = (ImageView) itemView.findViewById(R.id.exs);
        this.f318485f = (TextView) itemView.findViewById(R.id.exr);
    }
}
