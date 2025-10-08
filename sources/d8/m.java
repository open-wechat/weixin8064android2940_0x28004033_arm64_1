package d8;

import android.os.Handler;

/* loaded from: classes15.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f208767a;

    /* renamed from: b, reason: collision with root package name */
    public final n f208768b;

    public m(Handler handler, n nVar) {
        if (nVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.f208767a = handler;
        this.f208768b = nVar;
    }

    public void a(e8.f fVar) {
        if (this.f208768b != null) {
            this.f208767a.post(new k(this, fVar));
        }
    }
}
