package rf3;

import android.view.MenuItem;
import androidx.recyclerview.widget.c2;
import c75.s0;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import pb3.t0;
import tw4.t4;

/* loaded from: classes.dex */
public final class l implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f344953d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f344954e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s0 f344955f;

    public l(o oVar, h hVar, s0 s0Var) {
        this.f344953d = oVar;
        this.f344954e = hVar;
        this.f344955f = s0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        MvvmList mvvmList;
        di5.l lVar = this.f344953d.f344964f;
        h hVar = this.f344954e;
        lVar.invoke(hVar);
        c2 c2Var = this.f344955f.f20432f;
        t0 t0Var = c2Var instanceof t0 ? (t0) c2Var : null;
        if (t0Var == null || (mvvmList = t0Var.H) == null) {
            return;
        }
        mvvmList.t(hVar);
    }
}
