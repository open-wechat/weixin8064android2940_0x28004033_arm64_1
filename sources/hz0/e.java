package hz0;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.CloseAAUrgeNotifyEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.UnsupportedEncodingException;

/* loaded from: classes10.dex */
public class e implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ CloseAAUrgeNotifyEvent f265792a;

    public e(f fVar, CloseAAUrgeNotifyEvent closeAAUrgeNotifyEvent) {
        this.f265792a = closeAAUrgeNotifyEvent;
    }

    @Override // a65.a
    public Object call(Object obj) throws UnsupportedEncodingException {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("CloseAAUrgeNotifyEventIListener", "close aa urge notify cgiback, errType: %s, errCode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            m2.j("CloseAAUrgeNotifyEventIListener", "close aa urge notify success", null);
            wq4.e eVar = (wq4.e) fVar.f66523d;
            if (eVar.f397793d > 0 && !x8.K0(eVar.f397794e)) {
                co.a.makeText(a3.f181960a, ((wq4.e) fVar.f66523d).f397794e, 0).show();
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(407L, 29L, 1L, false);
            } else if (((wq4.e) fVar.f66523d).f397793d == 0) {
                co.a.makeText(a3.f181960a, R.string.b9_, 0).show();
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(407L, 27L, 1L, false);
                if (!x8.K0(((wq4.e) fVar.f66523d).f397795f)) {
                    iz0.o.t(this.f265792a.f51412g.f212682c, ((wq4.e) fVar.f66523d).f397795f);
                }
            } else {
                m2.j("CloseAAUrgeNotifyEventIListener", "illegal resp", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(407L, 29L, 1L, false);
            }
        } else {
            m2.j("CloseAAUrgeNotifyEventIListener", "close aa urge notify failed", null);
            co.a.makeText(a3.f181960a, R.string.b99, 1).show();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(407L, 28L, 1L, false);
        }
        return null;
    }
}
