package a15;

import android.app.Activity;
import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.pluginsdk.model.x1;
import com.tencent.mm.pluginsdk.model.y1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import tw4.t4;
import vz1.d4;

/* loaded from: classes6.dex */
public final class j0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p35.h f626d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f627e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p35.j f628f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Activity f629g;

    public j0(p35.h hVar, a1 a1Var, p35.j jVar, Activity activity) {
        this.f626d = hVar;
        this.f627e = a1Var;
        this.f628f = jVar;
        this.f629g = activity;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String str = this.f626d.f324116k2;
        if (str == null) {
            m2.e(a1.f577r, "image is null", null);
            return;
        }
        int itemId = menuItem.getItemId();
        Activity activity = this.f629g;
        a1 a1Var = this.f627e;
        if (itemId == 1) {
            m2.j(a1.f577r, "shareToFriend onClick", null);
            a1Var.getClass();
            ey4.a aVar = new ey4.a();
            aVar.s(str);
            aVar.t(this.f628f.a());
            ds2.r rVar = new ds2.r();
            rVar.f215816a = true;
            rVar.f215817b = 1;
            rVar.f215818c = a1Var;
            ((b45.d0) ((ds2.b0) bv4.n0.c(ds2.b0.class))).da(activity, aVar, rVar);
            return;
        }
        if (itemId == 2) {
            String str2 = a1.f577r;
            m2.j(str2, "shareToSns onClick", null);
            a1Var.getClass();
            Intent intent = new Intent();
            intent.putExtra("Ksnsupload_source", 1);
            intent.putExtra("need_result", true);
            intent.putExtra("Ksnsupload_type", 0);
            intent.putExtra("sns_kemdia_path", str);
            if (activity instanceof MMFragmentActivity) {
                oq4.l.x((MMFragmentActivity) activity, ".plugin.sns.ui.SnsUploadUI", intent, 2, a1Var);
                return;
            } else {
                m2.s(str2, "shareToSns, context is not MMFragmentActivity, drop \"Hide when success\" logic", null);
                oq4.l.n(activity, "sns", ".ui.SnsUploadUI", intent, 2);
                return;
            }
        }
        if (itemId != 3) {
            return;
        }
        m2.j(a1.f577r, "saveToFav onClick, imagePath: ".concat(str), null);
        a1Var.getClass();
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        ((y1) ((d4) bv4.n0.c(d4.class))).getClass();
        x1.g(doFavoriteEvent, 6, str);
        doFavoriteEvent.f51437g.f212569m = 47;
        if (!doFavoriteEvent.e()) {
            co.a.makeText(a3.f181960a, activity.getResources().getString(R.string.nd6), 1).show();
            return;
        }
        co.a.makeText(a3.f181960a, activity.getResources().getString(R.string.c9o), 1).show();
        p35.h hVar = a1Var.f580e;
        if (hVar != null) {
            hVar.t();
        }
        a1Var.f580e = null;
    }
}
