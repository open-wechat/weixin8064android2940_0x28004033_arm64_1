package com.tencent.mm.plugin.finder.convert;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.FinderLikeDrawer;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class c8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean[] f97498d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97499e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ od f97500f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f97501g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f97502h;

    public c8(boolean[] zArr, c75.s0 s0Var, od odVar, int i16, View view) {
        this.f97498d = zArr;
        this.f97499e = s0Var;
        this.f97500f = odVar;
        this.f97501g = i16;
        this.f97502h = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String str;
        boolean z16;
        int i16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$bindAwesomeLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean[] zArr = this.f97498d;
        if (zArr[0]) {
            zArr[0] = false;
        } else {
            xc3.r rVar = xc3.r.INSTANCE;
            rVar.m7("ce_feed_like", "<FeedLike>");
            rVar.r2("ce_feed_like", MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 65535));
            rVar.G9("ce_feed_like");
        }
        c75.s0 s0Var = this.f97499e;
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) s0Var.f20435i;
        boolean zB = j42.i0.b(baseFinderFeed.getFeedObject().getFeedObject());
        od odVar = this.f97500f;
        if (!zB) {
            odVar.D1(s0Var, baseFinderFeed);
            str = "forbid like";
        } else if (odVar.f98484f.b0()) {
            Context context = s0Var.f20431e;
            Activity activity = context instanceof Activity ? (Activity) context : null;
            FinderLikeDrawer finderLikeDrawer = activity != null ? (FinderLikeDrawer) activity.findViewById(R.id.edo) : null;
            kotlin.jvm.internal.o.d(finderLikeDrawer);
            FinderLikeDrawer.w(finderLikeDrawer, this.f97499e, baseFinderFeed.getFeedObject(), null, 0, null, null, 56, null);
            str = "open like in self scene";
        } else {
            odVar.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j16 = jElapsedRealtime - odVar.f98488m;
            if (!(41 <= j16 && j16 < 300) || (i16 = odVar.f98490o) >= 5) {
                odVar.f98490o = 0;
                z16 = true;
            } else {
                odVar.f98490o = i16 + 1;
                odVar.f98488m = jElapsedRealtime;
                z16 = false;
            }
            if (z16) {
                odVar.f98488m = SystemClock.elapsedRealtime();
                this.f97500f.f0(this.f97499e, 1, false, null, this.f97501g);
                str = "can like other";
            } else {
                str = "can't like other";
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "[onClickLike]:" + s0Var.getAdapterPosition() + " feedId:" + ah0.v.t(baseFinderFeed.getItemId()) + " res=" + str, null);
        h12.u uVar = h12.j0.f258004e;
        kotlin.jvm.internal.o.d(view);
        String strA = uVar.a(view, true);
        View view2 = this.f97502h;
        view2.announceForAccessibility(strA);
        view2.setContentDescription(uVar.a(view, false));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$bindAwesomeLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
