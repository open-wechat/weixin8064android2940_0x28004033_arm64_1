package ug0;

import android.content.Context;
import androidx.lifecycle.c1;

/* loaded from: classes9.dex */
public abstract class g extends c1 {

    /* renamed from: e */
    public static final f f372751e = new f(null);

    /* renamed from: d */
    public final o f372752d;

    public g(o service) {
        kotlin.jvm.internal.o.g(service, "service");
        this.f372752d = service;
    }

    public static final g B3(o oVar, Class cls) {
        return f372751e.a(oVar, cls);
    }

    public void A3(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
    }

    public final void C3(di5.l observer) {
        kotlin.jvm.internal.o.g(observer, "observer");
        o oVar = this.f372752d;
        ft4.f fVarDa = oVar.da();
        if (fVarDa != null) {
            fVarDa.r(oVar, observer);
        }
    }

    public void D3(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
    }

    public void E3(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
    }

    public void F3(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
    }

    public void G3() {
    }
}
