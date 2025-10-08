package com.tencent.kinda.modularize;

import com.tencent.kinda.ConstructProxy;
import java.util.HashMap;

/* loaded from: classes10.dex */
public abstract class KindaModule {
    private HashMap<String, Class> nativeModuleMap = new HashMap<>();
    private HashMap<String, Class> nativeViewMap = new HashMap<>();

    public abstract void configModule();

    public void initModuleInner() {
        for (String str : this.nativeModuleMap.keySet()) {
            ConstructProxy.proxyDefaultConstructor(this.nativeModuleMap.get(str), str);
        }
        for (String str2 : this.nativeViewMap.keySet()) {
            ConstructProxy.proxyDefaultConstructor(this.nativeViewMap.get(str2), str2);
        }
    }

    public abstract void onAppCreate();

    public void registerNativeModule(String str, Class cls) {
        if (str == null || cls == null) {
            return;
        }
        this.nativeModuleMap.put(str, cls);
    }

    public void registerView(String str, Class cls) {
        if (str == null || cls == null) {
            return;
        }
        this.nativeViewMap.put(str, cls);
    }
}
