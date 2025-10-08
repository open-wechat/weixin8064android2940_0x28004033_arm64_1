package od2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderTagFlowLayout;

/* loaded from: classes3.dex */
public final class u5 extends e5 {

    /* renamed from: d, reason: collision with root package name */
    public final View f318611d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f318612e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f318613f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f318614g;

    /* renamed from: h, reason: collision with root package name */
    public final FinderTagFlowLayout f318615h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u5(f6 f6Var, View itemView) {
        super(f6Var, itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f318611d = itemView.findViewById(R.id.oul);
        this.f318612e = (TextView) itemView.findViewById(R.id.idv);
        this.f318613f = (ImageView) itemView.findViewById(R.id.mqa);
        this.f318614g = (TextView) itemView.findViewById(R.id.gsc);
        this.f318615h = (FinderTagFlowLayout) itemView.findViewById(R.id.idt);
    }
}
