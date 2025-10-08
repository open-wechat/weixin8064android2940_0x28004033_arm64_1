package ee5;

import android.os.Message;

/* loaded from: classes11.dex */
public final class w extends n {

    /* renamed from: i */
    public final /* synthetic */ x f220812i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(x xVar, Message message) {
        super(xVar, message);
        this.f220812i = xVar;
    }

    @Override // ee5.n, java.lang.Runnable
    public void run() {
        synchronized (this.f220812i.f220813h) {
            super.run();
        }
    }
}
