package md2;

import android.content.Context;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import dz0.pa;
import dz0.qa;
import pp2.k9;
import qb2.nc;
import wq4.n85;

/* loaded from: classes.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ Context f304310d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.h0 f304311e;

    /* renamed from: f */
    public final /* synthetic */ BaseFinderFeed f304312f;

    /* renamed from: g */
    public final /* synthetic */ kotlin.jvm.internal.h0 f304313g;

    /* renamed from: h */
    public final /* synthetic */ FinderObject f304314h;

    /* renamed from: i */
    public final /* synthetic */ MenuItem f304315i;

    /* renamed from: m */
    public final /* synthetic */ String f304316m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(Context context, kotlin.jvm.internal.h0 h0Var, BaseFinderFeed baseFinderFeed, kotlin.jvm.internal.h0 h0Var2, FinderObject finderObject, MenuItem menuItem, String str) {
        super(1);
        this.f304310d = context;
        this.f304311e = h0Var;
        this.f304312f = baseFinderFeed;
        this.f304313g = h0Var2;
        this.f304314h = finderObject;
        this.f304315i = menuItem;
        this.f304316m = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String userName = (String) obj;
        kotlin.jvm.internal.o.g(userName, "userName");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "onClick onMenuItemSelect", null);
        Context context = this.f304310d;
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        BaseFinderFeed baseFinderFeed = this.f304312f;
        if (appCompatActivity != null) {
            n85 n85Var = (n85) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).da(context, 14, n85.class);
            if (n85Var != null) {
                n85Var.f405504h = ((com.tencent.mm.pluginsdk.forward.m) ((qo4.w1) this.f304313g.f292782d)).f178507e;
            }
            FinderItem finderItemA = FinderItem.Companion.a(this.f304314h, 16384);
            finderItemA.setShareScene(baseFinderFeed.getFeedObject().getShareScene());
            zd2.v0 v0Var = (zd2.v0) nc.f334681a.i(zd2.v0.class);
            finderItemA.setEcSource(v0Var != null ? v0Var.S2 : null);
            pa paVar = (pa) bv4.n0.c(pa.class);
            MenuItem menuItem = this.f304315i;
            kotlin.jvm.internal.o.d(menuItem);
            ((dz0.d2) paVar).Mc(appCompatActivity, userName, (tw4.h4) menuItem, finderItemA, new y1(baseFinderFeed, this.f304316m));
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = (com.tencent.mm.ui.widget.dialog.i1) this.f304311e.f292782d;
        if (i1Var != null) {
            i1Var.t();
        }
        qa qaVar = (qa) bv4.n0.c(qa.class);
        yc2.q1 q1Var = yc2.q1.f434306p;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((f12.a1) qaVar).hb(q1Var, baseFinderFeed, ((jz) ((k9) zVar.a((AppCompatActivity) context).c(k9.class))).J3());
        return oh5.f0.f319900a;
    }
}
