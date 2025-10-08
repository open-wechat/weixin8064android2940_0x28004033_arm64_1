package od2;

import android.content.res.AssetManager;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.view.MMPAGView;
import x52.nl;

/* loaded from: classes3.dex */
public final class k1 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final FrameLayout f318312d;

    /* renamed from: e, reason: collision with root package name */
    public final MMPAGView f318313e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f318314f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f318315g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f318316h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f318317i;

    /* renamed from: m, reason: collision with root package name */
    public final ConstraintLayout f318318m;

    /* renamed from: n, reason: collision with root package name */
    public final ConstraintLayout f318319n;

    /* renamed from: o, reason: collision with root package name */
    public final TextView f318320o;

    /* renamed from: p, reason: collision with root package name */
    public final TextView f318321p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(o1 o1Var, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f318312d = (FrameLayout) itemView.findViewById(R.id.mxw);
        MMPAGView mMPAGView = (MMPAGView) itemView.findViewById(R.id.f43168my3);
        this.f318313e = mMPAGView;
        this.f318314f = (TextView) itemView.findViewById(R.id.f43166my1);
        this.f318315g = (TextView) itemView.findViewById(R.id.f43164my0);
        this.f318316h = (TextView) itemView.findViewById(R.id.mya);
        this.f318317i = (TextView) itemView.findViewById(R.id.mx8);
        this.f318318m = (ConstraintLayout) itemView.findViewById(R.id.mxv);
        this.f318319n = (ConstraintLayout) itemView.findViewById(R.id.mx_);
        this.f318320o = (TextView) itemView.findViewById(R.id.mxs);
        this.f318321p = (TextView) itemView.findViewById(R.id.f43163rb3);
        s65.k2 k2Var = s65.k2.f352543a;
        s65.i2[] i2VarArr = s65.i2.f352507d;
        if (mMPAGView != null) {
            mMPAGView.o(nl.f420402a.a(s65.x5.U1));
        }
        if (mMPAGView != null) {
            AssetManager assets = mMPAGView.getContext().getAssets();
            kotlin.jvm.internal.o.f(assets, "getAssets(...)");
            mMPAGView.k(assets, o1Var.f318421g);
        }
        if (mMPAGView != null) {
            mMPAGView.setRepeatCount(0);
        }
    }
}
