package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes2.dex */
public final class d6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderInteractionSearchUI f104174d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6(FinderInteractionSearchUI finderInteractionSearchUI) {
        super(0);
        this.f104174d = finderInteractionSearchUI;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f104174d.findViewById(R.id.cgk);
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById;
        int i16 = R.id.g4h;
        LinearLayout linearLayout = (LinearLayout) q5.b.a(viewFindViewById, R.id.g4h);
        if (linearLayout != null) {
            i16 = R.id.im7;
            LinearLayout linearLayout2 = (LinearLayout) q5.b.a(viewFindViewById, R.id.im7);
            if (linearLayout2 != null) {
                i16 = R.id.kcj;
                TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.kcj);
                if (textView != null) {
                    i16 = R.id.lqa;
                    RecyclerView recyclerView = (RecyclerView) q5.b.a(viewFindViewById, R.id.lqa);
                    if (recyclerView != null) {
                        i16 = R.id.m6e;
                        FinderRefreshLayout finderRefreshLayout = (FinderRefreshLayout) q5.b.a(viewFindViewById, R.id.m6e);
                        if (finderRefreshLayout != null) {
                            i16 = R.id.oh8;
                            WxRecyclerView wxRecyclerView = (WxRecyclerView) q5.b.a(viewFindViewById, R.id.oh8);
                            if (wxRecyclerView != null) {
                                return new y32.s(relativeLayout, relativeLayout, linearLayout, linearLayout2, textView, recyclerView, finderRefreshLayout, wxRecyclerView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(i16)));
    }
}
