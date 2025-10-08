package d6;

import androidx.work.impl.WorkDatabase;
import c6.g0;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class c extends d {

    /* renamed from: e */
    public final /* synthetic */ u5.w f208232e;

    /* renamed from: f */
    public final /* synthetic */ String f208233f;

    /* renamed from: g */
    public final /* synthetic */ boolean f208234g;

    public c(u5.w wVar, String str, boolean z16) {
        this.f208232e = wVar;
        this.f208233f = str;
        this.f208234g = z16;
    }

    @Override // d6.d
    public void b() {
        u5.w wVar = this.f208232e;
        WorkDatabase workDatabase = wVar.f369966c;
        workDatabase.c();
        try {
            Iterator it = ((ArrayList) ((g0) workDatabase.n()).g(this.f208233f)).iterator();
            while (it.hasNext()) {
                a(wVar, (String) it.next());
            }
            workDatabase.h();
            workDatabase.f();
            if (this.f208234g) {
                u5.g.a(wVar.f369965b, wVar.f369966c, wVar.f369968e);
            }
        } catch (Throwable th6) {
            workDatabase.f();
            throw th6;
        }
    }
}
