package w02;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.autogen.mmdata.rpt.MvCardActionReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.a8;
import f74.k8;
import gf5.vc0;
import java.util.ArrayList;
import pp2.fb;
import pp2.i9;
import tw4.u7;
import vz1.d2;
import vz1.o1;
import wq4.bm0;
import wq4.zk0;

/* loaded from: classes7.dex */
public class a0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f388120d;

    public a0(c0 c0Var) {
        this.f388120d = c0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        String str2;
        String str3;
        long j16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/listitem/FavMusicMvListItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean zB = eo.i.b();
        c0 c0Var = this.f388120d;
        if (!zB) {
            u7.k(c0Var.f388128c.f95260a, null);
            ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/listitem/FavMusicMvListItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (view.getTag() instanceof d2) {
            d2 d2Var = (d2) view.getTag();
            bm0 bm0Var = d2Var.field_favProto.f410836d;
            zk0 zk0VarG = o1.G(d2Var);
            if (zk0VarG == null) {
                m2.s("MicroMsg.FavBaseListItem", "data item is null", null);
                ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/listitem/FavMusicMvListItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            if (o1.f0(zk0VarG)) {
                m2.j("MicroMsg.FavBaseListItem", "same song, do release", null);
                MvCardActionReportStruct mvCardActionReportStruct = new MvCardActionReportStruct();
                mvCardActionReportStruct.f56549j = 2L;
                mvCardActionReportStruct.f56550k = 9L;
                ((a8) ((i9) bv4.n0.c(i9.class))).getClass();
                fb.b(mvCardActionReportStruct);
                ((k8) ((vj.i9) bv4.n0.c(vj.i9.class))).lb();
                c0.l(c0Var, null);
                str = "(Landroid/view/View;)V";
                str2 = "onClick";
            } else {
                if (!com.tencent.mm.sdk.platformtools.i9.SessionMusic.k(view.getContext(), null)) {
                    ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/listitem/FavMusicMvListItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                }
                int iC = o1.C(d2Var);
                m2.j("MicroMsg.FavBaseListItem", "favTingType = " + iC, null);
                if (!o1.D() || iC == o1.f387411f) {
                    String str4 = bm0Var.f395719w;
                    Boolean bool = Boolean.TRUE;
                    vc0 vc0Var = vc0.TingScene_UnDefined;
                    str = "(Landroid/view/View;)V";
                    str3 = "onClick";
                    j16 = 9;
                    o1.m0(zk0VarG, str4, bool, 1500, d2Var.field_id + "", Boolean.FALSE, null, null);
                } else {
                    String str5 = bm0Var.f395719w;
                    Boolean bool2 = Boolean.TRUE;
                    vc0 vc0Var2 = vc0.TingScene_UnDefined;
                    o1.n0(zk0VarG, str5, bool2, 1500, d2Var.field_id + "", iC);
                    str3 = "onClick";
                    str = "(Landroid/view/View;)V";
                    j16 = 9L;
                }
                c0.l(c0Var, (ImageView) view);
                MvCardActionReportStruct mvCardActionReportStruct2 = new MvCardActionReportStruct();
                mvCardActionReportStruct2.f56549j = 1L;
                mvCardActionReportStruct2.f56550k = j16;
                ((a8) ((i9) bv4.n0.c(i9.class))).getClass();
                fb.b(mvCardActionReportStruct2);
                str2 = str3;
            }
        } else {
            str = "(Landroid/view/View;)V";
            str2 = "onClick";
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/listitem/FavMusicMvListItem$1", "android/view/View$OnClickListener", str2, str);
    }
}
