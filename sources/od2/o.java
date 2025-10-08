package od2;

import android.content.res.AssetManager;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.view.MMPAGView;
import x52.nl;

/* loaded from: classes3.dex */
public final class o extends m {

    /* renamed from: d, reason: collision with root package name */
    public final CheckBox f318411d;

    /* renamed from: e, reason: collision with root package name */
    public final MMPAGView f318412e;

    /* renamed from: f, reason: collision with root package name */
    public final MMRoundCornerImageView f318413f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f318414g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f318415h;

    /* renamed from: i, reason: collision with root package name */
    public final View f318416i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(r rVar, View itemView) {
        super(rVar, itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f318411d = (CheckBox) itemView.findViewById(R.id.jyp);
        MMPAGView mMPAGView = (MMPAGView) itemView.findViewById(R.id.f42399jz2);
        this.f318412e = mMPAGView;
        this.f318413f = (MMRoundCornerImageView) itemView.findViewById(R.id.f41106qf5);
        this.f318414g = (TextView) itemView.findViewById(R.id.jyj);
        this.f318415h = (TextView) itemView.findViewById(R.id.qg7);
        this.f318416i = itemView.findViewById(R.id.qg_);
        s65.k2 k2Var = s65.k2.f352543a;
        s65.i2[] i2VarArr = s65.i2.f352507d;
        if (mMPAGView != null) {
            mMPAGView.o(nl.f420402a.a(s65.x5.V1));
        }
        if (mMPAGView != null) {
            AssetManager assets = mMPAGView.getContext().getAssets();
            kotlin.jvm.internal.o.f(assets, "getAssets(...)");
            mMPAGView.k(assets, rVar.f318503e);
        }
        if (mMPAGView != null) {
            mMPAGView.setRepeatCount(0);
        }
    }
}
