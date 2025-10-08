package pr0;

import java.util.Date;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class f implements wy0.f {

    /* renamed from: a */
    public final /* synthetic */ g f330161a;

    public f(g gVar) {
        this.f330161a = gVar;
    }

    @Override // wy0.f
    public final void a(Date date) {
        g gVar = this.f330161a;
        if (date == null) {
            gVar.getClass();
        } else {
            if (o.b(gVar.f330164c, date)) {
                return;
            }
            gVar.f330164c = date;
            gVar.f330162a.a(date);
        }
    }
}
