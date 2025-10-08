package ky2;

import com.tencent.tinker.loader.shareutil.ShareTinkerLog;

/* loaded from: classes11.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g f294559d;

    public e(h hVar, g gVar) {
        this.f294559d = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        g gVar = this.f294559d;
        if (gVar != null) {
            ShareTinkerLog.v("Tinker.ScreenOffRetryPatch", "ScreenOffRetryPatch runnable try to start", new Object[0]);
            gVar.a();
        }
    }
}
