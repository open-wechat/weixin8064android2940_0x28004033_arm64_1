package dg3;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class m extends h3 {

    /* renamed from: d */
    public final ImageView f211180d;

    /* renamed from: e */
    public final TextView f211181e;

    /* renamed from: f */
    public final TextView f211182f;

    /* renamed from: g */
    public final ImageView f211183g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(r rVar, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f211180d = (ImageView) itemView.findViewById(R.id.cch);
        this.f211181e = (TextView) itemView.findViewById(R.id.ccg);
        this.f211182f = (TextView) itemView.findViewById(R.id.cci);
        this.f211183g = (ImageView) itemView.findViewById(R.id.ccj);
    }
}
