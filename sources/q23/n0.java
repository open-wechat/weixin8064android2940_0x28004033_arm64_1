package q23;

import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f332623d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f332624e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f332625f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f332626g;

    public n0(b1 b1Var, int i16, int i17, int i18) {
        this.f332623d = b1Var;
        this.f332624e = i16;
        this.f332625f = i17;
        this.f332626g = i18;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n23.a aVar = (n23.a) this.f332623d.f332568s.get(Integer.valueOf(this.f332624e));
        if (aVar != null) {
            Surface surface = aVar.f308336e;
            if (surface == null) {
                m2.s("MicroMsg.MBRendererView", "updateSurfaceSize: surface is empty", null);
                return;
            }
            ng.t tVar = aVar.f308335d;
            if (tVar != null) {
                tVar.c(surface, this.f332625f, this.f332626g);
            }
        }
    }
}
