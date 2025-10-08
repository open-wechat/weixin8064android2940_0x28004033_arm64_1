package kx2;

import android.content.Intent;

/* loaded from: classes11.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j f294476d;

    /* renamed from: e */
    public final /* synthetic */ Intent f294477e;

    /* renamed from: f */
    public final /* synthetic */ f f294478f;

    public e(f fVar, j jVar, Intent intent) {
        this.f294478f = fVar;
        this.f294476d = jVar;
        this.f294477e = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f294478f.f294481f.a(this.f294476d, this.f294477e);
    }
}
