package com.tencent.mm.plugin.finder.playlist;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.j8;
import com.tencent.mm.plugin.finder.feed.yx;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.f4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import wq4.ss0;

/* loaded from: classes2.dex */
public final class v1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f115573d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j8 f115574e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f115575f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x1 f115576g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ss0 f115577h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f115578i;

    public v1(c75.s0 s0Var, j8 j8Var, BaseFinderFeed baseFinderFeed, x1 x1Var, ss0 ss0Var, boolean z16) {
        this.f115573d = s0Var;
        this.f115574e = j8Var;
        this.f115575f = baseFinderFeed;
        this.f115576g = x1Var;
        this.f115577h = ss0Var;
        this.f115578i = z16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerUIC$onBindView$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c75.s0 s0Var = this.f115573d;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        f4 f4Var = (f4) zVar.a((AppCompatActivity) context).a(f4.class);
        j8 j8Var = this.f115574e;
        yx yxVar = j8Var instanceof yx ? (yx) j8Var : null;
        FinderHomeTabFragment finderHomeTabFragment = yxVar != null ? yxVar.f105315h : null;
        FinderPlayListDrawer finderPlayListDrawerC3 = this.f115576g.C3();
        BaseFinderFeed baseFinderFeed = this.f115575f;
        f4Var.K3(finderHomeTabFragment, baseFinderFeed, s0Var, finderPlayListDrawerC3);
        boolean z16 = true;
        int i17 = this.f115577h.getInteger(9) == 2 ? 2 : this.f115578i ? 1 : 0;
        x1 x1Var = this.f115576g;
        FinderItem feedObject = baseFinderFeed.getFeedObject();
        int adapterPosition = s0Var.getAdapterPosition();
        Context context2 = s0Var.f20431e;
        int iC = nk.c(context2 == null ? a3.f181960a : context2);
        Point pointB = nk.b(a3.f181960a);
        int i18 = pointB.x;
        int i19 = pointB.y;
        System.nanoTime();
        if (!oj.y() && !oj.Q() && !oj.A()) {
            z16 = false;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (z16) {
            i16 = i19 - iC;
        } else {
            if (i19 >= i18) {
                i18 = i19;
            }
            i16 = i18 - iC;
        }
        x1Var.F3(feedObject, i17, adapterPosition, (int) (i16 * eo2.a.f222480a.a(context2)), null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerUIC$onBindView$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
