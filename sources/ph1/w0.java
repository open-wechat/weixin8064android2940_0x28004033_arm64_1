package ph1;

import android.net.Uri;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes7.dex */
public final class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Uri f327292d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ih1.d f327293e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f327294f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r3 f327295g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ z0 f327296h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f327297i;

    public w0(Uri uri, ih1.d dVar, String str, r3 r3Var, z0 z0Var, long j16) {
        this.f327292d = uri;
        this.f327293e = dVar;
        this.f327294f = str;
        this.f327295g = r3Var;
        this.f327296h = z0Var;
        this.f327297i = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mh1.g gVar = mh1.g.f304946a;
        ih1.d dVarA = ih1.d.a(this.f327293e, null, null, null, null, this.f327294f, null, null, 111, null);
        ih1.d dVar = this.f327293e;
        String str = dVar.f270025e;
        Uri uri = this.f327292d;
        yg1.o oVarG = gVar.g(uri, dVarA, str);
        m2.j("MicroMsg.BaseTaskStatusView", "result of save old device=" + oVarG + ", device=" + dVar + ", path=" + this.f327294f + ", uri=" + uri, null);
        ue.e.e(new v0(this.f327295g, oVarG, this.f327296h, this.f327293e, this.f327297i));
    }
}
