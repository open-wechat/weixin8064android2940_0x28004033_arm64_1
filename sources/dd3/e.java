package dd3;

import android.os.IBinder;

/* loaded from: classes8.dex */
public class e implements IBinder.DeathRecipient {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f210285d;

    public e(f fVar) {
        this.f210285d = fVar;
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        g gVar = this.f210285d.f210286d;
        g gVar2 = g.INSTANCE;
        gVar.i();
    }
}
