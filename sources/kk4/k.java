package kk4;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bundle f291063d;

    /* renamed from: e */
    public final /* synthetic */ n f291064e;

    public k(n nVar, Bundle bundle) {
        this.f291064e = nVar;
        this.f291063d = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f291063d.putInt("height", this.f291064e.f291074e.f291080b.K8());
    }
}
