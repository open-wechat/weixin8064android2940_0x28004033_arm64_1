package h52;

import android.view.MenuItem;
import b45.d0;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.pluginsdk.model.x1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.y1;
import ds2.b0;
import tb0.p0;
import tw4.t4;
import vz1.d4;
import wk5.n0;

/* loaded from: classes3.dex */
public final class c implements t4 {

    /* renamed from: d */
    public final /* synthetic */ i f259118d;

    public c(i iVar) {
        this.f259118d = iVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        i iVar = this.f259118d;
        if (itemId == 1) {
            String str = iVar.f259126b;
            if (n0.K(str)) {
                m2.s("FinderCommentImageMenu", "share image to friend fail, imgPath is blank", null);
                return;
            }
            if (y1.c(str)) {
                return;
            }
            bv4.m mVarC = bv4.n0.c(b0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ey4.a aVar = new ey4.a();
            aVar.s(str);
            ds2.r rVar = new ds2.r();
            rVar.f215816a = true;
            rVar.f215819d.f215830a = 9;
            bv4.m mVarC2 = bv4.n0.c(b0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            ((d0) ((b0) mVarC2)).da(iVar.f259125a, aVar, rVar);
            return;
        }
        if (itemId != 3) {
            if (itemId != 6) {
                return;
            }
            String str2 = iVar.f259126b;
            if (n0.K(str2)) {
                m2.e("FinderCommentImageMenu", "gotoCircleToSearchUI curFilename is blank", null);
                return;
            }
            bv4.m mVarC3 = bv4.n0.c(p0.class);
            kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
            ((sb0.e) ((p0) mVarC3)).aa(iVar.f259125a, 3, 2, str2);
            return;
        }
        BaseMvvmActivity baseMvvmActivityA = lb3.a.a(iVar.f259125a);
        if (baseMvvmActivityA == null) {
            m2.e("FinderCommentImageMenu", "favImage failed: activity is null", null);
            return;
        }
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        bv4.m mVarC4 = bv4.n0.c(d4.class);
        kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
        x1.g(doFavoriteEvent, 1, iVar.f259126b);
        dl.d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212565i = baseMvvmActivityA;
        d4Var.f212569m = 32;
        doFavoriteEvent.e();
    }
}
