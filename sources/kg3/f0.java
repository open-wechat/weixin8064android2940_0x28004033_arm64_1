package kg3;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public final class f0 extends h3 {

    /* renamed from: d */
    public final ig3.j f289232d;

    /* renamed from: e */
    public final String f289233e;

    /* renamed from: f */
    public final Context f289234f;

    /* renamed from: g */
    public final View f289235g;

    /* renamed from: h */
    public final View f289236h;

    /* renamed from: i */
    public final TextView f289237i;

    /* renamed from: m */
    public final ImageView f289238m;

    /* renamed from: n */
    public final TextView f289239n;

    /* renamed from: o */
    public final TextView f289240o;

    /* renamed from: p */
    public final ImageView f289241p;

    /* renamed from: q */
    public final TextView f289242q;

    /* renamed from: r */
    public final View f289243r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(ig3.j adapter, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f289232d = adapter;
        this.f289233e = "FeaturedMsgSinglePicViewHolder";
        this.f289234f = adapter.f269964d;
        this.f289235g = itemView.findViewById(R.id.cb1);
        this.f289236h = itemView.findViewById(R.id.cbi);
        this.f289237i = (TextView) itemView.findViewById(R.id.cb9);
        this.f289238m = (ImageView) itemView.findViewById(R.id.snt);
        this.f289239n = (TextView) itemView.findViewById(R.id.cbu);
        this.f289240o = (TextView) itemView.findViewById(R.id.cbs);
        this.f289241p = (ImageView) itemView.findViewById(R.id.cbl);
        this.f289242q = (TextView) itemView.findViewById(R.id.cbj);
        this.f289243r = itemView.findViewById(R.id.tle);
    }
}
