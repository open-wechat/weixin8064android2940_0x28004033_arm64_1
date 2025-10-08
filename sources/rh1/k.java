package rh1;

import ah0.v;
import android.net.Uri;
import com.tencent.mm.plugin.backup.roambackup.ui.permission.PermissionRequestUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import hh1.q;
import kotlin.jvm.internal.c0;

/* loaded from: classes7.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Uri f345958d;

    /* renamed from: e */
    public final /* synthetic */ ih1.d f345959e;

    /* renamed from: f */
    public final /* synthetic */ PermissionRequestUI f345960f;

    /* renamed from: g */
    public final /* synthetic */ r3 f345961g;

    public k(Uri uri, ih1.d dVar, PermissionRequestUI permissionRequestUI, r3 r3Var) {
        this.f345958d = uri;
        this.f345959e = dVar;
        this.f345960f = permissionRequestUI;
        this.f345961g = r3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PermissionRequestUI permissionRequestUI = this.f345960f;
        ih1.d dVar = this.f345959e;
        c0 c0Var = new c0();
        try {
            boolean zF = mh1.g.f304946a.f(this.f345958d, dVar);
            c0Var.f292771d = zF;
            if (zF) {
                q.f261632a.a(dVar.f270021a);
            }
        } catch (Throwable th6) {
            m2.n(permissionRequestUI.f87365e, th6, "", new Object[0]);
        }
        v.V(new j(this.f345961g, permissionRequestUI, c0Var, dVar));
    }
}
