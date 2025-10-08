package wp3;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import ho.k;
import java.util.Map;
import mh0.g;
import mp3.d;
import mp3.e;
import oh5.l;
import ph5.c1;
import rg0.j1;
import s53.i0;
import s53.v;
import wq4.lq4;

/* loaded from: classes9.dex */
public final class c implements v {

    /* renamed from: d */
    public static final c f394251d;

    /* renamed from: e */
    public static b f394252e;

    /* renamed from: f */
    public static b f394253f;

    /* renamed from: g */
    public static boolean f394254g;

    /* renamed from: h */
    public static boolean f394255h;

    /* renamed from: i */
    public static final boolean f394256i;

    /* renamed from: m */
    public static final Map f394257m;

    static {
        c cVar = new c();
        f394251d = cVar;
        b bVar = b.f394245g;
        f394252e = bVar;
        f394253f = bVar;
        f394256i = true;
        f394257m = c1.j(new l(b.f394248m, new k(3, a3.f181960a.getString(R.string.o7a))), new l(b.f394247i, new k(2, a3.f181960a.getString(R.string.o7b))), new l(b.f394246h, new k(1, a3.f181960a.getString(R.string.o7_))));
        cVar.a();
    }

    public final void a() {
        if (f394254g) {
            return;
        }
        if (!a3.q()) {
            m2.e("MicroMsg.SettingsNotificationHelper", "initBannerContentSettings not main process", null);
            return;
        }
        f394254g = true;
        a aVar = b.f394243e;
        Integer num = (Integer) j1.u().d().m(y2.USERINFO_SETTING_NOTIFICATION_BANNER_TYPE_NEW_INT_SYNC, null);
        b bVarA = aVar.a(num == null ? 0 : num.intValue());
        f394252e = bVarA;
        if (f394256i) {
            if (bVarA == b.f394245g) {
                f394252e = ho.b.a() ? b.f394246h : b.f394248m;
            }
            f394253f = f394252e;
            m2.j("MicroMsg.SettingsNotificationHelper", "init mBannerContentType = " + f394252e, null);
        }
    }

    @Override // s53.v
    public void z3(int i16, lq4 lq4Var, i0 i0Var) {
        StringBuilder sb6 = new StringBuilder("doOplog ret = ");
        sb6.append(i16);
        sb6.append(", oplogErrMsg = ");
        sb6.append(lq4Var != null ? lq4Var.f404324e : null);
        sb6.append(", ");
        sb6.append(lq4Var != null ? lq4Var.f404323d : null);
        sb6.append(", option = ");
        sb6.append(i0Var);
        m2.j("MicroMsg.SettingsNotificationHelper", sb6.toString(), null);
        e.f306153a.b(d.f306150g);
        if (i16 == 0) {
            j1.u().d().x(y2.USERINFO_SETTING_NOTIFICATION_BANNER_TYPE_NEW_INT_SYNC, Integer.valueOf(f394252e.f394250d));
            g.f304931a.g("USERINFO_SETTING_NOTIFICATION_BANNER_TYPE_NEW_INT_SYNC", f394252e.f394250d);
            f394253f = f394252e;
            return;
        }
        StringBuilder sb7 = new StringBuilder("doOplog error ret = ");
        sb7.append(i16);
        sb7.append(", oplogErrMsg = ");
        sb7.append(lq4Var != null ? lq4Var.f404324e : null);
        sb7.append(", ");
        sb7.append(lq4Var != null ? lq4Var.f404323d : null);
        m2.e("MicroMsg.SettingsNotificationHelper", sb7.toString(), null);
    }
}
