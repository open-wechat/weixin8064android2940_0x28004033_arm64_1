package md2;

import android.content.Context;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import dz0.na;
import dz0.qa;
import pp2.k9;
import qb2.nc;
import wq4.jp1;

/* loaded from: classes.dex */
public final class u1 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f304226d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f304227e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f304228f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f304229g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f304230h;

    public u1(Context context, BaseFinderFeed baseFinderFeed, String str, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.h0 h0Var2) {
        this.f304226d = context;
        this.f304227e = baseFinderFeed;
        this.f304228f = str;
        this.f304229g = h0Var;
        this.f304230h = h0Var2;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        Integer numValueOf = menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null;
        Context context = this.f304226d;
        BaseFinderFeed baseFinderFeed = this.f304227e;
        if (numValueOf != null && numValueOf.intValue() == 103) {
            bv4.m mVarC = bv4.n0.c(na.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            na.c4((na) mVarC, (MMActivity) context, this.f304227e, null, 0, 0, 28, null);
            cc5.a aVar = cc5.a.f22923a;
            jp1 liveInfo = baseFinderFeed.getFeedObject().getLiveInfo();
            aVar.a(String.valueOf(liveInfo != null ? Long.valueOf(liveInfo.getLong(0)) : null), String.valueOf(baseFinderFeed.getFeedObject().getFeedObject().getId()), baseFinderFeed.getFeedObject().getFeedObject().getUsername(), this.f304228f, "2", "0", (128 & 64) != 0 ? null : null, (128 & 128) != 0 ? "" : null);
            qa qaVar = (qa) bv4.n0.c(qa.class);
            yc2.q1 q1Var = yc2.q1.f434300m;
            AppCompatActivity activity = (AppCompatActivity) context;
            kotlin.jvm.internal.o.g(activity, "activity");
            ((f12.a1) qaVar).hb(q1Var, baseFinderFeed, ((jz) ((k9) d05.z.f207384a.a(activity).c(k9.class))).J3());
        } else if (numValueOf != null && numValueOf.intValue() == 102) {
            FinderItem finderItemA = FinderItem.Companion.a(baseFinderFeed.getFeedObject().getFeedObject(), 16384);
            finderItemA.setShareScene(baseFinderFeed.getFeedObject().getShareScene());
            zd2.v0 v0Var = (zd2.v0) nc.f334681a.i(zd2.v0.class);
            finderItemA.setEcSource(v0Var != null ? v0Var.S2 : null);
            Bundle bundle = new Bundle();
            qo4.w1 w1Var = (qo4.w1) this.f304230h.f292782d;
            bundle.putInt("quick_share_item_count", w1Var != null ? ((com.tencent.mm.pluginsdk.forward.m) w1Var).f178507e : 0);
            qa qaVar2 = (qa) bv4.n0.c(qa.class);
            yc2.q1 q1Var2 = yc2.q1.f434294i;
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((f12.a1) qaVar2).hb(q1Var2, baseFinderFeed, ((jz) ((k9) zVar.a((AppCompatActivity) context).c(k9.class))).J3());
            bv4.m mVarC2 = bv4.n0.c(na.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            na.E2((na) mVarC2, (MMActivity) context, finderItemA, bundle, 0, new t1(baseFinderFeed, this.f304228f), 8, null);
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = (com.tencent.mm.ui.widget.dialog.i1) this.f304229g.f292782d;
        if (i1Var != null) {
            i1Var.t();
        }
    }
}
