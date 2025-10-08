package md2;

import android.content.Context;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.z4;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import dz0.pa;
import dz0.qa;
import pp2.k9;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class q1 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f304163d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f304164e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f304165f;

    public q1(BaseFinderFeed baseFinderFeed, Context context, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f304163d = baseFinderFeed;
        this.f304164e = context;
        this.f304165f = i1Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws Resources.NotFoundException {
        boolean z16;
        String str;
        boolean z17;
        boolean z18;
        g42.d dVarR;
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.f46531yh);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.f47933f54);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        StringBuilder sb6 = new StringBuilder("lxl object Status: ");
        BaseFinderFeed baseFinderFeed = this.f304163d;
        sb6.append(baseFinderFeed.getFeedObject().getFeedObject().getObjectStatus());
        sb6.append(" isOnlySelfSee=");
        sb6.append(baseFinderFeed.getFeedObject().isOnlySelfSee());
        sb6.append(" isSelf=");
        sb6.append(j42.w.i(baseFinderFeed));
        sb6.append(" objectStatus:");
        sb6.append(baseFinderFeed.getFeedObject().getFeedObject().getObjectDesc());
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", sb6.toString(), null);
        boolean zIsOnlySelfSee = baseFinderFeed.getFeedObject().isOnlySelfSee();
        Context context = this.f304164e;
        if (zIsOnlySelfSee && j42.w.i(baseFinderFeed)) {
            pa paVar = (pa) bv4.n0.c(pa.class);
            p1 p1Var = new p1(g4Var, baseFinderFeed, context, this.f304165f);
            ((dz0.d2) paVar).getClass();
            kotlin.jvm.internal.o.g(context, "context");
            oh5.o oVarB = z4.f97245a.b(context, baseFinderFeed, 2, p1Var);
            String str2 = (String) oVarB.f319915d;
            string2 = (String) oVarB.f319916e;
            str = str2;
            z18 = true;
            z17 = true;
        } else {
            if (baseFinderFeed.getFeedObject().checkIsEnableShare(103)) {
                z16 = false;
            } else {
                j4 j4Var = j4.f304079a;
                string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f3v);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                z16 = true;
            }
            if (baseFinderFeed.getFeedObject().checkIsEnableShare(102)) {
                str = string;
                z17 = false;
            } else {
                j4 j4Var2 = j4.f304079a;
                String string3 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f3u);
                kotlin.jvm.internal.o.f(string3, "getString(...)");
                str = string3;
                z17 = true;
            }
            z18 = z16;
        }
        k4 k4Var = k4.f304092a;
        jp1 liveInfo = baseFinderFeed.getFeedObject().getLiveInfo();
        if (k4Var.p(liveInfo != null ? liveInfo.getInteger(55) : 0)) {
            g4Var.j(102, str, R.raw.finder_icons_filled_share, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.f35342m), z17);
            g4Var.j(103, string2, R.raw.bottomsheet_icon_moment, 0, z18);
            qa qaVar = (qa) bv4.n0.c(qa.class);
            yc2.r1 r1Var = yc2.r1.f434439m;
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            boolean z19 = context instanceof AppCompatActivity;
            if (!z19) {
                throw new IllegalStateException("Check failed.".toString());
            }
            AppCompatActivity appCompatActivity = (AppCompatActivity) context;
            ((f12.a1) qaVar).lb(r1Var, baseFinderFeed, ((jz) ((k9) zVar.a(appCompatActivity).c(k9.class))).J3());
            qa qaVar2 = (qa) bv4.n0.c(qa.class);
            yc2.r1 r1Var2 = yc2.r1.f434441n;
            if (!z19) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((f12.a1) qaVar2).lb(r1Var2, baseFinderFeed, ((jz) ((k9) zVar.a(appCompatActivity).c(k9.class))).J3());
        }
        k9 k9VarWc = ((dz0.d2) ((pa) bv4.n0.c(pa.class))).Wc(context);
        if (k9VarWc != null) {
            pa paVar2 = (pa) bv4.n0.c(pa.class);
            long itemId = baseFinderFeed.getItemId();
            int i16 = ((jz) k9VarWc).f126830m;
            ((dz0.d2) paVar2).getClass();
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).Ca(itemId, i16);
        }
        k9 k9VarWc2 = ((dz0.d2) ((pa) bv4.n0.c(pa.class))).Wc(context);
        if (k9VarWc2 == null || (dVarR = k9.R(k9VarWc2, 0, 1, null)) == null) {
            return;
        }
        dVarR.a(new g42.a(16, baseFinderFeed.getItemId()));
    }
}
