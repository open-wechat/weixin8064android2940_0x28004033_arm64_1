package com.eclipsesource.mmv8;

/* loaded from: classes8.dex */
final class V8ContextSessionMgr {
    private V8ContextWrapper currentContext;

    /* renamed from: v8, reason: collision with root package name */
    private final V8 f25623v8;

    public V8ContextSessionMgr(V8 v86) {
        this.f25623v8 = v86;
    }

    public void enterContext(V8ContextWrapper v8ContextWrapper) {
        if (v8ContextWrapper == null || v8ContextWrapper.equals(this.currentContext)) {
            return;
        }
        this.f25623v8.switchV8Context(v8ContextWrapper.getPtr());
        this.currentContext = v8ContextWrapper;
    }

    public void releaseContext(V8ContextWrapper v8ContextWrapper) {
        if (v8ContextWrapper == null) {
            return;
        }
        this.f25623v8.releaseV8Context(v8ContextWrapper.getPtr());
    }
}
