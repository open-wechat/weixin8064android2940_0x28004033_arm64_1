package com.tencent.wechat.zidl;

import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0001J\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\n\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rR\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/wechat/zidl/BridgeMapKotlin;", "", "()V", "interfaceMap", "", "", "delete", "item", "size", "", "transfer", "handle", "className", "", "zidl_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes6.dex */
public final class BridgeMapKotlin {
    private final Map<Object, Long> interfaceMap = new HashMap();

    public final long delete(Object item) {
        long jLongValue;
        o.g(item, "item");
        synchronized (BridgeMapKotlin.class) {
            Long lRemove = this.interfaceMap.remove(item);
            o.d(lRemove);
            jLongValue = lRemove.longValue();
        }
        return jLongValue;
    }

    public final int size() {
        int size;
        synchronized (BridgeMapKotlin.class) {
            size = this.interfaceMap.size();
        }
        return size;
    }

    public final Object transfer(long handle, String className) {
        o.g(className, "className");
        synchronized (BridgeMapKotlin.class) {
            try {
                AtomicReference atomicReference = new AtomicReference();
                if (handle == 0) {
                    throw new NullPointerException();
                }
                for (Map.Entry<Object, Long> entry : this.interfaceMap.entrySet()) {
                    Object key = entry.getKey();
                    if (entry.getValue().longValue() == handle) {
                        atomicReference.set(key);
                    }
                }
                if (atomicReference.get() != null) {
                    return atomicReference.get();
                }
                try {
                    Object obj = Class.forName(className).getConstructor(Long.TYPE).newInstance(Long.valueOf(handle));
                    Long lValueOf = Long.valueOf(handle);
                    Map<Object, Long> map = this.interfaceMap;
                    o.f(obj, "obj");
                    map.put(obj, lValueOf);
                    return obj;
                } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
                    throw new NullPointerException();
                }
            } catch (ClassNotFoundException unused2) {
                throw new NullPointerException();
            }
        }
    }
}
