package wg;

import android.content.Intent;

/* loaded from: classes11.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f391861d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f391862e;

    public m(t tVar, Intent intent) {
        this.f391861d = tVar;
        this.f391862e = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f391861d.h(this.f391862e);
    }
}
