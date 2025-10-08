package y62;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.feature.textstatus.StatusThirdShareFeatureService;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import wq4.jp1;
import wq4.wf1;

/* loaded from: classes9.dex */
public final class uq implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ er f431931d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f431932e;

    public uq(er erVar, String str) {
        this.f431931d = erVar;
        this.f431932e = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        wf1 wf1Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LivePromoteBannerController$showFestivalStatusHalf$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        er erVar = this.f431931d;
        com.tencent.mm.plugin.finder.view.w2 w2Var = erVar.R;
        if (w2Var != null) {
            w2Var.h();
        }
        FinderObject finderObject = ((zd2.v0) erVar.business(zd2.v0.class)).f444180m;
        String string = null;
        if (finderObject != null) {
            ux1.i iVar = ux1.o.f376758a;
            String username = ((zd2.v0) erVar.business(zd2.v0.class)).f444185n;
            if (username == null && (username = finderObject.getUsername()) == null) {
                username = "";
            }
            ux1.o.f376763f = username;
            FinderItem finderItemA = FinderItem.Companion.a(finderObject, 16384);
            finderItemA.setEcSource(((zd2.v0) erVar.business(zd2.v0.class)).S2);
            zd2.v0 v0Var = (zd2.v0) erVar.business(zd2.v0.class);
            if (v0Var != null) {
                v0Var.E1 = false;
            }
            dz0.na naVar = (dz0.na) bv4.n0.c(dz0.na.class);
            ViewGroup viewGroup = erVar.f430556J;
            Context context = viewGroup != null ? viewGroup.getContext() : null;
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            AppCompatActivity appCompatActivity = (AppCompatActivity) context;
            sf2.f1 f1Var = new sf2.f1(finderItemA);
            Bundle bundle = new Bundle();
            bundle.putString("FINDER_LIVE_SHARE_KEY_STATUS_VERIFY", ((zd2.v0) erVar.business(zd2.v0.class)).P3);
            ((com.tencent.mm.plugin.finder.assist.j0) naVar).getClass();
            if (j42.i0.c(f1Var.getFeedObject().getFeedObject()) && j42.i0.e(f1Var.getFeedObject().getFeedObject())) {
                StringBuilder sb6 = new StringBuilder("share finderObject ");
                sb6.append(f1Var.getFeedObject().getId());
                sb6.append(' ');
                FinderObject feedObject = f1Var.getFeedObject().getFeedObject();
                sb6.append(feedObject != null ? Integer.valueOf(feedObject.getForward_style()) : null);
                sb6.append(" to status,liveId:");
                jp1 liveInfo = f1Var.getFeedObject().getLiveInfo();
                sb6.append(liveInfo != null ? Long.valueOf(liveInfo.getLong(0)) : null);
                sb6.append(",desc:");
                sb6.append(f1Var.getFeedObject().getDescription());
                sb6.append(",liveStatus:");
                jp1 liveInfo2 = f1Var.getFeedObject().getLiveInfo();
                sb6.append(liveInfo2 != null ? Integer.valueOf(liveInfo2.getInteger(2)) : null);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareManager", sb6.toString(), null);
                ((q90.z4) ((r90.s4) bv4.n0.c(r90.s4.class))).getClass();
                SnsMethodCalculate.markStartTimeMs("createSnsFinderShareLive", "com.tencent.mm.feature.sns.SnsShareObjectService");
                tv0.h hVar = new tv0.h();
                SnsMethodCalculate.markEndTimeMs("createSnsFinderShareLive", "com.tencent.mm.feature.sns.SnsShareObjectService");
                hVar.e(f1Var.getFeedObject().getFinderLive());
                String string2 = bundle.getString("FINDER_LIVE_SHARE_KEY_STATUS_VERIFY");
                ArrayList arrayList2 = new ArrayList();
                e64.j0 j0Var = new e64.j0();
                j0Var.f219189d = "2";
                j0Var.f219191f = hVar.a();
                arrayList2.add(j0Var);
                s44.c1 c1Var = new s44.c1();
                String str = this.f431932e;
                if (str == null || str.length() == 0) {
                    c1Var.b("1020");
                } else {
                    c1Var.b(str);
                }
                c1Var.g(appCompatActivity.getResources().getString(R.string.dew, hVar.b().getString(3)));
                c1Var.f("live_player@inner");
                String string3 = hVar.b().getString(0);
                c1Var.d(string3 != null ? string3 : "");
                s44.d1 d1Var = c1Var.f351811a;
                d1Var.f218980d.E = 4;
                c1Var.h(string2);
                c1Var.c(arrayList2);
                ((StatusThirdShareFeatureService) ((ja0.g0) bv4.n0.c(ja0.g0.class))).ma(appCompatActivity, 1008, d1Var);
            } else {
                String string4 = appCompatActivity.getString(R.string.exu);
                kotlin.jvm.internal.o.f(string4, "getString(...)");
                j42.a1.x(appCompatActivity, string4);
            }
        }
        c75.c cVar = erVar.f430562r;
        qb2.h hVar2 = cVar instanceof qb2.h ? (qb2.h) cVar : null;
        if (hVar2 != null && (wf1Var = hVar2.f334419h) != null) {
            string = wf1Var.getString(0);
        }
        erVar.g4(erVar.X3(string, 7));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LivePromoteBannerController$showFestivalStatusHalf$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
