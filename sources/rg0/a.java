package rg0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes9.dex */
public final class a extends ug0.s {
    public a(b bVar) {
        super(bVar);
    }

    @Override // ug0.s, androidx.lifecycle.o
    public void a(androidx.lifecycle.x observer) {
        kotlin.jvm.internal.o.g(observer, "observer");
        super.a(observer);
        StringBuilder sb6 = new StringBuilder("addObserver totalCount:");
        ConcurrentHashMap concurrentHashMap = this.f372773d;
        sb6.append(concurrentHashMap != null ? Integer.valueOf(concurrentHashMap.size()) : null);
        sb6.append(" observer:");
        sb6.append(observer);
        m2.j("MicroMsg.Mvvm.PluginLifecycleRegistry", sb6.toString(), null);
    }

    @Override // ug0.s, androidx.lifecycle.o
    public void c(androidx.lifecycle.x observer) {
        kotlin.jvm.internal.o.g(observer, "observer");
        super.c(observer);
        StringBuilder sb6 = new StringBuilder("removeObserver totalCount:");
        ConcurrentHashMap concurrentHashMap = this.f372773d;
        sb6.append(concurrentHashMap != null ? Integer.valueOf(concurrentHashMap.size()) : null);
        sb6.append(" observer:");
        sb6.append(observer);
        m2.j("MicroMsg.Mvvm.PluginLifecycleRegistry", sb6.toString(), null);
    }
}
