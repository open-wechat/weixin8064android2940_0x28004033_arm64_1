package od2;

import android.content.res.AssetManager;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.MMPAGView;
import x52.nl;

/* loaded from: classes3.dex */
public final class i extends g {

    /* renamed from: d, reason: collision with root package name */
    public final MMPAGView f318241d;

    /* renamed from: e, reason: collision with root package name */
    public final MMRoundCornerImageView f318242e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f318243f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f318244g;

    /* renamed from: h, reason: collision with root package name */
    public final WeImageView f318245h;

    /* renamed from: i, reason: collision with root package name */
    public final View f318246i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar, View itemView) {
        super(lVar, itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        MMPAGView mMPAGView = (MMPAGView) itemView.findViewById(R.id.f42399jz2);
        this.f318241d = mMPAGView;
        this.f318242e = (MMRoundCornerImageView) itemView.findViewById(R.id.f41106qf5);
        this.f318243f = (TextView) itemView.findViewById(R.id.jyj);
        this.f318244g = (TextView) itemView.findViewById(R.id.qg7);
        this.f318245h = (WeImageView) itemView.findViewById(R.id.kwm);
        this.f318246i = itemView.findViewById(R.id.qg_);
        s65.k2 k2Var = s65.k2.f352543a;
        s65.i2[] i2VarArr = s65.i2.f352507d;
        if (mMPAGView != null) {
            mMPAGView.o(nl.f420402a.a(s65.x5.W1));
        }
        if (mMPAGView != null) {
            AssetManager assets = mMPAGView.getContext().getAssets();
            kotlin.jvm.internal.o.f(assets, "getAssets(...)");
            mMPAGView.k(assets, lVar.f318344f);
        }
        if (mMPAGView != null) {
            mMPAGView.setRepeatCount(0);
        }
    }
}
