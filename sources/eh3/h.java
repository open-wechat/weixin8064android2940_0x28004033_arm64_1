package eh3;

import android.content.Context;
import bv4.w;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.storage.y2;
import lv0.b0;
import lv0.o;
import nt0.w1;
import r53.i3;
import rg0.j1;

@cv4.b
/* loaded from: classes7.dex */
public class h extends w {

    /* renamed from: d, reason: collision with root package name */
    public final u0 f221336d = new g(this);

    public static void aa(h hVar) {
        hVar.getClass();
        g0.INSTANCE.c(15416, "newsapp", Integer.valueOf((w1.o() & 524288) == 0 ? 1 : 0), Integer.valueOf((w1.p() & 1024) != 0 ? 0 : 1));
        j1.u().d().x(y2.USERINFO_READERAPP_REPORT_TIMESTAMP_LONG, Long.valueOf(System.currentTimeMillis()));
    }

    public static void da(boolean z16) {
        int iP = w1.p();
        j1.u().d().w(40, Integer.valueOf(z16 ? iP & (-1025) : iP | 1024));
        ((b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new o(26, z16 ? 2 : 1));
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        ot4.d.b(new e(this), "ReaderAppReport");
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        j1.d().s(138, this.f221336d);
    }
}
