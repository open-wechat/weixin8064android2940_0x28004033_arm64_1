package com.eclipsesource.mmv8.debug.mirror;

import com.eclipsesource.mmv8.V8Array;
import com.eclipsesource.mmv8.V8Object;

/* loaded from: classes8.dex */
public class ObjectMirror extends ValueMirror {
    private static final String PROPERTIES = "properties";
    private static final String PROPERTY_NAMES = "propertyNames";

    /* loaded from: classes6.dex */
    public enum PropertyKind {
        Named(1),
        Indexed(2);

        int index;

        PropertyKind(int i16) {
            this.index = i16;
        }
    }

    public ObjectMirror(V8Object v8Object) {
        super(v8Object);
    }

    public PropertiesArray getProperties(PropertyKind propertyKind, int i16) {
        V8Array v8Array = new V8Array(this.v8Object.getRuntime());
        v8Array.push(propertyKind.index);
        v8Array.push(i16);
        V8Array v8ArrayExecuteArrayFunction = null;
        try {
            v8ArrayExecuteArrayFunction = this.v8Object.executeArrayFunction(PROPERTIES, v8Array);
            return new PropertiesArray(v8ArrayExecuteArrayFunction);
        } finally {
            v8Array.release();
            if (v8ArrayExecuteArrayFunction != null && !v8ArrayExecuteArrayFunction.isReleased()) {
                v8ArrayExecuteArrayFunction.release();
            }
        }
    }

    public String[] getPropertyNames(PropertyKind propertyKind, int i16) {
        V8Array v8Array = new V8Array(this.v8Object.getRuntime());
        v8Array.push(propertyKind.index);
        v8Array.push(i16);
        V8Array v8ArrayExecuteArrayFunction = null;
        try {
            v8ArrayExecuteArrayFunction = this.v8Object.executeArrayFunction(PROPERTY_NAMES, v8Array);
            int length = v8ArrayExecuteArrayFunction.length();
            String[] strArr = new String[length];
            for (int i17 = 0; i17 < length; i17++) {
                strArr[i17] = v8ArrayExecuteArrayFunction.getString(i17);
            }
            v8Array.release();
            v8ArrayExecuteArrayFunction.release();
            return strArr;
        } catch (Throwable th6) {
            v8Array.release();
            if (v8ArrayExecuteArrayFunction != null) {
                v8ArrayExecuteArrayFunction.release();
            }
            throw th6;
        }
    }

    @Override // com.eclipsesource.mmv8.debug.mirror.Mirror
    public boolean isObject() {
        return true;
    }

    @Override // com.eclipsesource.mmv8.debug.mirror.Mirror
    public String toString() {
        return this.v8Object.toString();
    }
}
