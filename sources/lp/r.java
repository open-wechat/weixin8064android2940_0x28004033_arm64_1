package lp;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.mm.dynamicbackground.view.GameGLSurfaceView;

/* loaded from: classes9.dex */
public class r extends Handler {

    /* renamed from: a */
    public final /* synthetic */ s f298988a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar, Looper looper) {
        super(looper);
        this.f298988a = sVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        t tVar = GameGLSurfaceView.f61783s;
        synchronized (tVar) {
            switch (message.what) {
                case 0:
                    kp.h.b("MicroMsg.GLThread", "surfaceCreated tid=" + this.f298988a.getId(), new Object[0]);
                    s sVar = this.f298988a;
                    sVar.f298996n = true;
                    sVar.f299001s = false;
                    tVar.notifyAll();
                    break;
                case 1:
                    kp.h.b("MicroMsg.GLThread", "surfaceDestroyed tid=" + this.f298988a.getId(), new Object[0]);
                    this.f298988a.f298996n = false;
                    tVar.notifyAll();
                    break;
                case 2:
                    kp.h.b("MicroMsg.GLThread", "onPause tid=" + this.f298988a.getId(), new Object[0]);
                    this.f298988a.f298994i = true;
                    tVar.notifyAll();
                    break;
                case 3:
                    kp.h.b("MicroMsg.GLThread", "onResume tid=" + this.f298988a.getId(), new Object[0]);
                    s sVar2 = this.f298988a;
                    sVar2.f298994i = false;
                    sVar2.f299005w = true;
                    sVar2.getClass();
                    tVar.notifyAll();
                    break;
                case 4:
                    int i16 = message.arg1;
                    int i17 = message.arg2;
                    s sVar3 = this.f298988a;
                    if (sVar3.f299002t != i16 || sVar3.f299003u != i17) {
                        kp.h.b("MicroMsg.GLThread", "windowResize w:%d h:%d tid=", Integer.valueOf(i16), Integer.valueOf(i17), Long.valueOf(this.f298988a.getId()));
                        s sVar4 = this.f298988a;
                        sVar4.f299002t = i16;
                        sVar4.f299003u = i17;
                        sVar4.f299008z = true;
                        sVar4.f299005w = true;
                        sVar4.getClass();
                        tVar.notifyAll();
                        break;
                    } else {
                        return;
                    }
                    break;
                case 5:
                    kp.h.b("MicroMsg.GLThread", "requestExitAndWaitForDestroy tid=" + this.f298988a.getId(), new Object[0]);
                    s sVar5 = this.f298988a;
                    sVar5.f298993h = true;
                    GameGLSurfaceView gameGLSurfaceView = (GameGLSurfaceView) sVar5.C.get();
                    if (gameGLSurfaceView != null) {
                        ((f) gameGLSurfaceView.f61787g).g();
                    }
                    tVar.notifyAll();
                    break;
                case 6:
                    kp.h.b("MicroMsg.GLThread", "requestRender tid=" + this.f298988a.getId(), new Object[0]);
                    this.f298988a.f299005w = true;
                    tVar.notifyAll();
                    break;
            }
        }
    }
}
