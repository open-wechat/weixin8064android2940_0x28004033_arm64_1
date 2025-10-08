package m31;

import android.view.SurfaceHolder;
import com.tencent.magicbrush.MBRuntime;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f302165d;

    /* renamed from: e */
    public final /* synthetic */ boolean f302166e;

    /* renamed from: f */
    public final /* synthetic */ di5.l f302167f;

    /* renamed from: g */
    public final /* synthetic */ MBRuntime f302168g;

    /* renamed from: h */
    public final /* synthetic */ p f302169h;

    public m(p pVar, int i16, boolean z16, di5.l lVar, MBRuntime mBRuntime) {
        this.f302169h = pVar;
        this.f302165d = i16;
        this.f302166e = z16;
        this.f302167f = lVar;
        this.f302168g = mBRuntime;
    }

    @Override // java.lang.Runnable
    public void run() {
        SurfaceHolder surfaceHolder;
        int i16 = this.f302165d;
        m2.j("MicroMsg.GameGLSurfaceView", "hy: request switch to render mode %d", Integer.valueOf(i16));
        boolean z16 = this.f302166e;
        p pVar = this.f302169h;
        di5.l lVar = this.f302167f;
        if (!z16 && pVar.f302171g.j(i16)) {
            m2.j("MicroMsg.GameGLSurfaceView", "hy: support status not changed!", null);
            lVar.invoke(Boolean.TRUE);
            return;
        }
        MBRuntime mBRuntime = this.f302168g;
        if (mBRuntime.d() || (surfaceHolder = pVar.f302172h) == null) {
            m2.s("MicroMsg.GameGLSurfaceView", "hy: runtime  destroyed!", null);
            lVar.invoke(Boolean.FALSE);
        } else if (mBRuntime instanceof MagicBrush) {
            pVar.f302171g.e(surfaceHolder, new l(this), true);
        } else {
            m2.s("MicroMsg.GameGLSurfaceView", "hy: runtime is not magic brush!", null);
            lVar.invoke(Boolean.FALSE);
        }
    }
}
