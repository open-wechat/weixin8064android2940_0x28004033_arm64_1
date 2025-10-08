package com.tencent.mm.plugin.appbrand.widget.input;

import android.view.KeyEvent;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class r0 implements q4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeakReference f86377a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f86378b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f86379c;

    public r0(v0 v0Var, WeakReference weakReference, f fVar, String str) {
        this.f86377a = weakReference;
        this.f86378b = fVar;
        this.f86379c = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.q4
    public boolean a(int i16, KeyEvent keyEvent) {
        f fVar = this.f86378b;
        if (i16 != 67) {
            return false;
        }
        com.tencent.mm.plugin.appbrand.page.p5 p5Var = (com.tencent.mm.plugin.appbrand.page.p5) this.f86377a.get();
        if (p5Var == null) {
            return true;
        }
        try {
            int i17 = fVar.f86178f;
            m51.u uVar = new m51.u();
            uVar.f76779f = new JSONObject().put("value", fVar.n().getText().toString()).put("data", this.f86379c).put("cursor", 0).put("inputId", i17).put("keyCode", 8).toString();
            p5Var.j(uVar, null);
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandInputJsApiHandler", "onKeyUpPostIme DEL, e = %s", e16);
            return true;
        }
    }
}
