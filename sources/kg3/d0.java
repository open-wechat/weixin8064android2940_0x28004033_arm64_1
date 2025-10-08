package kg3;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public final class d0 extends h3 {

    /* renamed from: d */
    public final ig3.j f289211d;

    /* renamed from: e */
    public final String f289212e;

    /* renamed from: f */
    public final Context f289213f;

    /* renamed from: g */
    public final View f289214g;

    /* renamed from: h */
    public final View f289215h;

    /* renamed from: i */
    public final TextView f289216i;

    /* renamed from: m */
    public final ImageView f289217m;

    /* renamed from: n */
    public final TextView f289218n;

    /* renamed from: o */
    public final TextView f289219o;

    /* renamed from: p */
    public final ImageView f289220p;

    /* renamed from: q */
    public final View f289221q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(ig3.j adapter, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f289211d = adapter;
        this.f289212e = "FeaturedMsgSinglePicArticleViewHolder";
        this.f289213f = adapter.f269964d;
        this.f289214g = itemView.findViewById(R.id.cb1);
        this.f289215h = itemView.findViewById(R.id.cbi);
        this.f289216i = (TextView) itemView.findViewById(R.id.cb9);
        this.f289217m = (ImageView) itemView.findViewById(R.id.snt);
        this.f289218n = (TextView) itemView.findViewById(R.id.r5o);
        this.f289219o = (TextView) itemView.findViewById(R.id.r5m);
        this.f289220p = (ImageView) itemView.findViewById(R.id.cbl);
        this.f289221q = itemView.findViewById(R.id.tle);
    }
}
