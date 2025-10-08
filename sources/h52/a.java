package h52;

import android.content.res.Resources;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.MMActivity;
import rg0.j1;
import tb0.p0;
import tw4.g4;
import tw4.o4;
import vj.w6;

/* loaded from: classes3.dex */
public final class a implements o4 {

    /* renamed from: d */
    public final /* synthetic */ i f259116d;

    public a(i iVar) {
        this.f259116d = iVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) throws Resources.NotFoundException {
        g4Var.clear();
        i iVar = this.f259116d;
        String string = iVar.f259125a.getString(R.string.jdx);
        Object obj = u3.j.f369215a;
        MMActivity mMActivity = iVar.f259125a;
        int i16 = R.color.m;
        g4Var.h(1, string, R.raw.icons_filled_share, u3.f.a(mMActivity, R.color.m));
        g4Var.h(3, mMActivity.getString(R.string.hjg), R.raw.bottomsheet_icon_fav, 0);
        if (((w6) j1.s(w6.class)).isTeenMode()) {
            return;
        }
        bv4.m mVarC = n0.c(p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        String strGa = ((sb0.e) ((p0) mVarC)).ga(3, 2);
        bv4.m mVarC2 = n0.c(p0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        int iFa = ((sb0.e) ((p0) mVarC2)).fa(3, 2);
        bv4.m mVarC3 = n0.c(p0.class);
        kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
        Resources resources = a3.f181960a.getResources();
        int iFa2 = ((sb0.e) ((p0) mVarC3)).fa(3, 2);
        if (iFa2 != R.raw.icons_filled_image_recognize_logo) {
            i16 = iFa2 == R.raw.icons_filled_search_logo ? R.color.ac : R.color.an;
        }
        g4Var.h(6, strGa, iFa, resources.getColor(i16));
    }
}
