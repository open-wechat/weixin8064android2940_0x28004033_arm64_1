package rq0;

import com.tencent.maas.model.time.MJTime;
import java.util.TimerTask;

/* loaded from: classes6.dex */
public final class c9 extends TimerTask {

    /* renamed from: d */
    public final /* synthetic */ d9 f347847d;

    public c9(d9 d9Var) {
        this.f347847d = d9Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        d9 d9Var = this.f347847d;
        MJTime mJTimeA4 = ((y8) ((oh5.n) d9Var.f347886h).getValue()).a4();
        if (mJTimeA4.isValid()) {
            d9Var.f347883e.postValue(mJTimeA4);
        }
    }
}
