package d6;

import androidx.work.impl.WorkDatabase;
import c6.g0;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class b extends d {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u5.w f208230e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f208231f;

    public b(u5.w wVar, String str) {
        this.f208230e = wVar;
        this.f208231f = str;
    }

    @Override // d6.d
    public void b() {
        u5.w wVar = this.f208230e;
        WorkDatabase workDatabase = wVar.f369966c;
        workDatabase.c();
        try {
            Iterator it = ((ArrayList) ((g0) workDatabase.n()).h(this.f208231f)).iterator();
            while (it.hasNext()) {
                a(wVar, (String) it.next());
            }
            workDatabase.h();
            workDatabase.f();
            u5.g.a(wVar.f369965b, wVar.f369966c, wVar.f369968e);
        } catch (Throwable th6) {
            workDatabase.f();
            throw th6;
        }
    }
}
