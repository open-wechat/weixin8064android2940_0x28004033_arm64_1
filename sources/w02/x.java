package w02;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.vc0;
import java.util.ArrayList;
import tw4.u7;
import vz1.d2;
import vz1.o1;
import wq4.bm0;
import wq4.zk0;

/* loaded from: classes7.dex */
public class x implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z f388237d;

    public x(z zVar) {
        this.f388237d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/listitem/FavMusicListItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean zB = eo.i.b();
        z zVar = this.f388237d;
        if (!zB) {
            u7.k(zVar.f388128c.f95260a, null);
            ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/listitem/FavMusicListItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (view.getTag() instanceof d2) {
            d2 d2Var = (d2) view.getTag();
            bm0 bm0Var = d2Var.field_favProto.f410836d;
            zk0 zk0VarG = o1.G(d2Var);
            if (zk0VarG == null) {
                m2.s("MicroMsg.FavBaseListItem", "data item is null", null);
                ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/listitem/FavMusicListItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            if (o1.f0(zk0VarG)) {
                m2.j("MicroMsg.FavBaseListItem", "same song, do release", null);
                iv0.m.j();
                z.l(zVar, null);
            } else {
                if (!i9.SessionMusic.k(view.getContext(), null)) {
                    ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/listitem/FavMusicListItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                }
                int iC = o1.C(d2Var);
                m2.j("MicroMsg.FavBaseListItem", "favTingType = " + iC, null);
                if (!o1.D() || iC == o1.f387411f) {
                    String str = bm0Var.f395719w;
                    Boolean bool = Boolean.TRUE;
                    vc0 vc0Var = vc0.TingScene_UnDefined;
                    o1.m0(zk0VarG, str, bool, 1500, d2Var.field_id + "", Boolean.FALSE, null, null);
                } else {
                    String str2 = bm0Var.f395719w;
                    Boolean bool2 = Boolean.TRUE;
                    vc0 vc0Var2 = vc0.TingScene_UnDefined;
                    o1.n0(zk0VarG, str2, bool2, 1500, d2Var.field_id + "", iC);
                }
                z.l(zVar, (ImageView) view);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/listitem/FavMusicListItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
