package v94;

import bv4.n0;
import com.tencent.mm.plugin.topstory.ui.home.TopStoryHomeUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.i0;

/* loaded from: classes9.dex */
public class m {

    /* renamed from: a */
    public oh5.l f380455a;

    /* renamed from: b */
    public boolean f380456b;

    /* renamed from: c */
    public i f380457c = i.f380445d;

    /* renamed from: d */
    public boolean f380458d;

    public m() {
        oh5.h.a(l.f380454d);
    }

    public void a(String str) {
        oh5.l lVar;
        m mVar;
        if (!h(str) || s.f380469f) {
            s sVar = s.f380464a;
            String strB = sVar.b();
            if (!((strB == null || (mVar = s.f380465b) == null) ? false : mVar.g(strB)) || this.f380456b || (lVar = this.f380455a) == null) {
                return;
            }
            Number number = (Number) lVar.f319907d;
            int iIntValue = number.intValue();
            Boolean bool = (Boolean) lVar.f319908e;
            sVar.k(iIntValue, bool.booleanValue(), false);
            String strF = f();
            StringBuilder sb6 = new StringBuilder("doForeground: curTabCategory = ");
            sb6.append(number.intValue());
            sb6.append(", isInNewLife = ");
            sb6.append(bool.booleanValue());
            sb6.append(", curActivity = ");
            if (str == null) {
                str = "";
            }
            sb6.append(str);
            m2.j(strF, sb6.toString(), null);
            this.f380456b = true;
        }
    }

    public void b() {
    }

    public void c(int i16, boolean z16) {
    }

    public void d(int i16, boolean z16) {
        this.f380455a = new oh5.l(Integer.valueOf(i16), Boolean.valueOf(z16));
        this.f380457c = i.f380448g;
        m2.j(f(), "doPause: curTabCategory = " + i16 + ", isInNewLife = " + z16, null);
    }

    public void e(int i16, boolean z16) {
        this.f380455a = new oh5.l(Integer.valueOf(i16), Boolean.valueOf(z16));
        this.f380457c = i.f380447f;
        m2.j(f(), "doResume: curTabCategory = " + i16 + ", isInNewLife = " + z16, null);
        if (this.f380458d) {
            this.f380458d = false;
            if (this.f380456b) {
                return;
            }
            m2.j(f(), "doEnterEvent: curTabCategory = " + i16 + ", isInNewLife = " + z16, null);
            ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).vb(j.f380452a);
            s sVar = s.f380464a;
            boolean z17 = x8.f182599a;
            sVar.m(i16, System.currentTimeMillis(), false);
            sVar.i(i16, z16);
            this.f380456b = true;
        }
    }

    public String f() {
        return "MicroMsg.TopStoryMonitor";
    }

    public boolean g(String str) {
        if (str == null) {
            return false;
        }
        return kotlin.jvm.internal.o.b(str, i0.a(TopStoryHomeUI.class).d()) || kotlin.jvm.internal.o.b(str, i0.a(TopStoryHomeUI.class).g()) || h(str);
    }

    public final boolean h(String str) {
        return kotlin.jvm.internal.o.b("com.tencent.mm.ui.LauncherUI", str) || kotlin.jvm.internal.o.b("LauncherUI", str);
    }

    public void i(String eventPage, String pageName) {
        kotlin.jvm.internal.o.g(eventPage, "eventPage");
        kotlin.jvm.internal.o.g(pageName, "pageName");
    }
}
