package ca4;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes11.dex */
public class k0 extends de5.n {

    /* renamed from: d */
    public final /* synthetic */ Intent f21400d;

    public k0(i0 i0Var, Intent intent) {
        this.f21400d = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        a3.f181960a.sendBroadcast(this.f21400d, i0.f21394d);
    }
}
