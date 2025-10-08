package pr0;

import java.util.Date;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class e implements wy0.e {

    /* renamed from: a */
    public final /* synthetic */ g f330160a;

    public e(g gVar) {
        this.f330160a = gVar;
    }

    @Override // wy0.e
    public final void a(Date date) {
        g gVar = this.f330160a;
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
