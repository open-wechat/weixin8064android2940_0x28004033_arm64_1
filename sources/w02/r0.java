package w02;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.autogen.mmdata.rpt.MvCardActionReportStruct;
import com.tencent.mm.plugin.fav.ui.fa;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.a8;
import gf5.vc0;
import java.util.ArrayList;
import pp2.fb;
import tw4.u7;
import vj.o6;
import vj.r9;
import vz1.d2;
import vz1.o1;
import wq4.bm0;
import wq4.zk0;

/* loaded from: classes7.dex */
public final class r0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ fa f388218d;

    /* renamed from: e */
    public final /* synthetic */ s0 f388219e;

    public r0(fa faVar, s0 s0Var) {
        this.f388218d = faVar;
        this.f388219e = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v16) {
        r0 r0Var;
        String str;
        String str2;
        String str3;
        String str4;
        s0 s0Var;
        String str5;
        long j16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(v16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/listitem/FavTingMusicListItem$musicController$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(v16, "v");
        if (!eo.i.b()) {
            u7.k(this.f388218d.f95260a, null);
            ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/listitem/FavTingMusicListItem$musicController$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (v16.getTag() instanceof d2) {
            Object tag = v16.getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.fav.api.FavItemInfo");
            d2 d2Var = (d2) tag;
            bm0 bm0Var = d2Var.field_favProto.f410836d;
            kotlin.jvm.internal.o.f(bm0Var, "getSourceItem(...)");
            zk0 zk0VarG = o1.G(d2Var);
            if (zk0VarG == null) {
                m2.s("MicroMsg.FavTingMusicListItem", "data item is null", null);
                ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/listitem/FavTingMusicListItem$musicController$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            String str6 = bm0Var.f395719w;
            Boolean bool = Boolean.TRUE;
            String listenId = o1.W(zk0VarG, str6, bool).d().getListenId();
            boolean zF0 = o1.f0(zk0VarG);
            s0 s0Var2 = this.f388219e;
            if (!zF0) {
                if (!i9.SessionMusic.k(v16.getContext(), null)) {
                    ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/listitem/FavTingMusicListItem$musicController$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                }
                r0Var = this;
                int iC = o1.C(d2Var);
                m2.j("MicroMsg.FavTingMusicListItem", "fav ting type = " + iC, null);
                if (!o1.D() || iC == o1.f387411f) {
                    str3 = "(Landroid/view/View;)V";
                    str4 = "onClick";
                    s0Var = s0Var2;
                    str5 = "getService(...)";
                    j16 = 9;
                    String str7 = bm0Var.f395719w;
                    vc0 vc0Var = vc0.TingScene_UnDefined;
                    o1.m0(zk0VarG, str7, bool, 1500, String.valueOf(d2Var.field_id), Boolean.FALSE, null, null);
                } else {
                    String str8 = bm0Var.f395719w;
                    vc0 vc0Var2 = vc0.TingScene_UnDefined;
                    s0Var = s0Var2;
                    str3 = "(Landroid/view/View;)V";
                    str4 = "onClick";
                    j16 = 9;
                    o1.n0(zk0VarG, str8, bool, 1500, d2Var.field_id + "", iC);
                    str5 = "getService(...)";
                }
                s0.l(s0Var, (ImageView) v16);
                bv4.m mVarC = bv4.n0.c(o6.class);
                kotlin.jvm.internal.o.f(mVarC, str5);
                if (o6.d7((o6) mVarC, listenId, null, null, 6, null) != r9.f383294e) {
                    MvCardActionReportStruct mvCardActionReportStruct = new MvCardActionReportStruct();
                    mvCardActionReportStruct.f56549j = 1L;
                    mvCardActionReportStruct.f56550k = j16;
                    ((a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).getClass();
                    fb.b(mvCardActionReportStruct);
                }
                str2 = str3;
                str = str4;
                ie0.a.h(r0Var, "com/tencent/mm/plugin/fav/ui/listitem/FavTingMusicListItem$musicController$1", "android/view/View$OnClickListener", str, str2);
            }
            m2.j("MicroMsg.FavTingMusicListItem", "same song, do release", null);
            bv4.m mVarC2 = bv4.n0.c(o6.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            if (o6.d7((o6) mVarC2, listenId, null, null, 6, null) != r9.f383294e) {
                MvCardActionReportStruct mvCardActionReportStruct2 = new MvCardActionReportStruct();
                mvCardActionReportStruct2.f56549j = 2L;
                mvCardActionReportStruct2.f56550k = 9L;
                ((a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).getClass();
                fb.b(mvCardActionReportStruct2);
            }
            bv4.m mVarC3 = bv4.n0.c(o6.class);
            kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
            o6.V9((o6) mVarC3, null, listenId, null, null, 13, null);
            s0.l(s0Var2, null);
            r0Var = this;
        } else {
            r0Var = this;
        }
        str2 = "(Landroid/view/View;)V";
        str = "onClick";
        ie0.a.h(r0Var, "com/tencent/mm/plugin/fav/ui/listitem/FavTingMusicListItem$musicController$1", "android/view/View$OnClickListener", str, str2);
    }
}
