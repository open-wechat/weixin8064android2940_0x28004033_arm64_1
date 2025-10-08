package ta0;

import android.graphics.Bitmap;
import android.view.View;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.f4;
import s74.m0;
import wq4.th4;

@cv4.b
/* loaded from: classes4.dex */
public final class w extends bv4.w implements qa0.q {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f362799d = oh5.h.a(r.f362785d);

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f362800e = oh5.h.a(q.f362784d);

    public th4 aa() {
        return new th4();
    }

    public final void da(th4 th4Var, String str, View view, Bitmap bitmap) {
        if (th4Var.f410766p) {
            ah0.v.V(new s(view, th4Var, this));
            return;
        }
        qa0.t tVar = (qa0.t) n0.c(qa0.t.class);
        if (str == null) {
            str = "";
        }
        ((m0) tVar).Pa(str, view, bitmap, f4.f182064b, new v(this, view, th4Var));
    }
}
