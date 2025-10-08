package dz0;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes2.dex */
public final class s2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f217368d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pp2.m4 f217369e;

    public s2(Activity activity, pp2.m4 m4Var) {
        this.f217368d = activity;
        this.f217369e = m4Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((com.tencent.mm.plugin.finder.assist.j0) mVarC).Jg(this.f217368d, null);
        pp2.m4 m4Var = this.f217369e;
        if (m4Var != null) {
            m4Var.a(Boolean.TRUE);
        }
        fk2.k2.f230402a.B(7, null);
    }
}
