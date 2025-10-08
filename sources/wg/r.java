package wg;

import android.content.Intent;

/* loaded from: classes11.dex */
public final class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f391870d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f391871e;

    public r(t tVar, Intent intent) {
        this.f391870d = tVar;
        this.f391871e = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f391870d.j(this.f391871e);
    }
}
