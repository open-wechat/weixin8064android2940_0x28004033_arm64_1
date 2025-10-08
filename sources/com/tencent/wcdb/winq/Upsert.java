package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes10.dex */
public class Upsert extends Identifier {
    public Upsert() {
        this.cppObj = createCppObj();
    }

    private static native void configDoNothing(long j16);

    private static native void configDoUpdate(long j16);

    private static native void configIndexedColumn(long j16, int i16, long[] jArr, String[] strArr);

    private static native void configSetColumns(long j16, int i16, long[] jArr, String[] strArr);

    private static native void configToValue(long j16, int i16, long j17, double d16, String str);

    private static native void configWhere(long j16, long j17);

    private static native long createCppObj();

    public Upsert doNoThing() {
        configDoNothing(this.cppObj);
        return this;
    }

    public Upsert doUpdate() {
        configDoUpdate(this.cppObj);
        return this;
    }

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 23;
    }

    public Upsert indexedBy(String... strArr) {
        configIndexedColumn(this.cppObj, 6, null, strArr);
        return this;
    }

    public Upsert onConflict() {
        return this;
    }

    public Upsert set(String... strArr) {
        configSetColumns(this.cppObj, 6, null, strArr);
        return this;
    }

    public Upsert to(boolean z16) {
        configToValue(this.cppObj, 2, z16 ? 1L : 0L, 0.0d, null);
        return this;
    }

    public Upsert where(Expression expression) {
        configWhere(this.cppObj, CppObject.get((CppObject) expression));
        return this;
    }

    public Upsert indexedBy(IndexedColumnConvertible... indexedColumnConvertibleArr) {
        if (indexedColumnConvertibleArr.length == 0) {
            return this;
        }
        long[] jArr = new long[indexedColumnConvertibleArr.length];
        for (int i16 = 0; i16 < indexedColumnConvertibleArr.length; i16++) {
            jArr[i16] = CppObject.get(indexedColumnConvertibleArr[i16]);
        }
        configIndexedColumn(this.cppObj, Identifier.getCppType(indexedColumnConvertibleArr[0]), jArr, null);
        return this;
    }

    public Upsert set(Column... columnArr) {
        if (columnArr.length == 0) {
            return this;
        }
        long[] jArr = new long[columnArr.length];
        for (int i16 = 0; i16 < columnArr.length; i16++) {
            jArr[i16] = CppObject.get((CppObject) columnArr[i16]);
        }
        configSetColumns(this.cppObj, Identifier.getCppType((Identifier) columnArr[0]), jArr, null);
        return this;
    }

    public Upsert to(byte b16) {
        configToValue(this.cppObj, 3, b16, 0.0d, null);
        return this;
    }

    public Upsert to(short s16) {
        configToValue(this.cppObj, 3, s16, 0.0d, null);
        return this;
    }

    public Upsert to(int i16) {
        configToValue(this.cppObj, 3, i16, 0.0d, null);
        return this;
    }

    public Upsert to(long j16) {
        configToValue(this.cppObj, 3, j16, 0.0d, null);
        return this;
    }

    public Upsert to(float f16) {
        configToValue(this.cppObj, 5, 0L, f16, null);
        return this;
    }

    public Upsert to(double d16) {
        configToValue(this.cppObj, 5, 0L, d16, null);
        return this;
    }

    public Upsert to(String str) {
        if (str != null) {
            configToValue(this.cppObj, 6, 0L, 0.0d, str);
        } else {
            configToValue(this.cppObj, 1, 0L, 0.0d, null);
        }
        return this;
    }

    public Upsert to(ExpressionConvertible expressionConvertible) {
        configToValue(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 0.0d, null);
        return this;
    }
}
