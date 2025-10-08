package ah1;

import android.net.Uri;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes7.dex */
public final class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Uri f3312d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ih1.d f3313e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ih1.d f3314f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r3 f3315g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f3316h;

    public b0(Uri uri, ih1.d dVar, ih1.d dVar2, r3 r3Var, di5.l lVar) {
        this.f3312d = uri;
        this.f3313e = dVar;
        this.f3314f = dVar2;
        this.f3315g = r3Var;
        this.f3316h = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yg1.o oVarG = mh1.g.f304946a.g(this.f3312d, this.f3313e, this.f3314f.f270025e);
        m2.j("MicroMsg.RoamBackup.FlutterBackupPlugin", "[saveOldPath] error code of save is " + oVarG, null);
        ah0.v.V(new a0(this.f3315g, oVarG, this.f3316h));
    }
}
