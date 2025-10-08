package com.tencent.mm.plugin.finder.convert;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class uc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean[] f98999d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ od f99000e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f99001f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99002g;

    public uc(boolean[] zArr, od odVar, BaseFinderFeed baseFinderFeed, c75.s0 s0Var) {
        this.f98999d = zArr;
        this.f99000e = odVar;
        this.f99001f = baseFinderFeed;
        this.f99002g = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshStar$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean[] zArr = this.f98999d;
        if (zArr[0]) {
            zArr[0] = false;
        } else {
            xc3.r rVar = xc3.r.INSTANCE;
            rVar.m7("ce_feed_fav", "<FeedFav>");
            rVar.r2("ce_feed_fav", MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 65535));
            rVar.G9("ce_feed_fav");
        }
        od odVar = this.f99000e;
        boolean zB0 = odVar.f98484f.b0();
        BaseFinderFeed baseFinderFeed = this.f99001f;
        c75.s0 s0Var = this.f99002g;
        if (!zB0) {
            jm2.o oVar = jm2.o.f281160e;
            jm2.o.f281160e.c(baseFinderFeed.getFeedObject().getFeedObject());
            odVar.K(s0Var, null, 0);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "[onClickStar]: " + s0Var.getAdapterPosition() + " feedId:" + ah0.v.t(baseFinderFeed.getItemId()) + " isSelfScene:" + odVar.f98484f.b0(), null);
        if (((Number) a20.f118939a.H().p()).intValue() != 1) {
            odVar.D(s0Var, false);
        }
        h12.u uVar = h12.j0.f258004e;
        kotlin.jvm.internal.o.d(view);
        view.announceForAccessibility(uVar.d(view, true));
        view.setContentDescription(uVar.d(view, false));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshStar$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
