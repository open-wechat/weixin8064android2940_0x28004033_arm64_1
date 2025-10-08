package dk1;

import android.app.Activity;
import android.content.Context;
import android.view.MenuItem;
import bu0.z;
import bv4.n0;
import com.tencent.mm.app.f7;
import com.tencent.mm.plugin.brandservice.ui.base.BrandServiceSortView;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.tools.u0;
import r53.i3;
import rg0.j1;
import tw4.t4;
import vj.o;
import vj.r6;

/* loaded from: classes7.dex */
public class f implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BrandServiceSortView f212081d;

    public f(BrandServiceSortView brandServiceSortView) {
        this.f212081d = brandServiceSortView;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        BrandServiceSortView brandServiceSortView = this.f212081d;
        if (x8.K0(brandServiceSortView.f88616w)) {
            m2.j("MicroMsg.BrandServiceSortView", "username is null or nil.", null);
            return;
        }
        if (menuItem.getItemId() == 0) {
            m2.j("MicroMsg.BrandServiceSortView", "Menu Item selected, pos(%d)", Integer.valueOf(i16));
            d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(brandServiceSortView.f88616w, true);
            o oVarB = z.b(brandServiceSortView.f88616w);
            Context context = brandServiceSortView.getContext();
            int groupId = menuItem.getGroupId();
            m2.j("MicroMsg.BrandServiceSortView", "showRemoveBizAlertDialog", null);
            if (oVarB == null || context == null || !(context instanceof Activity) || d3VarN == null) {
                m2.e("MicroMsg.BrandServiceSortView", "bizInfo(%s) or context(%s) or contact(%s) is null", oVarB, context, d3VarN);
                return;
            }
            r6 r6Var = (r6) n0.c(r6.class);
            g gVar = new g(brandServiceSortView, groupId);
            ((f7) r6Var).getClass();
            u0.b(oVarB, (Activity) context, d3VarN, false, gVar, 0);
        }
    }
}
