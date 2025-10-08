package com.tencent.mm.plugin.appbrand.widget.input.autofill;

import android.view.KeyEvent;
import android.widget.EditText;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.widget.input.d4;
import com.tencent.mm.plugin.appbrand.widget.input.s4;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class p implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeakReference f86090a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WeakReference f86091b;

    public p(WeakReference weakReference, WeakReference weakReference2) {
        this.f86090a = weakReference;
        this.f86091b = weakReference2;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.autofill.e0
    public void a(String str, d0 d0Var) {
        KeyEvent.Callback callback = (EditText) this.f86090a.get();
        p5 p5Var = (p5) this.f86091b.get();
        if (callback == null || p5Var == null) {
            return;
        }
        int inputId = ((d4) ((s4) callback)).getInputId();
        q qVar = new q();
        HashMap map = new HashMap();
        map.put(gl.d4.COL_ID, str);
        map.put("type", d0Var.name().toLowerCase());
        map.put("inputId", Integer.valueOf(inputId));
        qVar.u(p5Var);
        qVar.t(map);
        qVar.m();
    }
}
