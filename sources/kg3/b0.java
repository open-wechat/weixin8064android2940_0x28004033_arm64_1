package kg3;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public final class b0 extends h3 {

    /* renamed from: d */
    public final ig3.j f289182d;

    /* renamed from: e */
    public final String f289183e;

    /* renamed from: f */
    public final Context f289184f;

    /* renamed from: g */
    public final View f289185g;

    /* renamed from: h */
    public final View f289186h;

    /* renamed from: i */
    public final TextView f289187i;

    /* renamed from: m */
    public final ImageView f289188m;

    /* renamed from: n */
    public final View f289189n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(ig3.j adapter, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f289182d = adapter;
        this.f289183e = "FeaturedMsgSingleFinderLiveViewHolder";
        this.f289184f = adapter.f269964d;
        this.f289185g = itemView.findViewById(R.id.cb1);
        this.f289186h = itemView.findViewById(R.id.cbi);
        this.f289187i = (TextView) itemView.findViewById(R.id.cb9);
        this.f289188m = (ImageView) itemView.findViewById(R.id.snt);
        this.f289189n = itemView.findViewById(R.id.tle);
    }
}
