package ko1;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheNewUI;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingDetailUI;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingNewUI;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes10.dex */
public final class p0 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CleanCacheNewUI f292361d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f292362e;

    public p0(CleanCacheNewUI cleanCacheNewUI, int i16) {
        this.f292361d = cleanCacheNewUI;
        this.f292362e = i16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws ClassNotFoundException {
        Class cls = i16 == 0 ? CleanChattingDetailUI.class : CleanChattingNewUI.class;
        CleanCacheNewUI cleanCacheNewUI = this.f292361d;
        Intent intent = new Intent(cleanCacheNewUI, (Class<?>) cls);
        j45.t.e(intent, true);
        Intent intentPutExtra = intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 3);
        int i17 = this.f292362e;
        Intent intentPutExtra2 = intentPutExtra.putExtra("isSent", i17 == -1);
        String str = cleanCacheNewUI.f90275n;
        if (str == null) {
            kotlin.jvm.internal.o.o("cleanSessionID");
            throw null;
        }
        Intent intentPutExtra3 = intentPutExtra2.putExtra("cleanSessionID", str).putExtra("totalSize", i17 == -1 ? cleanCacheNewUI.f90277p : cleanCacheNewUI.f90278q);
        kotlin.jvm.internal.o.f(intentPutExtra3, "putExtra(...)");
        int i18 = i17 == -1 ? 1 : 0;
        intentPutExtra3.putExtra("select", cleanCacheNewUI.f90281t[i18]);
        cleanCacheNewUI.startActivityForResult(intentPutExtra3, i18);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[4];
        ho1.k0 k0Var = cleanCacheNewUI.f90274m;
        if (k0Var == null) {
            kotlin.jvm.internal.o.o("session");
            throw null;
        }
        lVarArr[0] = new oh5.l("storage_manage_sessionid", k0Var.f263675b);
        String str2 = cleanCacheNewUI.f90275n;
        if (str2 == null) {
            kotlin.jvm.internal.o.o("cleanSessionID");
            throw null;
        }
        lVarArr[1] = new oh5.l("cache_remove_sessionid", str2);
        lVarArr[2] = new oh5.l("visual_view_type", Integer.valueOf(i16 == 0 ? 2 : 1));
        lVarArr[3] = new oh5.l("cache_visual_type", Integer.valueOf(i17 != -1 ? 2 : 1));
        ((kq1.a) vVar).yc("visual_view_selection", "view_clk", ph5.c1.j(lVarArr), 32903);
    }
}
