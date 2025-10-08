package p003if;

import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Surface f269714d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f269715e;

    public p0(f fVar, Surface surface) {
        this.f269715e = fVar;
        this.f269714d = surface;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f269715e;
        Surface surface = this.f269714d;
        fVar.f269645g = surface;
        if (fVar.f269646h != null) {
            m2.j(fVar.B(), "replaceSurfaceTextureInternal, setSurface:%s", surface);
            fVar.f269646h.setSurface(fVar.f269645g);
        }
    }
}
