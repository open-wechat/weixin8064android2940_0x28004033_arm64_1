package a74;

import android.view.SurfaceHolder;
import com.tencent.mm.plugin.thumbplayer.render.MMSurfaceViewRender;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class d implements SurfaceHolder.Callback {

    /* renamed from: d */
    public final /* synthetic */ MMSurfaceViewRender f1480d;

    public d(MMSurfaceViewRender mMSurfaceViewRender) {
        this.f1480d = mMSurfaceViewRender;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder holder, int i16, int i17, int i18) {
        o.g(holder, "holder");
        MMSurfaceViewRender mMSurfaceViewRender = this.f1480d;
        m2.j(mMSurfaceViewRender.getLogTag(), "surfaceChanged format:" + i16 + " [" + i17 + ' ' + i18 + "] listener:" + mMSurfaceViewRender.f164501e, null);
        a aVar = mMSurfaceViewRender.f164501e;
        if (aVar != null) {
            aVar.b(holder, i17, i18);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder holder) {
        o.g(holder, "holder");
        MMSurfaceViewRender mMSurfaceViewRender = this.f1480d;
        m2.j(mMSurfaceViewRender.getLogTag(), "surfaceCreated listener:" + mMSurfaceViewRender.f164501e, null);
        mMSurfaceViewRender.f164507n = holder.getSurface();
        a aVar = mMSurfaceViewRender.f164501e;
        if (aVar != null) {
            aVar.c(holder);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder holder) {
        o.g(holder, "holder");
        MMSurfaceViewRender mMSurfaceViewRender = this.f1480d;
        m2.j(mMSurfaceViewRender.getLogTag(), "surfaceDestroy listener:" + mMSurfaceViewRender.f164501e, null);
        a aVar = mMSurfaceViewRender.f164501e;
        if (aVar != null) {
            aVar.a(holder);
        }
    }
}
