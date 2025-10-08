package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.plugin.appbrand.ic;
import com.tencent.mm.plugin.appbrand.xb;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class m implements ic {

    /* renamed from: a */
    public final /* synthetic */ n f73697a;

    public m(n nVar) {
        this.f73697a = nVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.ic
    public void a() {
        n nVar = this.f73697a;
        nVar.getClass();
        nVar.f392057d = new WeakReference(null);
    }

    @Override // com.tencent.mm.plugin.appbrand.ic
    public void b(xb xbVar) {
        n nVar = this.f73697a;
        nVar.f392057d = new WeakReference(nVar.f73699m.U());
    }
}
