package m51;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.za;
import com.tencent.mm.plugin.appbrand.utils.s0;
import com.tencent.mm.plugin.appbrand.widget.input.u3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class g extends u3 {
    public final /* synthetic */ WeakReference G;
    public final /* synthetic */ int H;
    public final /* synthetic */ String I;

    /* renamed from: J, reason: collision with root package name */
    public final /* synthetic */ i f302628J;

    public g(i iVar, WeakReference weakReference, int i16, String str) {
        this.f302628J = iVar;
        this.G = weakReference;
        this.H = i16;
        this.I = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.p0
    public void u(String str) {
        p5 p5Var = (p5) this.G.get();
        if (p5Var == null) {
            return;
        }
        try {
            int i16 = this.f86340p;
            u uVar = new u();
            uVar.f76779f = new JSONObject().put("value", s0.d(str)).put("data", this.f302628J.F(i16)).put("cursor", 0).put("inputId", i16).put("keyCode", 8).toString();
            p5Var.j(uVar, null);
        } catch (Exception e16) {
            m2.e("MicroMsg.JsApiInsertTextArea", "onBackspacePressedWhileValueNoChange, e = %s", e16);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.p0
    public void v(String str, int i16, boolean z16, boolean z17) {
        p5 p5Var;
        za zaVar;
        WeakReference weakReference = this.G;
        if (weakReference.get() != null) {
            try {
                String string = new JSONObject().put("value", s0.d(str)).put("inputId", this.f86340p).put("cursor", i16).toString();
                if (z16) {
                    ((p5) weakReference.get()).e("onKeyboardConfirm", string, 0);
                }
                if (!z17) {
                    ((p5) weakReference.get()).e("onKeyboardComplete", string, 0);
                }
            } catch (JSONException e16) {
                boolean z18 = x8.f182599a;
                m2.e("MicroMsg.JsApiInsertTextArea", "dispatch input done, exp = %s", c4.c(e16));
            }
            if (z17 || (p5Var = (p5) weakReference.get()) == null || (zaVar = p5Var.L) == null) {
                return;
            }
            com.tencent.mm.plugin.appbrand.widget.input.r.f86375b.c(zaVar);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.p0
    public void x() {
        WeakReference weakReference = this.G;
        if (weakReference.get() != null) {
            int i16 = this.f86340p;
            HashMap map = new HashMap(1);
            map.put("inputId", Integer.valueOf(i16));
            p5 p5Var = (p5) weakReference.get();
            i iVar = this.f302628J;
            p5Var.a(this.H, iVar.r("ok", map));
            iVar.E(i16, this.I);
            iVar.D(i16, (p5) weakReference.get());
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.p0
    public void y() {
        za zaVar;
        WeakReference weakReference = this.G;
        if (weakReference.get() != null) {
            ((p5) weakReference.get()).a(this.H, this.f302628J.o("fail"));
            p5 p5Var = (p5) weakReference.get();
            if (p5Var == null || (zaVar = p5Var.L) == null) {
                return;
            }
            com.tencent.mm.plugin.appbrand.widget.input.r.f86375b.c(zaVar);
        }
    }
}
