package com.eclipsesource.mmv8;

/* loaded from: classes8.dex */
public class V8Function extends V8Object {
    public V8Function(V8 v86, JavaCallback javaCallback) {
        super(v86, javaCallback);
    }

    public Object call(V8Object v8Object, V8Array v8Array) {
        this.f25625v8.checkThread();
        checkReleased();
        this.f25625v8.checkRuntime(v8Object);
        this.f25625v8.checkRuntime(v8Array);
        if (v8Object == null) {
            v8Object = this.f25625v8;
        }
        long handle = v8Array == null ? 0L : v8Array.getHandle();
        if (v8Object.isUndefined()) {
            v8Object = this.f25625v8;
        }
        long handle2 = v8Object.getHandle();
        V8 v86 = this.f25625v8;
        return v86.executeFunction(v86.getV8RuntimePtr(), handle2, this.objectHandle, handle);
    }

    @Override // com.eclipsesource.mmv8.V8Object, com.eclipsesource.mmv8.V8Value
    public V8Value createTwin() {
        return new V8Function(this.f25625v8);
    }

    @Override // com.eclipsesource.mmv8.V8Value
    public void initialize(long j16, Object obj) {
        if (obj == null) {
            super.initialize(j16, null);
            return;
        }
        long[] jArrInitNewV8Function = this.f25625v8.initNewV8Function(j16);
        this.f25625v8.createAndRegisterMethodDescriptor((JavaCallback) obj, jArrInitNewV8Function[1]);
        this.released = false;
        addObjectReference(jArrInitNewV8Function[0]);
    }

    @Override // com.eclipsesource.mmv8.V8Object
    public String toString() {
        return (this.released || this.f25625v8.isReleased()) ? "[Function released]" : super.toString();
    }

    public V8Function(V8 v86) {
        this(v86, null);
    }

    @Override // com.eclipsesource.mmv8.V8Object, com.eclipsesource.mmv8.V8Value
    public V8Function twin() {
        return (V8Function) super.twin();
    }
}
