package p62;

import android.app.Activity;
import android.view.MenuItem;
import com.tencent.mm.R;
import wq4.rv1;

/* loaded from: classes.dex */
public final class q7 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l8 f325087d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f325088e;

    public q7(l8 l8Var, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f325087d = l8Var;
        this.f325088e = i1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String string;
        int itemId = menuItem.getItemId();
        l8 l8Var = this.f325087d;
        if (itemId == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNoticeQRCodeUIC", "CHOICE_ALBUM_SET pick", null);
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            Activity context = l8Var.getContext();
            ((i70.e) oVar).getClass();
            com.tencent.mm.pluginsdk.ui.tools.g7.e(context, 1000, 9, 0, null, false);
        } else if (itemId == 2) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNoticeQRCodeUIC", "CHOICE_ALBUM_DEL_IMG pick", null);
            l8Var.h4("");
            bv4.m mVarC = bv4.n0.c(pp2.qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.t2 t2Var = yc2.t2.f434542q;
            rv1 rv1Var = l8Var.f324936s1.f325028b;
            pp2.qa.fb(qaVar, t2Var, "", (rv1Var == null || (string = rv1Var.getString(3)) == null) ? "" : string, null, 8, null);
        }
        l8Var.U3().setIconColor(l8Var.getContext().getResources().getColor(R.color.aby));
        this.f325088e.t();
    }
}
