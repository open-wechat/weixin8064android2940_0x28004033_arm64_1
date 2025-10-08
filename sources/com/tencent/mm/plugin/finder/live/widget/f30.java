package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.AssetManager;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.ld0;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes3.dex */
public final class f30 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v30 f111770d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f111771e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f30(v30 v30Var, boolean z16) {
        super(0);
        this.f111770d = v30Var;
        this.f111771e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        MMPAGView mMPAGView;
        v30 v30Var = this.f111770d;
        boolean z16 = this.f111771e;
        v30Var.F = z16;
        ImageView imageView = v30Var.f113380v;
        if ((imageView.getAlpha() == 1.0f) && (mMPAGView = v30Var.f113381w) != null) {
            s65.k2 k2Var = s65.k2.f352543a;
            s65.i2[] i2VarArr = s65.i2.f352507d;
            mMPAGView.o(x52.nl.f420402a.a(s65.x5.f352692q));
            if (z16) {
                imageView.setVisibility(8);
                mMPAGView.setVisibility(0);
                imageView.setImageDrawable(com.tencent.mm.ui.gk.e(v30Var.f3734d.getContext(), R.raw.icons_filled_applause, v30Var.H));
                if (!mMPAGView.f()) {
                    AssetManager assets = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getAssets();
                    kotlin.jvm.internal.o.f(assets, "getAssets(...)");
                    mMPAGView.k(assets, v30Var.f113383y);
                    mMPAGView.setProgress(0.0d);
                    mMPAGView.d();
                    mMPAGView.setRepeatCount(0);
                    mMPAGView.g();
                }
                ah0.v.T(10000L, new e30(v30Var));
            } else {
                imageView.setVisibility(0);
                mMPAGView.setVisibility(8);
                mMPAGView.n();
                com.tencent.mm.plugin.finder.live.plugin.i iVar = v30Var.f113375q;
                ld0 ld0Var = iVar instanceof ld0 ? (ld0) iVar : null;
                if (ld0Var != null) {
                    ld0Var.A1(true);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
