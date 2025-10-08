package com.tencent.mm.plugin.appbrand.task.preload;

/* loaded from: classes6.dex */
public enum i implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f83931d = null;

    i() {
    }

    @Override // zq.q
    public Object get() {
        Object appBrandBatchPreloadController = this.f83931d;
        if (appBrandBatchPreloadController == null) {
            synchronized (this) {
                appBrandBatchPreloadController = this.f83931d;
                if (appBrandBatchPreloadController == null) {
                    appBrandBatchPreloadController = new AppBrandBatchPreloadController();
                    this.f83931d = appBrandBatchPreloadController;
                }
            }
        }
        return (AppBrandBatchPreloadController) appBrandBatchPreloadController;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return g.f83927a;
            case "onProcess":
                return h.f83928a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(AppBrandBatchPreloadController.class.getName());
    }
}
