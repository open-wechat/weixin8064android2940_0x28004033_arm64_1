package m51;

import android.graphics.Rect;
import android.widget.EditText;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.widget.input.d0;
import com.tencent.mm.plugin.appbrand.widget.input.d4;
import com.tencent.mm.plugin.appbrand.widget.input.k4;
import com.tencent.mm.plugin.appbrand.widget.input.l5;
import com.tencent.mm.plugin.appbrand.widget.input.o4;
import com.tencent.mm.plugin.appbrand.widget.input.p0;
import com.tencent.mm.plugin.appbrand.widget.input.q1;
import com.tencent.mm.plugin.appbrand.widget.input.s4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes12.dex */
public class w implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p5 f302661d;

    /* renamed from: e */
    public final /* synthetic */ int f302662e;

    /* renamed from: f */
    public final /* synthetic */ ge1.i f302663f;

    /* renamed from: g */
    public final /* synthetic */ int f302664g;

    /* renamed from: h */
    public final /* synthetic */ x f302665h;

    public w(x xVar, p5 p5Var, int i16, ge1.i iVar, int i17) {
        this.f302665h = xVar;
        this.f302661d = p5Var;
        this.f302662e = i16;
        this.f302663f = iVar;
        this.f302664g = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        Integer num;
        p5 p5Var;
        com.tencent.mm.plugin.appbrand.widget.input.o oVar;
        Rect rectO;
        Set<o4> setC;
        p5 p5Var2 = this.f302661d;
        int i16 = this.f302662e;
        ge1.i iVar = this.f302663f;
        if (p5Var2 == null || (setC = com.tencent.mm.plugin.appbrand.widget.input.m.f86280a.c(p5Var2)) == null) {
            o4Var = null;
        } else {
            for (o4 o4Var : setC) {
                if (o4Var != null) {
                    if (o4Var.h() != null && ((d4) ((s4) o4Var.h())).getInputId() == i16) {
                        break;
                    }
                }
            }
            o4Var = null;
        }
        com.tencent.mm.plugin.appbrand.widget.input.f fVar = o4Var instanceof com.tencent.mm.plugin.appbrand.widget.input.f ? (com.tencent.mm.plugin.appbrand.widget.input.f) o4Var : null;
        if (fVar != null) {
            String str = iVar.f237700a;
            if (str != null) {
                fVar.t(str);
            }
            fVar.j(iVar);
            EditText editTextN = fVar.n();
            if (editTextN != null && (p5Var = (p5) fVar.f86180h.get()) != null && p5Var.L != null && (oVar = (com.tencent.mm.plugin.appbrand.widget.input.o) p5Var.R0()) != null && (rectO = fVar.o()) != null) {
                oVar.s(p5Var.L, editTextN, rectO.width(), rectO.height(), rectO.left, rectO.top);
            }
            z16 = true;
        } else {
            z16 = false;
        }
        if (z16) {
            this.f302661d.a(this.f302664g, this.f302665h.o("ok"));
            return;
        }
        o4 o4VarA = q1.a(this.f302661d, this.f302662e);
        if (!(o4VarA instanceof p0)) {
            Locale locale = Locale.US;
            m2.e("MicroMsg.AppBrand.JsApiUpdateInput", String.format(locale, "AppBrandInputInvokeHandler with inputID(%d) 404", Integer.valueOf(this.f302662e)), null);
            this.f302661d.a(this.f302664g, this.f302665h.o(String.format(locale, "fail found no input with %d", Integer.valueOf(this.f302662e))));
            return;
        }
        p0 p0Var = (p0) o4VarA;
        ge1.i iVar2 = this.f302663f;
        ge1.f fVar2 = p0Var.f86338n;
        if (fVar2 != null && p0Var.f86341q != null) {
            fVar2.a(iVar2);
            k4.a(p0Var.f86338n, iVar2);
            if (p0Var.f86338n.U || ((num = p0Var.f86338n.f237702c) != null && num.intValue() > 0)) {
                p0Var.f86341q.setWillNotDraw(true);
                p0Var.A();
                String str2 = p0Var.f86338n.f237700a;
                if (str2 != null) {
                    p0Var.f86341q.u(str2);
                }
                if (l5.c(p0Var.f86338n.f237722w)) {
                    d0 d0Var = new d0(p0Var);
                    if (p0Var.f86341q.getLayout() == null) {
                        p0Var.f86341q.post(d0Var);
                    } else {
                        d0Var.run();
                    }
                } else {
                    p0Var.C(p0Var.f86341q, p0Var.f86338n);
                }
                p0Var.f86341q.setWillNotDraw(false);
                p0Var.f86341q.invalidate();
            }
        }
        this.f302661d.a(this.f302664g, this.f302665h.o("ok"));
    }
}
