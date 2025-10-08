package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes2.dex */
public final class xi extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderProfileTingAudioUIC f117492d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xi(FinderProfileTingAudioUIC finderProfileTingAudioUIC) {
        super(0);
        this.f117492d = finderProfileTingAudioUIC;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f117492d.findViewById(R.id.m7g);
        int i16 = R.id.dft;
        TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.dft);
        if (textView != null) {
            i16 = R.id.dg3;
            FrameLayout frameLayout = (FrameLayout) q5.b.a(viewFindViewById, R.id.dg3);
            if (frameLayout != null) {
                i16 = R.id.lbi;
                ProgressBar progressBar = (ProgressBar) q5.b.a(viewFindViewById, R.id.lbi);
                if (progressBar != null) {
                    i16 = R.id.lqa;
                    WxRecyclerView wxRecyclerView = (WxRecyclerView) q5.b.a(viewFindViewById, R.id.lqa);
                    if (wxRecyclerView != null) {
                        i16 = R.id.m2g;
                        TextView textView2 = (TextView) q5.b.a(viewFindViewById, R.id.m2g);
                        if (textView2 != null) {
                            i16 = R.id.m6e;
                            FinderRefreshLayout finderRefreshLayout = (FinderRefreshLayout) q5.b.a(viewFindViewById, R.id.m6e);
                            if (finderRefreshLayout != null) {
                                ConstraintLayout constraintLayout = (ConstraintLayout) viewFindViewById;
                                return new y32.s0(constraintLayout, textView, frameLayout, progressBar, wxRecyclerView, textView2, finderRefreshLayout, constraintLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(i16)));
    }
}
