package com.tencent.mm.plugin.appbrand.widget.input;

import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class s0 implements z4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeakReference f86384a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f86385b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f86386c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f86387d;

    public s0(v0 v0Var, WeakReference weakReference, f fVar, int i16, String str) {
        this.f86384a = weakReference;
        this.f86385b = fVar;
        this.f86386c = i16;
        this.f86387d = str;
    }

    public void a(String str, int i16, y4 y4Var) {
        try {
            com.tencent.mm.plugin.appbrand.page.p5 p5Var = (com.tencent.mm.plugin.appbrand.page.p5) this.f86384a.get();
            if (p5Var == null) {
                return;
            }
            JSONObject jSONObjectPut = new JSONObject().put("value", str).put("keyCode", (int) ((d4) ((s4) this.f86385b.n())).getLastKeyPressed()).put("inputId", this.f86386c).put("cursor", i16);
            String str2 = null;
            if (y4.CHANGED.equals(y4Var)) {
                m51.u uVar = new m51.u();
                uVar.f76779f = jSONObjectPut.put("data", this.f86387d).toString();
                p5Var.j(uVar, null);
                return;
            }
            int iOrdinal = y4Var.ordinal();
            if (iOrdinal == 0) {
                str2 = "onKeyboardComplete";
            } else if (iOrdinal == 1) {
                str2 = "onKeyboardConfirm";
            }
            if (x8.K0(str2)) {
                return;
            }
            p5Var.e(str2, jSONObjectPut.toString(), 0);
        } catch (Exception unused) {
        }
    }
}
