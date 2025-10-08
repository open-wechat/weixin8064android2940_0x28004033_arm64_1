package com.tencent.mm.plugin.appbrand.jsapi.media;

import com.tencent.mm.plugin.appbrand.t8;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes12.dex */
public class x5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t8 f77285d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f77286e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WeakReference f77287f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f77288g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d6 f77289h;

    public x5(d6 d6Var, t8 t8Var, String str, WeakReference weakReference, int i16) {
        this.f77289h = d6Var;
        this.f77285d = t8Var;
        this.f77286e = str;
        this.f77287f = weakReference;
        this.f77288g = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strO;
        Iterator it = d6.f76928g.iterator();
        h65.j jVarA = null;
        while (it.hasNext() && (jVarA = ((z5) it.next()).a(this.f77285d.getRuntime(), this.f77286e)) == null) {
        }
        WeakReference weakReference = this.f77287f;
        if (weakReference.get() == null || !((t8) weakReference.get()).isRunning()) {
            return;
        }
        int i16 = this.f77288g;
        d6 d6Var = this.f77289h;
        if (jVarA == null) {
            ((t8) weakReference.get()).a(i16, d6Var.o("fail:file not found"));
            return;
        }
        int iOrdinal = ((c6) jVarA.a(0)).ordinal();
        if (iOrdinal == 0) {
            strO = d6Var.o("fail:file not found");
        } else if (iOrdinal != 2) {
            strO = d6Var.o("fail");
        } else {
            HashMap map = new HashMap(2);
            map.put("width", Integer.valueOf(((a6) jVarA.a(1)).f76871a));
            map.put("height", Integer.valueOf(((a6) jVarA.a(1)).f76872b));
            map.put("orientation", ((a6) jVarA.a(1)).f76873c);
            map.put("type", ((a6) jVarA.a(1)).f76874d);
            strO = d6Var.r("ok", map);
        }
        ((t8) weakReference.get()).a(i16, strO);
    }
}
