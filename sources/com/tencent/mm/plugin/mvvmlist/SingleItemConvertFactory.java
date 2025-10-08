package com.tencent.mm.plugin.mvvmlist;

import c75.r;
import c75.s;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0007\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00040\u0006\u00a2\u0006\u0004\b\u000b\u0010\fJ\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R#\u0010\u0007\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00040\u00068\u0006\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\u00a8\u0006\r"}, d2 = {"Lcom/tencent/mm/plugin/mvvmlist/SingleItemConvertFactory;", "Lc75/s;", "", "type", "Lc75/r;", "getItemConvert", "Ljava/lang/Class;", "clazz", "Ljava/lang/Class;", "getClazz", "()Ljava/lang/Class;", "<init>", "(Ljava/lang/Class;)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class SingleItemConvertFactory implements s {
    private final Class<? extends r> clazz;

    public SingleItemConvertFactory(Class<? extends r> clazz) {
        o.g(clazz, "clazz");
        this.clazz = clazz;
    }

    public final Class<? extends r> getClazz() {
        return this.clazz;
    }

    @Override // c75.s
    public r getItemConvert(int type) throws IllegalAccessException, InstantiationException {
        r rVarNewInstance = this.clazz.newInstance();
        o.f(rVarNewInstance, "newInstance(...)");
        return rVarNewInstance;
    }
}
