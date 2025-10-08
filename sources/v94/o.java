package v94;

import bv4.n0;
import com.tencent.mm.plugin.topstory.ui.home.TopStoryHomeAffinityUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.i0;

/* loaded from: classes9.dex */
public final class o extends m {
    @Override // v94.m
    public void a(String str) {
        oh5.l lVar;
        m mVar;
        if (h(str)) {
            return;
        }
        s sVar = s.f380464a;
        String strB = sVar.b();
        if (!((strB == null || (mVar = s.f380465b) == null) ? false : mVar.g(strB)) || this.f380456b || (lVar = this.f380455a) == null) {
            return;
        }
        Number number = (Number) lVar.f319907d;
        q qVar = (q) ((LinkedHashMap) s.f380466c).get(Integer.valueOf(number.intValue()));
        if (qVar != null) {
            qVar.f380462b = true;
        }
        int iIntValue = number.intValue();
        Boolean bool = (Boolean) lVar.f319908e;
        sVar.k(iIntValue, bool.booleanValue(), true);
        StringBuilder sb6 = new StringBuilder("doForeground: curTabCategory = ");
        sb6.append(number.intValue());
        sb6.append(", isInNewLife = ");
        sb6.append(bool.booleanValue());
        sb6.append(", curActivity = ");
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        m2.j("MicroMsg.TopStoryMultiTaskMonitor", sb6.toString(), null);
        this.f380456b = true;
    }

    @Override // v94.m
    public void b() {
        if (this.f380457c == i.f380448g && this.f380456b) {
            oh5.l lVar = this.f380455a;
            if (lVar != null) {
                StringBuilder sb6 = new StringBuilder("doLauncherStart: curTabCategory = ");
                Object obj = lVar.f319907d;
                sb6.append(((Number) obj).intValue());
                sb6.append(", isInNewLife = ");
                Object obj2 = lVar.f319908e;
                sb6.append(((Boolean) obj2).booleanValue());
                m2.j("MicroMsg.TopStoryMultiTaskMonitor", sb6.toString(), null);
                s.f380464a.j(((Number) obj).intValue(), ((Boolean) obj2).booleanValue());
            }
            this.f380456b = false;
        }
    }

    @Override // v94.m
    public void c(int i16, boolean z16) {
        this.f380455a = new oh5.l(Integer.valueOf(i16), Boolean.valueOf(z16));
        this.f380457c = i.f380450i;
        this.f380458d = true;
        m2.j("MicroMsg.TopStoryMultiTaskMonitor", "doNewIntent: curTabCategory = " + i16 + ", isInNewLife = " + z16, null);
    }

    @Override // v94.m
    public void d(int i16, boolean z16) {
        super.d(i16, z16);
        s sVar = s.f380464a;
        String strB = sVar.b();
        if (strB == null || g(strB) || !this.f380456b) {
            return;
        }
        this.f380456b = false;
        sVar.j(i16, z16);
    }

    @Override // v94.m
    public void e(int i16, boolean z16) {
        this.f380455a = new oh5.l(Integer.valueOf(i16), Boolean.valueOf(z16));
        this.f380457c = i.f380447f;
        m2.j("MicroMsg.TopStoryMultiTaskMonitor", "doResume: curTabCategory = " + i16 + ", isInNewLife = " + z16, null);
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).vb(n.f380459a);
        if (!this.f380458d) {
            if (this.f380456b) {
                return;
            }
            s sVar = s.f380464a;
            boolean z17 = x8.f182599a;
            sVar.m(i16, System.currentTimeMillis(), true);
            m2.j("MicroMsg.TopStoryMultiTaskMonitor", "doMultiEnterEvent: curTabCategory = " + i16 + ", isInNewLife = " + z16, null);
            return;
        }
        this.f380458d = false;
        if (this.f380456b) {
            return;
        }
        m2.j("MicroMsg.TopStoryMultiTaskMonitor", "doEnterEvent: curTabCategory = " + i16 + ", isInNewLife = " + z16, null);
        s sVar2 = s.f380464a;
        boolean z18 = x8.f182599a;
        sVar2.m(i16, System.currentTimeMillis(), false);
    }

    @Override // v94.m
    public String f() {
        return "MicroMsg.TopStoryMultiTaskMonitor";
    }

    @Override // v94.m
    public boolean g(String str) {
        if (str == null) {
            return false;
        }
        return kotlin.jvm.internal.o.b(str, i0.a(TopStoryHomeAffinityUI.class).d()) || kotlin.jvm.internal.o.b(str, i0.a(TopStoryHomeAffinityUI.class).g());
    }

    @Override // v94.m
    public void i(String eventPage, String pageName) {
        kotlin.jvm.internal.o.g(eventPage, "eventPage");
        kotlin.jvm.internal.o.g(pageName, "pageName");
        if (!kotlin.jvm.internal.o.b(eventPage, "onPostResume") || this.f380456b) {
            return;
        }
        oh5.l lVar = this.f380455a;
        if (lVar != null) {
            s.f380464a.i(((Number) lVar.f319907d).intValue(), ((Boolean) lVar.f319908e).booleanValue());
        }
        this.f380456b = true;
    }
}
