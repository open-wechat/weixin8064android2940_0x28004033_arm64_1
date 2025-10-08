package com.tencent.mm.plugin.lite.logic;

/* loaded from: classes.dex */
public enum q2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f135389d = null;

    q2() {
    }

    @Override // zq.q
    public Object get() {
        Object liteAppUDRCheckService = this.f135389d;
        if (liteAppUDRCheckService == null) {
            synchronized (this) {
                liteAppUDRCheckService = this.f135389d;
                if (liteAppUDRCheckService == null) {
                    liteAppUDRCheckService = new LiteAppUDRCheckService();
                    this.f135389d = liteAppUDRCheckService;
                }
            }
        }
        return (LiteAppUDRCheckService) liteAppUDRCheckService;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        if (str.equals("creator")) {
            return Void.class;
        }
        return null;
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
        return "provider ".concat(LiteAppUDRCheckService.class.getName());
    }
}
