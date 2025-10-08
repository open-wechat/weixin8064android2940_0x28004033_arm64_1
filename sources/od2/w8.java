package od2;

import android.content.res.AssetManager;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.MMPAGView;
import x52.nl;

/* loaded from: classes3.dex */
public final class w8 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public final MMPAGView f318664d;

    /* renamed from: e */
    public final TextView f318665e;

    /* renamed from: f */
    public final TextView f318666f;

    /* renamed from: g */
    public final TextView f318667g;

    /* renamed from: h */
    public final TextView f318668h;

    /* renamed from: i */
    public final WeImageView f318669i;

    /* renamed from: m */
    public final ConstraintLayout f318670m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(y8 y8Var, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        MMPAGView mMPAGView = (MMPAGView) itemView.findViewById(R.id.my3);
        this.f318664d = mMPAGView;
        this.f318665e = (TextView) itemView.findViewById(R.id.my1);
        this.f318666f = (TextView) itemView.findViewById(R.id.my0);
        this.f318667g = (TextView) itemView.findViewById(R.id.mya);
        this.f318668h = (TextView) itemView.findViewById(R.id.mxs);
        this.f318669i = (WeImageView) itemView.findViewById(R.id.mxq);
        this.f318670m = (ConstraintLayout) itemView.findViewById(R.id.mxv);
        s65.k2 k2Var = s65.k2.f352543a;
        s65.i2[] i2VarArr = s65.i2.f352507d;
        if (mMPAGView != null) {
            mMPAGView.o(nl.f420402a.a(s65.x5.T1));
        }
        if (mMPAGView != null) {
            AssetManager assets = mMPAGView.getContext().getAssets();
            kotlin.jvm.internal.o.f(assets, "getAssets(...)");
            mMPAGView.k(assets, y8Var.f318738e);
        }
        if (mMPAGView != null) {
            mMPAGView.setRepeatCount(0);
        }
    }
}
