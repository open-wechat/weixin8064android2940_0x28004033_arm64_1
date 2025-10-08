package com.eclipsesource.mmv8;

/* loaded from: classes8.dex */
public class V8Array extends V8Object {

    public static class Undefined extends V8Array {
        @Override // com.eclipsesource.mmv8.V8Object
        public V8Object add(String str, boolean z16) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Object
        public V8Object addUndefined(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Object
        public boolean contains(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Value
        public boolean equals(Object obj) {
            return (obj instanceof V8Object) && ((V8Object) obj).isUndefined();
        }

        @Override // com.eclipsesource.mmv8.V8Object
        public V8Array executeArrayFunction(String str, V8Array v8Array) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Object
        public boolean executeBooleanFunction(String str, V8Array v8Array) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Object
        public double executeDoubleFunction(String str, V8Array v8Array) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Object
        public int executeIntegerFunction(String str, V8Array v8Array) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Object
        public V8Object executeObjectFunction(String str, V8Array v8Array) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Object
        public String executeStringFunction(String str, V8Array v8Array) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Object
        public void executeVoidFunction(String str, V8Array v8Array) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Array
        public Object get(int i16) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Object
        public V8Array getArray(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Object
        public boolean getBoolean(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Array
        public boolean[] getBooleans(int i16, int i17) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Array
        public byte getByte(int i16) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Array
        public byte[] getBytes(int i16, int i17) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Object
        public double getDouble(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Array
        public double[] getDoubles(int i16, int i17) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Object
        public int getInteger(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Array
        public int[] getIntegers(int i16, int i17) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Object
        public String[] getKeys() {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Object
        public V8Object getObject(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Value
        public V8 getRuntime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Object
        public String getString(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Array
        public String[] getStrings(int i16, int i17) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Object
        public int getType(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Value
        public int hashCode() {
            return 919;
        }

        @Override // com.eclipsesource.mmv8.V8Value
        public boolean isReleased() {
            return false;
        }

        @Override // com.eclipsesource.mmv8.V8Value
        public boolean isUndefined() {
            return true;
        }

        @Override // com.eclipsesource.mmv8.V8Array
        public int length() {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Array
        public V8Array push(boolean z16) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Array
        public V8Array pushUndefined() {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Object
        public V8Object registerJavaMethod(JavaCallback javaCallback, String str) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Value, com.eclipsesource.mmv8.Releasable
        public void release() {
        }

        @Override // com.eclipsesource.mmv8.V8Object
        public V8Object setPrototype(V8Object v8Object) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Array, com.eclipsesource.mmv8.V8Object
        public String toString() {
            return "undefined";
        }

        @Override // com.eclipsesource.mmv8.V8Object
        public V8Object add(String str, double d16) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Array
        public V8Array getArray(int i16) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Array
        public boolean getBoolean(int i16) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Array
        public int getBooleans(int i16, int i17, boolean[] zArr) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Array
        public int getBytes(int i16, int i17, byte[] bArr) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Array
        public double getDouble(int i16) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Array
        public int getDoubles(int i16, int i17, double[] dArr) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Array
        public int getInteger(int i16) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Array
        public int getIntegers(int i16, int i17, int[] iArr) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Array
        public V8Object getObject(int i16) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Array
        public String getString(int i16) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Array
        public int getStrings(int i16, int i17, String[] strArr) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Array
        public int getType() {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Array
        public V8Array push(double d16) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Object
        public V8Object registerJavaMethod(JavaVoidCallback javaVoidCallback, String str) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Object
        public V8Object add(String str, int i16) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Array
        public int getType(int i16) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Array
        public V8Array push(int i16) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Object
        public V8Object registerJavaMethod(Object obj, String str, String str2, Class<?>[] clsArr, boolean z16) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Object
        public V8Object add(String str, String str2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Array
        public int getType(int i16, int i17) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Array
        public V8Array push(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Array, com.eclipsesource.mmv8.V8Object, com.eclipsesource.mmv8.V8Value
        public Undefined twin() {
            return (Undefined) super.twin();
        }

        @Override // com.eclipsesource.mmv8.V8Object
        public V8Object add(String str, V8Value v8Value) {
            throw new UnsupportedOperationException();
        }

        @Override // com.eclipsesource.mmv8.V8Array
        public V8Array push(V8Value v8Value) {
            throw new UnsupportedOperationException();
        }
    }

    public V8Array() {
    }

    @Override // com.eclipsesource.mmv8.V8Object, com.eclipsesource.mmv8.V8Value
    public V8Value createTwin() {
        return new V8Array(this.f25625v8);
    }

    public Object get(int i16) {
        this.f25625v8.checkThread();
        checkReleased();
        V8 v86 = this.f25625v8;
        return v86.arrayGet(v86.getV8RuntimePtr(), 6, this.objectHandle, i16);
    }

    public V8Array getArray(int i16) {
        this.f25625v8.checkThread();
        checkReleased();
        V8 v86 = this.f25625v8;
        Object objArrayGet = v86.arrayGet(v86.getV8RuntimePtr(), 5, this.objectHandle, i16);
        if (objArrayGet == null || (objArrayGet instanceof V8Array)) {
            return (V8Array) objArrayGet;
        }
        throw new V8ResultUndefined();
    }

    public boolean getBoolean(int i16) {
        this.f25625v8.checkThread();
        checkReleased();
        V8 v86 = this.f25625v8;
        return v86.arrayGetBoolean(v86.getV8RuntimePtr(), getHandle(), i16);
    }

    public boolean[] getBooleans(int i16, int i17) {
        this.f25625v8.checkThread();
        checkReleased();
        V8 v86 = this.f25625v8;
        return v86.arrayGetBooleans(v86.getV8RuntimePtr(), getHandle(), i16, i17);
    }

    public byte getByte(int i16) {
        this.f25625v8.checkThread();
        checkReleased();
        V8 v86 = this.f25625v8;
        return v86.arrayGetByte(v86.getV8RuntimePtr(), getHandle(), i16);
    }

    public byte[] getBytes(int i16, int i17) {
        this.f25625v8.checkThread();
        checkReleased();
        V8 v86 = this.f25625v8;
        return v86.arrayGetBytes(v86.getV8RuntimePtr(), getHandle(), i16, i17);
    }

    public double getDouble(int i16) {
        this.f25625v8.checkThread();
        checkReleased();
        V8 v86 = this.f25625v8;
        return v86.arrayGetDouble(v86.getV8RuntimePtr(), getHandle(), i16);
    }

    public double[] getDoubles(int i16, int i17) {
        this.f25625v8.checkThread();
        checkReleased();
        V8 v86 = this.f25625v8;
        return v86.arrayGetDoubles(v86.getV8RuntimePtr(), getHandle(), i16, i17);
    }

    public int getInteger(int i16) {
        this.f25625v8.checkThread();
        checkReleased();
        V8 v86 = this.f25625v8;
        return v86.arrayGetInteger(v86.getV8RuntimePtr(), getHandle(), i16);
    }

    public int[] getIntegers(int i16, int i17) {
        this.f25625v8.checkThread();
        checkReleased();
        V8 v86 = this.f25625v8;
        return v86.arrayGetIntegers(v86.getV8RuntimePtr(), getHandle(), i16, i17);
    }

    public V8Object getObject(int i16) {
        this.f25625v8.checkThread();
        checkReleased();
        V8 v86 = this.f25625v8;
        Object objArrayGet = v86.arrayGet(v86.getV8RuntimePtr(), 6, this.objectHandle, i16);
        if (objArrayGet == null || (objArrayGet instanceof V8Object)) {
            return (V8Object) objArrayGet;
        }
        throw new V8ResultUndefined();
    }

    public String getString(int i16) {
        this.f25625v8.checkThread();
        checkReleased();
        V8 v86 = this.f25625v8;
        return v86.arrayGetString(v86.getV8RuntimePtr(), getHandle(), i16);
    }

    public String[] getStrings(int i16, int i17) {
        this.f25625v8.checkThread();
        checkReleased();
        V8 v86 = this.f25625v8;
        return v86.arrayGetStrings(v86.getV8RuntimePtr(), getHandle(), i16, i17);
    }

    public int getType(int i16) {
        this.f25625v8.checkThread();
        checkReleased();
        V8 v86 = this.f25625v8;
        return v86.getType(v86.getV8RuntimePtr(), getHandle(), i16);
    }

    @Override // com.eclipsesource.mmv8.V8Value
    public void initialize(long j16, Object obj) {
        long jInitNewV8Array = this.f25625v8.initNewV8Array(j16);
        this.released = false;
        addObjectReference(jInitNewV8Array);
    }

    public int length() {
        this.f25625v8.checkThread();
        checkReleased();
        V8 v86 = this.f25625v8;
        return v86.arrayGetSize(v86.getV8RuntimePtr(), getHandle());
    }

    public V8Array push(int i16) {
        this.f25625v8.checkThread();
        checkReleased();
        V8 v86 = this.f25625v8;
        v86.addArrayIntItem(v86.getV8RuntimePtr(), getHandle(), i16);
        return this;
    }

    public V8Array pushNull() {
        this.f25625v8.checkThread();
        checkReleased();
        V8 v86 = this.f25625v8;
        v86.addArrayNullItem(v86.getV8RuntimePtr(), getHandle());
        return this;
    }

    public V8Array pushUndefined() {
        this.f25625v8.checkThread();
        checkReleased();
        V8 v86 = this.f25625v8;
        v86.addArrayUndefinedItem(v86.getV8RuntimePtr(), getHandle());
        return this;
    }

    @Override // com.eclipsesource.mmv8.V8Object
    public String toString() {
        return (this.released || this.f25625v8.isReleased()) ? "[Array released]" : super.toString();
    }

    public V8Array(V8 v86) {
        super(v86);
        v86.checkThread();
    }

    @Override // com.eclipsesource.mmv8.V8Object, com.eclipsesource.mmv8.V8Value
    public V8Array twin() {
        return (V8Array) super.twin();
    }

    public V8Array(V8 v86, Object obj) {
        super(v86, obj);
    }

    public int getBooleans(int i16, int i17, boolean[] zArr) {
        this.f25625v8.checkThread();
        checkReleased();
        if (i17 <= zArr.length) {
            V8 v86 = this.f25625v8;
            return v86.arrayGetBooleans(v86.getV8RuntimePtr(), getHandle(), i16, i17, zArr);
        }
        throw new IndexOutOfBoundsException();
    }

    public int getBytes(int i16, int i17, byte[] bArr) {
        this.f25625v8.checkThread();
        checkReleased();
        if (i17 <= bArr.length) {
            V8 v86 = this.f25625v8;
            return v86.arrayGetBytes(v86.getV8RuntimePtr(), getHandle(), i16, i17, bArr);
        }
        throw new IndexOutOfBoundsException();
    }

    public int getDoubles(int i16, int i17, double[] dArr) {
        this.f25625v8.checkThread();
        checkReleased();
        if (i17 <= dArr.length) {
            V8 v86 = this.f25625v8;
            return v86.arrayGetDoubles(v86.getV8RuntimePtr(), getHandle(), i16, i17, dArr);
        }
        throw new IndexOutOfBoundsException();
    }

    public int getIntegers(int i16, int i17, int[] iArr) {
        this.f25625v8.checkThread();
        checkReleased();
        if (i17 <= iArr.length) {
            V8 v86 = this.f25625v8;
            return v86.arrayGetIntegers(v86.getV8RuntimePtr(), getHandle(), i16, i17, iArr);
        }
        throw new IndexOutOfBoundsException();
    }

    public int getStrings(int i16, int i17, String[] strArr) {
        this.f25625v8.checkThread();
        checkReleased();
        if (i17 <= strArr.length) {
            V8 v86 = this.f25625v8;
            return v86.arrayGetStrings(v86.getV8RuntimePtr(), getHandle(), i16, i17, strArr);
        }
        throw new IndexOutOfBoundsException();
    }

    public int getType() {
        this.f25625v8.checkThread();
        checkReleased();
        V8 v86 = this.f25625v8;
        return v86.getArrayType(v86.getV8RuntimePtr(), getHandle());
    }

    public V8Array push(boolean z16) {
        this.f25625v8.checkThread();
        checkReleased();
        V8 v86 = this.f25625v8;
        v86.addArrayBooleanItem(v86.getV8RuntimePtr(), getHandle(), z16);
        return this;
    }

    public int getType(int i16, int i17) {
        this.f25625v8.checkThread();
        checkReleased();
        V8 v86 = this.f25625v8;
        return v86.getType(v86.getV8RuntimePtr(), getHandle(), i16, i17);
    }

    public V8Array push(double d16) {
        this.f25625v8.checkThread();
        checkReleased();
        V8 v86 = this.f25625v8;
        v86.addArrayDoubleItem(v86.getV8RuntimePtr(), getHandle(), d16);
        return this;
    }

    public V8Array push(String str) {
        this.f25625v8.checkThread();
        checkReleased();
        if (str == null) {
            V8 v86 = this.f25625v8;
            v86.addArrayNullItem(v86.getV8RuntimePtr(), getHandle());
        } else if (str.equals(V8.getUndefined())) {
            V8 v87 = this.f25625v8;
            v87.addArrayUndefinedItem(v87.getV8RuntimePtr(), getHandle());
        } else {
            V8 v88 = this.f25625v8;
            v88.addArrayStringItem(v88.getV8RuntimePtr(), getHandle(), str);
        }
        return this;
    }

    public V8Array push(V8Value v8Value) {
        this.f25625v8.checkThread();
        checkReleased();
        this.f25625v8.checkRuntime(v8Value);
        if (v8Value == null) {
            V8 v86 = this.f25625v8;
            v86.addArrayNullItem(v86.getV8RuntimePtr(), getHandle());
        } else if (v8Value.equals(V8.getUndefined())) {
            V8 v87 = this.f25625v8;
            v87.addArrayUndefinedItem(v87.getV8RuntimePtr(), getHandle());
        } else {
            V8 v88 = this.f25625v8;
            v88.addArrayObjectItem(v88.getV8RuntimePtr(), getHandle(), v8Value.getHandle());
        }
        return this;
    }

    public V8Array push(Object obj) {
        this.f25625v8.checkThread();
        checkReleased();
        if (obj instanceof V8Value) {
            this.f25625v8.checkRuntime((V8Value) obj);
        }
        if (obj == null) {
            V8 v86 = this.f25625v8;
            v86.addArrayNullItem(v86.getV8RuntimePtr(), getHandle());
        } else if (obj.equals(V8.getUndefined())) {
            V8 v87 = this.f25625v8;
            v87.addArrayUndefinedItem(v87.getV8RuntimePtr(), getHandle());
        } else if (obj instanceof Double) {
            V8 v88 = this.f25625v8;
            v88.addArrayDoubleItem(v88.getV8RuntimePtr(), getHandle(), ((Double) obj).doubleValue());
        } else if (obj instanceof Integer) {
            V8 v89 = this.f25625v8;
            v89.addArrayIntItem(v89.getV8RuntimePtr(), getHandle(), ((Integer) obj).intValue());
        } else if (obj instanceof Float) {
            V8 v810 = this.f25625v8;
            v810.addArrayDoubleItem(v810.getV8RuntimePtr(), getHandle(), ((Float) obj).doubleValue());
        } else if (obj instanceof Number) {
            V8 v811 = this.f25625v8;
            v811.addArrayDoubleItem(v811.getV8RuntimePtr(), getHandle(), ((Number) obj).doubleValue());
        } else if (obj instanceof Boolean) {
            V8 v812 = this.f25625v8;
            v812.addArrayBooleanItem(v812.getV8RuntimePtr(), getHandle(), ((Boolean) obj).booleanValue());
        } else if (obj instanceof String) {
            V8 v813 = this.f25625v8;
            v813.addArrayStringItem(v813.getV8RuntimePtr(), getHandle(), (String) obj);
        } else if (obj instanceof V8Value) {
            V8 v814 = this.f25625v8;
            v814.addArrayObjectItem(v814.getV8RuntimePtr(), getHandle(), ((V8Value) obj).getHandle());
        } else {
            throw new IllegalArgumentException();
        }
        return this;
    }
}
