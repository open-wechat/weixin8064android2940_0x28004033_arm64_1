package ah1;

import android.net.Uri;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes7.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Uri f3530d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ih1.d f3531e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r3 f3532f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f3533g;

    public y(Uri uri, ih1.d dVar, r3 r3Var, di5.l lVar) {
        this.f3530d = uri;
        this.f3531e = dVar;
        this.f3532f = r3Var;
        this.f3533g = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ih1.d dVar = this.f3531e;
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        try {
            boolean zF = mh1.g.f304946a.f(this.f3530d, dVar);
            c0Var.f292771d = zF;
            if (zF) {
                hh1.q.f261632a.a(dVar.f270021a);
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.RoamBackup.FlutterBackupPlugin", th6, "", new Object[0]);
        }
        ah0.v.V(new x(this.f3532f, c0Var, this.f3533g, dVar));
    }
}
