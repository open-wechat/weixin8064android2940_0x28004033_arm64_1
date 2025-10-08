package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class n8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SettingsAuthUI f151845d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n8(SettingsAuthUI settingsAuthUI) {
        super(0);
        this.f151845d = settingsAuthUI;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f151845d.findViewById(R.id.m7j);
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById;
        int i16 = R.id.mow;
        LinearLayout linearLayout = (LinearLayout) q5.b.a(viewFindViewById, R.id.mow);
        if (linearLayout != null) {
            i16 = R.id.mox;
            TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.mox);
            if (textView != null) {
                i16 = R.id.mp8;
                ProgressBar progressBar = (ProgressBar) q5.b.a(viewFindViewById, R.id.mp8);
                if (progressBar != null) {
                    i16 = R.id.mp9;
                    LoadMoreRecyclerView loadMoreRecyclerView = (LoadMoreRecyclerView) q5.b.a(viewFindViewById, R.id.mp9);
                    if (loadMoreRecyclerView != null) {
                        i16 = R.id.mp_;
                        WeImageView weImageView = (WeImageView) q5.b.a(viewFindViewById, R.id.mp_);
                        if (weImageView != null) {
                            i16 = R.id.mpa;
                            TextView textView2 = (TextView) q5.b.a(viewFindViewById, R.id.mpa);
                            if (textView2 != null) {
                                return new ip3.a(relativeLayout, relativeLayout, linearLayout, textView, progressBar, loadMoreRecyclerView, weImageView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(i16)));
    }
}
