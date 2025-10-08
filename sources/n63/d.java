package n63;

import android.view.SurfaceHolder;
import com.tencent.mm.plugin.mmplayer.render.MMSurfaceViewRender;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class d implements SurfaceHolder.Callback {

    /* renamed from: d */
    public final /* synthetic */ MMSurfaceViewRender f309166d;

    public d(MMSurfaceViewRender mMSurfaceViewRender) {
        this.f309166d = mMSurfaceViewRender;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder holder, int i16, int i17, int i18) {
        o.g(holder, "holder");
        MMSurfaceViewRender mMSurfaceViewRender = this.f309166d;
        m2.j(mMSurfaceViewRender.getLogTag(), "surfaceChanged format:" + i16 + " [" + i17 + ' ' + i18 + "] listener:" + mMSurfaceViewRender.f139984e, null);
        a aVar = mMSurfaceViewRender.f139984e;
        if (aVar != null) {
            ((m63.a) aVar).m(holder, i17, i18);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder holder) {
        o.g(holder, "holder");
        MMSurfaceViewRender mMSurfaceViewRender = this.f309166d;
        m2.j(mMSurfaceViewRender.getLogTag(), "surfaceCreated listener:" + mMSurfaceViewRender.f139984e, null);
        mMSurfaceViewRender.f139992p = holder.getSurface();
        a aVar = mMSurfaceViewRender.f139984e;
        if (aVar != null) {
            ((m63.a) aVar).l(holder);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder holder) {
        o.g(holder, "holder");
        MMSurfaceViewRender mMSurfaceViewRender = this.f309166d;
        m2.j(mMSurfaceViewRender.getLogTag(), "surfaceDestroy listener:" + mMSurfaceViewRender.f139984e, null);
        a aVar = mMSurfaceViewRender.f139984e;
        if (aVar != null) {
            ((m63.a) aVar).n(holder);
        }
    }
}
