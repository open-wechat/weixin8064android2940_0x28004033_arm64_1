package pr0;

import java.util.Date;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class i implements wy0.f {

    /* renamed from: a */
    public final /* synthetic */ j f330166a;

    public i(j jVar) {
        this.f330166a = jVar;
    }

    @Override // wy0.f
    public final void a(Date date) {
        j jVar = this.f330166a;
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
