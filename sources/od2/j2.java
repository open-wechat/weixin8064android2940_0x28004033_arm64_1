package od2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class j2 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public final ImageView f318287d;

    /* renamed from: e */
    public final TextView f318288e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(p2 p2Var, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f318287d = (ImageView) itemView.findViewById(R.id.jbf);
        this.f318288e = (TextView) itemView.findViewById(R.id.jbl);
    }
}
