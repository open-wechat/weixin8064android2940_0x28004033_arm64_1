package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.plugin.finder.convert.Cif;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class wa implements p42.b {

    /* renamed from: a */
    public final /* synthetic */ WeakReference f125250a;

    public wa(WeakReference weakReference) {
        this.f125250a = weakReference;
    }

    @Override // p42.b
    public void a(p42.g result) {
        na naVar;
        kotlin.jvm.internal.o.g(result, "result");
        WeakReference weakReference = this.f125250a;
        if (weakReference == null || (naVar = (na) weakReference.get()) == null) {
            return;
        }
        Cif cif = (Cif) naVar;
        com.tencent.mm.plugin.finder.convert.pf.o(cif.f98012b, cif.f98013c, cif.f98011a);
    }
}
