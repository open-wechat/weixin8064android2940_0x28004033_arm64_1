package d6;

import androidx.work.impl.WorkDatabase;
import java.util.UUID;

/* loaded from: classes11.dex */
public class a extends d {

    /* renamed from: e */
    public final /* synthetic */ u5.w f208228e;

    /* renamed from: f */
    public final /* synthetic */ UUID f208229f;

    public a(u5.w wVar, UUID uuid) {
        this.f208228e = wVar;
        this.f208229f = uuid;
    }

    @Override // d6.d
    public void b() {
        u5.w wVar = this.f208228e;
        WorkDatabase workDatabase = wVar.f369966c;
        workDatabase.c();
        try {
            a(wVar, this.f208229f.toString());
            workDatabase.h();
            workDatabase.f();
            u5.g.a(wVar.f369965b, wVar.f369966c, wVar.f369968e);
        } catch (Throwable th6) {
            workDatabase.f();
            throw th6;
        }
    }
}
