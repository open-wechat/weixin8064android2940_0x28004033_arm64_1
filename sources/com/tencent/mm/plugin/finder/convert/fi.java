package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.plugin.finder.feed.yx;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import java.util.Map;
import wq4.af2;
import wq4.al2;

/* loaded from: classes2.dex */
public final class fi implements com.tencent.mm.plugin.finder.view.r9 {

    /* renamed from: d */
    public final /* synthetic */ ji f97785d;

    /* renamed from: e */
    public final /* synthetic */ af2 f97786e;

    public fi(ji jiVar, af2 af2Var) {
        this.f97785d = jiVar;
        this.f97786e = af2Var;
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void f2(int i16, int i17, int i18, int i19) {
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void i(int i16, int i17, int i18, int i19) {
        xm2.o9 o9Var;
        String string;
        sf2.l1 l1Var;
        ji jiVar = this.f97785d;
        com.tencent.mm.plugin.finder.feed.j8 j8Var = jiVar.f98099f;
        yx yxVar = j8Var instanceof yx ? (yx) j8Var : null;
        Integer numValueOf = yxVar != null ? Integer.valueOf(yxVar.f105321p) : null;
        Object obj = jiVar.C;
        Object tag = obj != null ? ((View) obj).getTag() : null;
        dh dhVar = tag instanceof dh ? (dh) tag : null;
        Integer numValueOf2 = dhVar != null ? Integer.valueOf(dhVar.f97633d) : null;
        String str = jiVar.f98101h;
        StringBuilder sb6 = new StringBuilder("onFragmentChange placeHold type=");
        af2 af2Var = this.f97786e;
        sb6.append(af2Var.getInteger(2));
        sb6.append(" from=");
        sb6.append(i16);
        sb6.append(" to=");
        sb6.append(i17);
        sb6.append(",fromType=");
        sb6.append(i18);
        sb6.append(" toType=");
        sb6.append(i19);
        sb6.append(",presentTabType=");
        sb6.append(numValueOf);
        sb6.append(",targetTabType=");
        sb6.append(numValueOf2);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        int integer = af2Var.getInteger(2);
        if (integer == 2 || integer == 6) {
            if (numValueOf2 != null && i19 == numValueOf2.intValue()) {
                Object obj2 = jiVar.C;
                Object tag2 = obj2 != null ? ((View) obj2).getTag() : null;
                dh dhVar2 = tag2 instanceof dh ? (dh) tag2 : null;
                if (dhVar2 == null || (l1Var = dhVar2.f97630a) == null) {
                    com.tencent.mm.sdk.platformtools.m2.e(jiVar.f98101h, "removeItem " + af2Var.getInteger(2) + " but holderFeed is null!", null);
                    xm2.o9 o9Var2 = jiVar.C;
                    if (o9Var2 != null) {
                        ((FinderThumbPlayerProxy) o9Var2).pause();
                    }
                } else {
                    jiVar.A(af2Var.getInteger(2) + "_onFragmentChange", l1Var, ch.f97521e);
                    jiVar.z();
                }
            } else if ((numValueOf == null || i19 != numValueOf.intValue()) && (o9Var = jiVar.C) != null) {
                ((FinderThumbPlayerProxy) o9Var).pause();
            }
            Map map = jiVar.f98115y;
            if (map != null) {
                MMActivity context = jiVar.f98099f.getF115726d();
                kotlin.jvm.internal.o.g(context, "context");
                jz jzVar = (jz) d05.z.f207384a.a(context).a(jz.class);
                al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
                if (al2VarJ3 == null || (string = al2VarJ3.getString(2)) == null) {
                    string = "";
                }
                map.put("finder_tab_context_id", string);
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).gc("lead_to_rec_card", "view_clk", map, 1, false);
            }
            jiVar.f98115y = null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void l(boolean z16, int i16, FinderHomeTabFragment fragment) {
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void onPageScrolled(int i16, float f16, int i17) {
    }
}
