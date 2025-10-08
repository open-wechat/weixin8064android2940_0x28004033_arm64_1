package b93;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Bitmap;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;

/* loaded from: classes9.dex */
public final class j implements c93.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f13409a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f13410b;

    public j(v vVar, boolean z16) {
        this.f13409a = vVar;
        this.f13410b = z16;
    }

    @Override // c93.d
    public void c(Bitmap bitmap, int i16) {
        m2.j("MicroMsg.PageMultiTaskHelper", "transform to float ball animation end ,way:" + i16, null);
        x3.i(new i(this.f13409a, this.f13410b, bitmap), 150L);
    }

    @Override // c93.d
    public void e(Bitmap bitmap, boolean z16, int i16) {
        v vVar = this.f13409a;
        f fVar = vVar.f13445r;
        if (fVar != null) {
            c93.c.f(fVar, vVar.f13397a, null, 2, null);
        }
        m2.j("MicroMsg.PageMultiTaskHelper", "transform to float ball animation start, isSwipeBack:" + z16 + ", way:" + i16, null);
        c93.d dVar = vVar.f13437j;
        if (dVar != null) {
            c93.d.d(dVar, bitmap, z16, 0, 4, null);
        }
        vVar.f13444q = vVar.f();
    }

    @Override // c93.d
    public void f(int i16) throws Resources.NotFoundException {
        Activity activity;
        Resources resources;
        String string = null;
        m2.j("MicroMsg.PageMultiTaskHelper", "transform to float ball animation cancel, way:" + i16, null);
        v vVar = this.f13409a;
        s83.c cVar = vVar.f13431d;
        vVar.l(vVar.P(cVar != null ? cVar.getBitmap() : null, vVar.f()), true);
        f fVar = vVar.f13445r;
        if (fVar != null) {
            x3.h(new h93.j((h93.l) fVar, false, false, null));
        }
        boolean z16 = this.f13410b;
        s83.c cVar2 = vVar.f13431d;
        if (!z16 && vVar.f13448u) {
            if (cVar2 != null) {
                cVar2.k(true, vVar);
                return;
            }
            return;
        }
        if (vVar.f13448u || !vVar.T()) {
            return;
        }
        if ((cVar2 != null ? cVar2.getActivity() : null) != null) {
            Activity activity2 = cVar2 != null ? cVar2.getActivity() : null;
            int i17 = c4.f198366n;
            b4 b4Var = new b4(activity2);
            if (cVar2 != null && (activity = cVar2.getActivity()) != null && (resources = activity.getResources()) != null) {
                string = resources.getString(R.string.o0y);
            }
            b4Var.f198353c = string;
            b4Var.b(R.raw.check_mark_regular);
            b4Var.c();
        }
    }
}
