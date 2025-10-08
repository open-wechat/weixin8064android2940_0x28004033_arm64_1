package hz2;

import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchLoginFirst;
import com.tencent.mm.plugin.report.service.g0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ KidsWatchLoginFirst f265834d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(KidsWatchLoginFirst kidsWatchLoginFirst) {
        super(0);
        this.f265834d = kidsWatchLoginFirst;
    }

    @Override // di5.a
    public Object invoke() {
        KidsWatchLoginFirst kidsWatchLoginFirst = this.f265834d;
        if (k.f265833a[kidsWatchLoginFirst.f134651n.ordinal()] == 1) {
            gz2.f[] fVarArr = gz2.f.f257163d;
            g0.INSTANCE.g(21256, true, true, false, "", 3, 0);
        } else {
            gz2.g gVar = gz2.g.f257164a;
            gz2.c cVar = gz2.c.f257148e;
            String str = kidsWatchLoginFirst.f134645e;
            if (str == null) {
                kotlin.jvm.internal.o.o("loginUrl");
                throw null;
            }
            gVar.a(cVar, str, gz2.e.f257158e, gz2.d.f257154g, kidsWatchLoginFirst.f134649i, 0);
        }
        kidsWatchLoginFirst.finish();
        return f0.f319900a;
    }
}
