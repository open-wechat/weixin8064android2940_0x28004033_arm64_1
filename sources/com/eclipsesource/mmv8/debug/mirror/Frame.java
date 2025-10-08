package com.eclipsesource.mmv8.debug.mirror;

import com.eclipsesource.mmv8.Releasable;
import com.eclipsesource.mmv8.V8Array;
import com.eclipsesource.mmv8.V8Object;

/* loaded from: classes8.dex */
public class Frame extends Mirror {
    private static final String ARGUMENT_COUNT = "argumentCount";
    private static final String ARGUMENT_NAME = "argumentName";
    private static final String ARGUMENT_VALUE = "argumentValue";
    private static final String COLUMN = "column";
    private static final String FUNC = "func";
    private static final String LINE = "line";
    private static final String LOCAL_COUNT = "localCount";
    private static final String LOCAL_NAME = "localName";
    private static final String LOCAL_VALUE = "localValue";
    private static final String NAME = "name";
    private static final String POSITION = "position";
    private static final String SCOPE = "scope";
    private static final String SCOPE_COUNT = "scopeCount";
    private static final String SCRIPT = "script";
    private static final String SOURCE_LOCATION = "sourceLocation";
    private static final String SOURCE_TEXT = "sourceText";

    public Frame(V8Object v8Object) {
        super(v8Object);
    }

    public int getArgumentCount() {
        return this.v8Object.executeIntegerFunction(ARGUMENT_COUNT, null);
    }

    public String getArgumentName(int i16) {
        V8Array v8Array = new V8Array(this.v8Object.getRuntime());
        v8Array.push(i16);
        try {
            return this.v8Object.executeStringFunction(ARGUMENT_NAME, v8Array);
        } finally {
            v8Array.release();
        }
    }

    public ValueMirror getArgumentValue(int i16) {
        V8Array v8Array = new V8Array(this.v8Object.getRuntime());
        v8Array.push(i16);
        Releasable releasable = null;
        try {
            V8Object v8ObjectExecuteObjectFunction = this.v8Object.executeObjectFunction(ARGUMENT_VALUE, v8Array);
            if (!Mirror.isValue(v8ObjectExecuteObjectFunction)) {
                throw new IllegalStateException("Argument value is not a ValueMirror");
            }
            ValueMirror valueMirror = new ValueMirror(v8ObjectExecuteObjectFunction);
            v8Array.release();
            if (v8ObjectExecuteObjectFunction != null) {
                v8ObjectExecuteObjectFunction.release();
            }
            return valueMirror;
        } catch (Throwable th6) {
            v8Array.release();
            if (0 != 0) {
                releasable.release();
            }
            throw th6;
        }
    }

    public FunctionMirror getFunction() {
        V8Object v8ObjectExecuteObjectFunction = null;
        try {
            v8ObjectExecuteObjectFunction = this.v8Object.executeObjectFunction(FUNC, null);
            return new FunctionMirror(v8ObjectExecuteObjectFunction);
        } finally {
            if (v8ObjectExecuteObjectFunction != null) {
                v8ObjectExecuteObjectFunction.release();
            }
        }
    }

    public int getLocalCount() {
        return this.v8Object.executeIntegerFunction(LOCAL_COUNT, null);
    }

    public String getLocalName(int i16) {
        V8Array v8Array = new V8Array(this.v8Object.getRuntime());
        v8Array.push(i16);
        try {
            return this.v8Object.executeStringFunction(LOCAL_NAME, v8Array);
        } finally {
            v8Array.release();
        }
    }

    public ValueMirror getLocalValue(int i16) {
        V8Array v8Array = new V8Array(this.v8Object.getRuntime());
        v8Array.push(i16);
        Releasable releasable = null;
        try {
            V8Object v8ObjectExecuteObjectFunction = this.v8Object.executeObjectFunction(LOCAL_VALUE, v8Array);
            if (!Mirror.isValue(v8ObjectExecuteObjectFunction)) {
                throw new IllegalStateException("Local value is not a ValueMirror");
            }
            ValueMirror valueMirrorCreateMirror = Mirror.createMirror(v8ObjectExecuteObjectFunction);
            v8Array.release();
            if (v8ObjectExecuteObjectFunction != null) {
                v8ObjectExecuteObjectFunction.release();
            }
            return valueMirrorCreateMirror;
        } catch (Throwable th6) {
            v8Array.release();
            if (0 != 0) {
                releasable.release();
            }
            throw th6;
        }
    }

    public Scope getScope(int i16) {
        V8Array v8Array = new V8Array(this.v8Object.getRuntime());
        v8Array.push(i16);
        V8Object v8ObjectExecuteObjectFunction = null;
        try {
            v8ObjectExecuteObjectFunction = this.v8Object.executeObjectFunction(SCOPE, v8Array);
            return new Scope(v8ObjectExecuteObjectFunction);
        } finally {
            v8Array.release();
            if (v8ObjectExecuteObjectFunction != null) {
                v8ObjectExecuteObjectFunction.release();
            }
        }
    }

    public int getScopeCount() {
        return this.v8Object.executeIntegerFunction(SCOPE_COUNT, null);
    }

    public SourceLocation getSourceLocation() {
        String string = null;
        V8Object v8ObjectExecuteObjectFunction = this.v8Object.executeObjectFunction(SOURCE_LOCATION, null);
        FunctionMirror function = getFunction();
        String scriptName = function.getScriptName();
        try {
            V8Object v8Object = (V8Object) v8ObjectExecuteObjectFunction.get(SCRIPT);
            if (v8Object != null) {
                string = v8Object.getString("name");
                v8Object.release();
            }
            if (string != null || scriptName == null) {
                scriptName = "undefined";
            }
            return new SourceLocation(scriptName, v8ObjectExecuteObjectFunction.getInteger(POSITION), v8ObjectExecuteObjectFunction.getInteger(LINE), v8ObjectExecuteObjectFunction.getInteger(COLUMN), v8ObjectExecuteObjectFunction.getString(SOURCE_TEXT));
        } finally {
            function.release();
            v8ObjectExecuteObjectFunction.release();
        }
    }

    @Override // com.eclipsesource.mmv8.debug.mirror.Mirror
    public boolean isFrame() {
        return true;
    }
}
