package com.tencent.mm.plugin.mvvmlist;

import c75.r;
import c75.s;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B;\u0012\u001e\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00040\u00070\u0006\u0012\u0012\u0010\f\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00040\u0007\u00a2\u0006\u0004\b\u0010\u0010\u0011J\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R/\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00040\u00070\u00068\u0006\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR#\u0010\f\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00040\u00078\u0006\u00a2\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/plugin/mvvmlist/MapItemConvertFactory;", "Lc75/s;", "", "type", "Lc75/r;", "getItemConvert", "", "Ljava/lang/Class;", "map", "Ljava/util/Map;", "getMap", "()Ljava/util/Map;", "defaultConvert", "Ljava/lang/Class;", "getDefaultConvert", "()Ljava/lang/Class;", "<init>", "(Ljava/util/Map;Ljava/lang/Class;)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class MapItemConvertFactory implements s {
    private final Class<? extends r> defaultConvert;
    private final Map<Integer, Class<? extends r>> map;

    /* JADX WARN: Multi-variable type inference failed */
    public MapItemConvertFactory(Map<Integer, ? extends Class<? extends r>> map, Class<? extends r> defaultConvert) {
        o.g(map, "map");
        o.g(defaultConvert, "defaultConvert");
        this.map = map;
        this.defaultConvert = defaultConvert;
    }

    public final Class<? extends r> getDefaultConvert() {
        return this.defaultConvert;
    }

    @Override // c75.s
    public r getItemConvert(int type) throws IllegalAccessException, InstantiationException {
        Class<? extends r> cls = this.map.get(Integer.valueOf(type));
        r rVarNewInstance = cls != null ? cls.newInstance() : null;
        if (rVarNewInstance != null) {
            return rVarNewInstance;
        }
        r rVarNewInstance2 = this.defaultConvert.newInstance();
        o.f(rVarNewInstance2, "newInstance(...)");
        return rVarNewInstance2;
    }

    public final Map<Integer, Class<? extends r>> getMap() {
        return this.map;
    }
}
