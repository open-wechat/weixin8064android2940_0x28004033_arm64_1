package at;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.feature.appmsg.ui.RecordDetailUI;
import com.tencent.mm.pluginsdk.model.x1;
import com.tencent.mm.pluginsdk.model.y1;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.widget.dialog.a0;
import com.tencent.mm.ui.widget.dialog.g0;
import kotlin.jvm.internal.o;
import rg0.j1;
import tw4.t4;
import vz1.d4;

/* loaded from: classes7.dex */
public final class f implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordDetailUI f9026d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f9027e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ rs.f f9028f;

    public f(RecordDetailUI recordDetailUI, i8 i8Var, rs.f fVar) {
        this.f9026d = recordDetailUI;
        this.f9027e = i8Var;
        this.f9028f = fVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        RecordDetailUI recordDetailUI = this.f9026d;
        if (itemId != 1) {
            if (itemId != 2) {
                return;
            }
            DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
            d4 d4Var = (d4) n0.c(d4.class);
            rs.f fVar = this.f9028f;
            long jP = fVar.p();
            String strT = fVar.t();
            ((y1) d4Var).getClass();
            x1.j(doFavoriteEvent, jP, strT);
            dl.d4 d4Var2 = doFavoriteEvent.f51437g;
            d4Var2.f212569m = 9;
            d4Var2.f212565i = recordDetailUI;
            doFavoriteEvent.e();
            return;
        }
        Object objL = j1.u().d().l(327714, Boolean.FALSE);
        Boolean bool = Boolean.TRUE;
        boolean zB = o.b(objL, bool);
        i8 i8Var = this.f9027e;
        if (zB) {
            RecordDetailUI.L6(recordDetailUI, i8Var);
            return;
        }
        j1.u().d().w(327714, bool);
        AppCompatActivity context = recordDetailUI.getContext();
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.f198335s = recordDetailUI.getResources().getString(R.string.o3l);
        aVar.f198315a = recordDetailUI.getResources().getString(R.string.f46545yv);
        aVar.f198338v = c05.b.a(context).getString(R.string.f48130fz1);
        aVar.E = new e(recordDetailUI, i8Var);
        g0 g0Var = new g0(context, R.style.f50314wd);
        g0Var.e(aVar);
        a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        g0Var.show();
    }
}
