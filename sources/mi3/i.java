package mi3;

import android.content.pm.PackageManager;
import android.view.MenuItem;
import com.tencent.mm.ui.widget.dialog.i1;
import java.security.NoSuchAlgorithmException;
import kotlin.jvm.internal.c0;
import tw4.t4;

/* loaded from: classes13.dex */
public final class i implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f305525d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f305526e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i1 f305527f;

    public i(c0 c0Var, l lVar, i1 i1Var) {
        this.f305525d = c0Var;
        this.f305526e = lVar;
        this.f305527f = i1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        int itemId = menuItem.getItemId();
        l lVar = this.f305526e;
        c0 c0Var = this.f305525d;
        i1 i1Var = this.f305527f;
        if (itemId == 0) {
            c0Var.f292771d = false;
            lVar.c(true);
            yi3.h.f437076a.j(1L);
            i1Var.t();
            return;
        }
        if (itemId == 1) {
            c0Var.f292771d = false;
            lVar.f();
            yi3.h.f437076a.j(2L);
            i1Var.t();
            return;
        }
        if (itemId != 2) {
            i1Var.t();
            return;
        }
        c0Var.f292771d = false;
        lVar.d();
        yi3.h.f437076a.j(4L);
        i1Var.t();
    }
}
