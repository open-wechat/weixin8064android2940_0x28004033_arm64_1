package bb;

import android.os.IBinder;
import dq2.l;

/* loaded from: classes10.dex */
public class a implements IBinder.DeathRecipient {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f13956d;

    public a(e eVar) {
        this.f13956d = eVar;
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        e eVar = this.f13956d;
        d dVar = eVar.f13962d;
        if (dVar != null) {
            ((l) dVar).a(2101, -1, eVar.f13963e, -1);
        }
    }
}
