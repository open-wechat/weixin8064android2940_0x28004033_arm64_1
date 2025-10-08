package kg3;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public final class j0 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ig3.j f289274d;

    /* renamed from: e, reason: collision with root package name */
    public final String f289275e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f289276f;

    /* renamed from: g, reason: collision with root package name */
    public final View f289277g;

    /* renamed from: h, reason: collision with root package name */
    public final View f289278h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f289279i;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f289280m;

    /* renamed from: n, reason: collision with root package name */
    public final TextView f289281n;

    /* renamed from: o, reason: collision with root package name */
    public final TextView f289282o;

    /* renamed from: p, reason: collision with root package name */
    public final View f289283p;

    /* renamed from: q, reason: collision with root package name */
    public final ImageView f289284q;

    /* renamed from: r, reason: collision with root package name */
    public final ImageView f289285r;

    /* renamed from: s, reason: collision with root package name */
    public final ImageView f289286s;

    /* renamed from: t, reason: collision with root package name */
    public final TextView f289287t;

    /* renamed from: u, reason: collision with root package name */
    public final View f289288u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(ig3.j adapter, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f289274d = adapter;
        this.f289275e = "FeaturedMsgThreePicViewHolder";
        this.f289276f = adapter.f269964d;
        this.f289277g = itemView.findViewById(R.id.f40517cb1);
        this.f289278h = itemView.findViewById(R.id.cbi);
        this.f289279i = (TextView) itemView.findViewById(R.id.cb9);
        this.f289280m = (ImageView) itemView.findViewById(R.id.snt);
        this.f289281n = (TextView) itemView.findViewById(R.id.rgu);
        this.f289282o = (TextView) itemView.findViewById(R.id.rgs);
        this.f289283p = itemView.findViewById(R.id.rgn);
        this.f289284q = (ImageView) itemView.findViewById(R.id.rgo);
        this.f289285r = (ImageView) itemView.findViewById(R.id.rgp);
        this.f289286s = (ImageView) itemView.findViewById(R.id.rgq);
        this.f289287t = (TextView) itemView.findViewById(R.id.cbj);
        this.f289288u = itemView.findViewById(R.id.tle);
    }
}
