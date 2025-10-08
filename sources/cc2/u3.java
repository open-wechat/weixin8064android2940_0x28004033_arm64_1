package cc2;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveBizListUI;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import qb2.dd;
import qb2.nc;

/* loaded from: classes3.dex */
public final class u3 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v3 f22674d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p8 f22675e;

    public u3(v3 v3Var, p8 p8Var) {
        this.f22674d = v3Var;
        this.f22675e = p8Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        d7 d7Var;
        com.tencent.mm.plugin.finder.live.plugin.s9 s9Var;
        nc ncVar = nc.f334681a;
        tb2.e eVar = nc.E;
        if (eVar != null) {
            Integer numValueOf = menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null;
            v3 v3Var = this.f22674d;
            int i17 = v3Var.f22699j;
            p8 p8Var = this.f22675e;
            if (numValueOf != null && numValueOf.intValue() == i17) {
                v3.A(v3Var);
                if (ncVar.k(eVar) != null) {
                    MMActivity context = p8Var.f22521d;
                    kotlin.jvm.internal.o.g(context, "context");
                    Intent intent = new Intent();
                    intent.putExtra("key_media_type", 2);
                    intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 4);
                    oq4.l.v(context, "com.tencent.mm.pluginsdk.ui.tools.FileSelectorUI", intent, 3);
                }
                com.tencent.mm.ui.widget.dialog.i1 i1Var = v3Var.f22703n;
                if (i1Var != null) {
                    i1Var.t();
                    return;
                }
                return;
            }
            if (numValueOf != null && numValueOf.intValue() == 0) {
                v3.A(v3Var);
                if (ncVar.k(eVar) != null) {
                    MMActivity context2 = p8Var.f22521d;
                    kotlin.jvm.internal.o.g(context2, "context");
                    Intent intent2 = new Intent();
                    intent2.putExtra("key_media_type", 2);
                    intent2.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 4);
                    oq4.l.v(context2, "com.tencent.mm.pluginsdk.ui.tools.FileSelectorUI", intent2, 1);
                }
                com.tencent.mm.ui.widget.dialog.i1 i1Var2 = v3Var.f22703n;
                if (i1Var2 != null) {
                    i1Var2.t();
                    return;
                }
                return;
            }
            if (numValueOf != null && numValueOf.intValue() == v3Var.f22700k) {
                v3.A(v3Var);
                dd ddVarK = ncVar.k(eVar);
                if (ddVarK != null) {
                    ((qb2.e4) ddVarK).T(p8Var.f22521d, 4);
                }
                com.tencent.mm.ui.widget.dialog.i1 i1Var3 = v3Var.f22703n;
                if (i1Var3 != null) {
                    i1Var3.t();
                    return;
                }
                return;
            }
            if (numValueOf != null && numValueOf.intValue() == v3Var.f22697h) {
                v3.A(v3Var);
                dd ddVarK2 = ncVar.k(eVar);
                if (ddVarK2 != null) {
                    ((qb2.e4) ddVarK2).T(p8Var.f22521d, 2);
                }
                com.tencent.mm.ui.widget.dialog.i1 i1Var4 = v3Var.f22703n;
                if (i1Var4 != null) {
                    i1Var4.t();
                    return;
                }
                return;
            }
            if (numValueOf != null && numValueOf.intValue() == v3Var.f22698i) {
                e8 e8Var = p8Var.f22525f;
                if (e8Var != null && (d7Var = e8Var.f22200a) != null && (s9Var = (com.tencent.mm.plugin.finder.live.plugin.s9) ((m8) d7Var).f22446a.E3(com.tencent.mm.plugin.finder.live.plugin.s9.class)) != null) {
                    s9Var.D1();
                }
                com.tencent.mm.ui.widget.dialog.i1 i1Var5 = v3Var.f22703n;
                if (i1Var5 != null) {
                    i1Var5.t();
                    return;
                }
                return;
            }
            if (numValueOf != null && numValueOf.intValue() == v3Var.f22701l) {
                v3.z(v3Var);
                Intent intent3 = new Intent(p8Var.f22521d, (Class<?>) FinderLiveBizListUI.class);
                MMActivity mMActivity = p8Var.f22521d;
                kotlin.jvm.internal.o.e(mMActivity, "null cannot be cast to non-null type android.app.Activity");
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(5);
                arrayList.add(intent3);
                Collections.reverse(arrayList);
                ie0.a.k(mMActivity, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorScreenShareOption$menuItemClickListener$1", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
                com.tencent.mm.ui.widget.dialog.i1 i1Var6 = v3Var.f22703n;
                if (i1Var6 != null) {
                    i1Var6.t();
                    return;
                }
                return;
            }
            if (numValueOf != null && numValueOf.intValue() == v3Var.f22702m) {
                v3.z(v3Var);
                Intent intent4 = new Intent(p8Var.f22521d, (Class<?>) FinderLiveBizListUI.class);
                MMActivity mMActivity2 = p8Var.f22521d;
                kotlin.jvm.internal.o.e(mMActivity2, "null cannot be cast to non-null type android.app.Activity");
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(5);
                arrayList2.add(intent4);
                Collections.reverse(arrayList2);
                ie0.a.k(mMActivity2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorScreenShareOption$menuItemClickListener$1", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
                com.tencent.mm.ui.widget.dialog.i1 i1Var7 = v3Var.f22703n;
                if (i1Var7 != null) {
                    i1Var7.t();
                }
            }
        }
    }
}
