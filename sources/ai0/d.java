package ai0;

import android.view.Surface;
import android.view.SurfaceHolder;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class d implements SurfaceHolder.Callback {

    /* renamed from: d */
    public final /* synthetic */ e f3632d;

    public d(e eVar) {
        this.f3632d = eVar;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i16, int i17, int i18) {
        Surface surface = surfaceHolder.getSurface();
        e eVar = this.f3632d;
        eVar.f3634l = surface;
        eVar.l(i17, i18);
        eVar.f3628h = true;
        m2.j(eVar.f3633k, "surfaceChanged " + surfaceHolder.getSurface() + " format = " + i16 + " width = " + i17 + " height = " + i18, null);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        m2.j(this.f3632d.f3633k, "surfaceCreated " + surfaceHolder.getSurface(), null);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        m2.j(this.f3632d.f3633k, "surfaceDestroyed = " + surfaceHolder.getSurface(), null);
    }
}
