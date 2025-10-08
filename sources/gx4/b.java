package gx4;

import android.os.MessageQueue;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes9.dex */
public class b implements MessageQueue.IdleHandler {

    /* renamed from: d */
    public final /* synthetic */ l f256952d;

    public b(l lVar) {
        this.f256952d = lVar;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        l lVar = this.f256952d;
        MMActivity mMActivity = lVar.f256969d;
        if (mMActivity != null && !mMActivity.isDestroyed() && !lVar.f256969d.isFinishing()) {
            l.a(lVar, true);
        }
        return false;
    }
}
