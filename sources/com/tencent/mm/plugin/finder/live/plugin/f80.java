package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.AssetManager;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderMarqueeTextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes3.dex */
public final class f80 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ g80 f106608d;

    public f80(g80 g80Var) {
        this.f106608d = g80Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        String str = (String) obj;
        g80 g80Var = this.f106608d;
        ViewGroup viewGroup = g80Var.f106721p;
        WeImageView weImageView = (WeImageView) viewGroup.findViewById(R.id.mxt);
        MMPAGView mMPAGView = (MMPAGView) viewGroup.findViewById(R.id.my3);
        s65.k2 k2Var = s65.k2.f352543a;
        s65.i2[] i2VarArr = s65.i2.f352507d;
        if (mMPAGView != null) {
            mMPAGView.o(x52.nl.f420402a.a(s65.x5.A));
        }
        if (mMPAGView != null) {
            AssetManager assets = viewGroup.getContext().getAssets();
            kotlin.jvm.internal.o.f(assets, "getAssets(...)");
            mMPAGView.k(assets, "finder_live_sing_song_play.pag");
        }
        if (mMPAGView != null) {
            mMPAGView.setRepeatCount(0);
        }
        FinderMarqueeTextView finderMarqueeTextView = (FinderMarqueeTextView) viewGroup.findViewById(R.id.my4);
        finderMarqueeTextView.setMaxWidth((int) (finderMarqueeTextView.getTextSize() * 6));
        if (str == null || str.length() == 0) {
            weImageView.setIconColor(viewGroup.getContext().getResources().getColor(R.color.ab0));
            finderMarqueeTextView.setText(g80Var.f3734d.getContext().getResources().getString(R.string.eiv));
            finderMarqueeTextView.setTextColor(viewGroup.getContext().getResources().getColor(R.color.ab0));
            weImageView.setVisibility(0);
            mMPAGView.setVisibility(8);
        } else {
            if (g80Var.f106723r) {
                weImageView.setVisibility(8);
                mMPAGView.setVisibility(0);
                if (!mMPAGView.f()) {
                    mMPAGView.g();
                }
            } else {
                weImageView.setVisibility(0);
                mMPAGView.setVisibility(8);
            }
            finderMarqueeTextView.setText(str);
        }
        finderMarqueeTextView.setSelected(true);
    }
}
