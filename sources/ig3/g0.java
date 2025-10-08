package ig3;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public final class g0 extends h3 {

    /* renamed from: d */
    public final j f269948d;

    /* renamed from: e */
    public final String f269949e;

    /* renamed from: f */
    public final Context f269950f;

    /* renamed from: g */
    public final TextView f269951g;

    /* renamed from: h */
    public final ImageView f269952h;

    /* renamed from: i */
    public final View f269953i;

    /* renamed from: m */
    public final View f269954m;

    /* renamed from: n */
    public final TextView f269955n;

    /* renamed from: o */
    public final TextView f269956o;

    /* renamed from: p */
    public final TextView f269957p;

    /* renamed from: q */
    public final ImageView f269958q;

    /* renamed from: r */
    public final View f269959r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(j adapter, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f269948d = adapter;
        this.f269949e = "FeaturedMsgSingleVideoViewHolder";
        this.f269950f = adapter.f269964d;
        this.f269951g = (TextView) itemView.findViewById(R.id.cb9);
        this.f269952h = (ImageView) itemView.findViewById(R.id.snt);
        this.f269953i = itemView.findViewById(R.id.cb1);
        this.f269954m = itemView.findViewById(R.id.cbi);
        this.f269955n = (TextView) itemView.findViewById(R.id.cbk);
        this.f269956o = (TextView) itemView.findViewById(R.id.cb5);
        this.f269957p = (TextView) itemView.findViewById(R.id.cbx);
        this.f269958q = (ImageView) itemView.findViewById(R.id.cbv);
        this.f269959r = itemView.findViewById(R.id.tle);
    }
}
