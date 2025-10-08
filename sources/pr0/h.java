package pr0;

import java.util.Date;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class h implements wy0.e {

    /* renamed from: a */
    public final /* synthetic */ j f330165a;

    public h(j jVar) {
        this.f330165a = jVar;
    }

    @Override // wy0.e
    public final void a(Date date) {
        j jVar = this.f330165a;
        if (date == null) {
            jVar.getClass();
        } else {
            if (o.b(jVar.f330169c, date)) {
                return;
            }
            jVar.f330169c = date;
            jVar.f330167a.a(date);
        }
    }
}
