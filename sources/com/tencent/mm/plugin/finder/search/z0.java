package com.tencent.mm.plugin.finder.search;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.assist.r7;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class z0 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ BaseFinderFeed f118547d;

    /* renamed from: e */
    public final /* synthetic */ FinderFeedSearchUI f118548e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f118549f;

    public z0(BaseFinderFeed baseFinderFeed, FinderFeedSearchUI finderFeedSearchUI, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f118547d = baseFinderFeed;
        this.f118548e = finderFeedSearchUI;
        this.f118549f = i1Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws JSONException {
        BaseFinderFeed baseFinderFeed = this.f118547d;
        if (!baseFinderFeed.getFeedObject().checkIsEnableShare(102) || j42.i0.v(baseFinderFeed.getFeedObject().getFeedObject())) {
            return;
        }
        r7 r7Var = r7.f97042a;
        FinderFeedSearchUI finderFeedSearchUI = this.f118548e;
        AppCompatActivity context = finderFeedSearchUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        qo4.w1 w1Var = finderFeedSearchUI.Y;
        if (w1Var == null) {
            kotlin.jvm.internal.o.o("quickMenuHelper");
            throw null;
        }
        BaseFinderFeed baseFinderFeed2 = this.f118547d;
        kotlin.jvm.internal.o.d(g4Var);
        r7Var.d(context, w1Var, baseFinderFeed2, g4Var, this.f118549f);
    }
}
