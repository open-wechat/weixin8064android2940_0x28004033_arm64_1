package f03;

import android.app.Activity;
import android.graphics.Insets;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.inputmethod.InputConnection;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ck;
import com.tencent.mm.ui.nk;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;
import ph5.c1;

/* loaded from: classes12.dex */
public final class q {

    /* renamed from: a */
    public d f224878a;

    /* renamed from: b */
    public c f224879b;

    /* renamed from: c */
    public boolean f224880c;

    /* renamed from: d */
    public int f224881d;

    /* renamed from: e */
    public String f224882e;

    /* renamed from: f */
    public String f224883f;

    /* renamed from: g */
    public String f224884g;

    /* renamed from: h */
    public int f224885h = 1;

    /* renamed from: i */
    public final Map f224886i = c1.j(new oh5.l("Digit", 2), new oh5.l("Number", 0), new oh5.l("IDCard", 1));

    /* renamed from: j */
    public final b f224887j = new o(this);

    /* renamed from: k */
    public final Runnable f224888k = new p(this);

    public final c a(InputConnection inputConnection, m mVar) {
        synchronized ("MicroMsg.LiteAppExtendInputClient") {
            c cVar = this.f224879b;
            if (cVar != null && kotlin.jvm.internal.o.b(this.f224883f, this.f224884g)) {
                if (inputConnection != null) {
                    cVar.i(inputConnection);
                }
                return cVar;
            }
            c cVar2 = null;
            if (this.f224883f == null) {
                return null;
            }
            if (!this.f224880c) {
                return null;
            }
            if ((f(this.f224882e) || kotlin.jvm.internal.o.b(this.f224882e, "Pay") || kotlin.jvm.internal.o.b(this.f224882e, "PayNumber") || kotlin.jvm.internal.o.b(this.f224882e, "SafePassword") || kotlin.jvm.internal.o.b(this.f224882e, "PayIDCard")) && inputConnection == null) {
                return null;
            }
            d dVar = this.f224878a;
            if (dVar != null && dVar.b() != null) {
                String str = this.f224882e;
                kotlin.jvm.internal.o.d(str);
                this.f224879b = b(str, inputConnection, mVar);
                d dVar2 = this.f224878a;
                kotlin.jvm.internal.o.d(dVar2);
                View viewB = dVar2.b();
                if (viewB != null) {
                    viewB.setOnApplyWindowInsetsListener(n.f224865d);
                }
                this.f224884g = this.f224883f;
                cVar2 = this.f224879b;
            } else if (!kotlin.jvm.internal.o.b(this.f224883f, this.f224884g)) {
                c cVar3 = this.f224879b;
                if (cVar3 != null) {
                    cVar3.setXMode(this.f224885h);
                    cVar3.b();
                }
                this.f224884g = this.f224883f;
            }
            return cVar2;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:257:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0263  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final f03.c b(java.lang.String r8, android.view.inputmethod.InputConnection r9, f03.m r10) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 648
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f03.q.b(java.lang.String, android.view.inputmethod.InputConnection, f03.m):f03.c");
    }

    public boolean c(JSONObject jSONObject, InputConnection inputConnection) {
        c cVarA;
        if (this.f224878a != null && (cVarA = a(null, null)) != null) {
            cVarA.hideKeyboard();
            cVarA.a(false);
        }
        e(Insets.of(0, 0, 0, 0));
        this.f224882e = null;
        this.f224883f = null;
        this.f224880c = false;
        this.f224879b = null;
        return false;
    }

    public final void d() {
        View viewB;
        View viewB2;
        int i16 = this.f224881d;
        Runnable runnable = this.f224888k;
        if (i16 == 0) {
            d dVar = this.f224878a;
            if (dVar == null || (viewB2 = dVar.b()) == null) {
                return;
            }
            viewB2.post(runnable);
            return;
        }
        d dVar2 = this.f224878a;
        if (dVar2 == null || (viewB = dVar2.b()) == null) {
            return;
        }
        viewB.postOnAnimationDelayed(runnable, 100L);
    }

    public final void e(Insets insets) {
        WindowInsets windowInsetsBuild;
        d dVar;
        View viewB;
        Insets insets2;
        d dVar2 = this.f224878a;
        Activity activityA = mt4.a.a(dVar2 != null ? dVar2.a() : null);
        if (activityA == null) {
            m2.s("MicroMsg.LiteAppExtendInputClient", "send keyboard height, but activity is null", null);
            return;
        }
        d dVar3 = this.f224878a;
        if (dVar3 == null || dVar3.b() == null) {
            return;
        }
        WindowInsets windowInsetsB = ck.b(activityA);
        int i16 = Build.VERSION.SDK_INT;
        int iC = (i16 < 30 || windowInsetsB == null || (insets2 = windowInsetsB.getInsets(WindowInsets.Type.navigationBars())) == null) ? nk.c(activityA) : insets2.bottom;
        if (windowInsetsB != null) {
            if (insets != null) {
                windowInsetsBuild = i16 >= 30 ? new WindowInsets.Builder(windowInsetsB).setInsets(WindowInsets.Type.ime(), insets).build() : i16 >= 29 ? new WindowInsets.Builder(windowInsetsB).setSystemWindowInsets(insets).build() : windowInsetsB.replaceSystemWindowInsets(insets.left, insets.top, insets.right, insets.bottom);
            } else if (i16 >= 30) {
                Insets insets3 = windowInsetsB.getInsets(WindowInsets.Type.ime());
                kotlin.jvm.internal.o.f(insets3, "getInsets(...)");
                windowInsetsBuild = new WindowInsets.Builder(windowInsetsB).setInsets(WindowInsets.Type.ime(), Insets.of(insets3.left, insets3.top, insets3.right, insets3.bottom - iC)).build();
            } else {
                windowInsetsBuild = i16 >= 29 ? new WindowInsets.Builder(windowInsetsB).setSystemWindowInsets(Insets.of(windowInsetsB.getSystemWindowInsetLeft(), windowInsetsB.getSystemWindowInsetTop(), windowInsetsB.getSystemWindowInsetRight(), windowInsetsB.getSystemWindowInsetBottom() - iC)).build() : windowInsetsB.replaceSystemWindowInsets(windowInsetsB.getSystemWindowInsetLeft(), windowInsetsB.getSystemWindowInsetTop(), windowInsetsB.getSystemWindowInsetRight(), windowInsetsB.getSystemWindowInsetBottom() - iC);
            }
            if (windowInsetsBuild != null && (dVar = this.f224878a) != null && (viewB = dVar.b()) != null) {
                viewB.onApplyWindowInsets(windowInsetsBuild);
            }
            h0 h0Var = h0.f224825a;
            if (insets == null) {
                windowInsetsB.getSystemWindowInsetBottom();
            }
            Iterator it = h0.f224831g.iterator();
            if (it.hasNext()) {
                s.e.a(it.next());
                throw null;
            }
        }
    }

    public final boolean f(String str) {
        return kotlin.jvm.internal.o.b(str, "Number") || kotlin.jvm.internal.o.b(str, "Digit") || kotlin.jvm.internal.o.b(str, "IDCard");
    }
}
