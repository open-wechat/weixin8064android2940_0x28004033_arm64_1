package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes10.dex */
public class StatementUpdate extends Statement {
    public StatementUpdate() {
        this.cppObj = createCppObj();
    }

    private static native void configColumns(long j16, int i16, long[] jArr, String[] strArr);

    private static native void configColumnsToBindParameters(long j16, int i16, long[] jArr, String[] strArr);

    private static native void configColumnsToValues(long j16, int i16, long[] jArr, String[] strArr, int[] iArr, long[] jArr2, double[] dArr, String[] strArr2);

    private static native void configCondition(long j16, long j17);

    private static native void configConflictAction(long j16, int i16);

    private static native void configLimitCount(long j16, int i16, long j17);

    private static native void configLimitRange(long j16, int i16, long j17, int i17, long j18);

    private static native void configOffset(long j16, int i16, long j17);

    private static native void configOrders(long j16, long[] jArr);

    private static native void configRecursive(long j16);

    private static native void configTable(long j16, int i16, long j17, String str);

    private static native void configToValue(long j16, int i16, long j17, double d16, String str);

    private static native void configWith(long j16, long[] jArr);

    private static native long createCppObj();

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 45;
    }

    public StatementUpdate limit(long j16, long j17) {
        configLimitRange(this.cppObj, 3, j16, 3, j17);
        return this;
    }

    public StatementUpdate offset(long j16) {
        configOffset(this.cppObj, 3, j16);
        return this;
    }

    public StatementUpdate orAbort() {
        configConflictAction(this.cppObj, ConflictAction.Abort.ordinal());
        return this;
    }

    public StatementUpdate orFail() {
        configConflictAction(this.cppObj, ConflictAction.Fail.ordinal());
        return this;
    }

    public StatementUpdate orIgnore() {
        configConflictAction(this.cppObj, ConflictAction.Ignore.ordinal());
        return this;
    }

    public StatementUpdate orReplace() {
        configConflictAction(this.cppObj, ConflictAction.Replace.ordinal());
        return this;
    }

    public StatementUpdate orRollback() {
        configConflictAction(this.cppObj, ConflictAction.Rollback.ordinal());
        return this;
    }

    public StatementUpdate orderBy(OrderingTerm... orderingTermArr) {
        if (orderingTermArr != null && orderingTermArr.length != 0) {
            long[] jArr = new long[orderingTermArr.length];
            for (int i16 = 0; i16 < orderingTermArr.length; i16++) {
                jArr[i16] = CppObject.get((CppObject) orderingTermArr[i16]);
            }
            configOrders(this.cppObj, jArr);
        }
        return this;
    }

    public StatementUpdate set(Column... columnArr) {
        if (columnArr.length == 0) {
            return this;
        }
        long[] jArr = new long[columnArr.length];
        for (int i16 = 0; i16 < columnArr.length; i16++) {
            jArr[i16] = CppObject.get((CppObject) columnArr[i16]);
        }
        configColumns(this.cppObj, 7, jArr, null);
        return this;
    }

    public StatementUpdate setColumnsToBindParameters(Column... columnArr) {
        if (columnArr.length == 0) {
            return this;
        }
        long[] jArr = new long[columnArr.length];
        for (int i16 = 0; i16 < columnArr.length; i16++) {
            jArr[i16] = CppObject.get((CppObject) columnArr[i16]);
        }
        configColumnsToBindParameters(this.cppObj, 7, jArr, null);
        return this;
    }

    public StatementUpdate setColumnsToValues(Column[] columnArr, Object[] objArr) {
        if (columnArr.length != 0 && objArr.length != 0) {
            long[] jArr = new long[columnArr.length];
            for (int i16 = 0; i16 < columnArr.length; i16++) {
                jArr[i16] = CppObject.get((CppObject) columnArr[i16]);
            }
            MultiTypeArray multiTypeArray = new MultiTypeArray(objArr);
            configColumnsToValues(this.cppObj, 7, jArr, null, multiTypeArray.types, multiTypeArray.longValues, multiTypeArray.doubleValues, multiTypeArray.stringValues);
        }
        return this;
    }

    public StatementUpdate to(boolean z16) {
        configToValue(this.cppObj, 2, z16 ? 1L : 0L, 0.0d, null);
        return this;
    }

    public StatementUpdate update(String str) {
        configTable(this.cppObj, 6, 0L, str);
        return this;
    }

    public StatementUpdate where(Expression expression) {
        configCondition(this.cppObj, CppObject.get((CppObject) expression));
        return this;
    }

    public StatementUpdate with(CommonTableExpression... commonTableExpressionArr) {
        if (commonTableExpressionArr != null && commonTableExpressionArr.length != 0) {
            long[] jArr = new long[commonTableExpressionArr.length];
            for (int i16 = 0; i16 < commonTableExpressionArr.length; i16++) {
                jArr[i16] = CppObject.get((CppObject) commonTableExpressionArr[i16]);
            }
            configWith(this.cppObj, jArr);
        }
        return this;
    }

    public StatementUpdate withRecursive(CommonTableExpression... commonTableExpressionArr) {
        if (commonTableExpressionArr != null && commonTableExpressionArr.length != 0) {
            long[] jArr = new long[commonTableExpressionArr.length];
            for (int i16 = 0; i16 < commonTableExpressionArr.length; i16++) {
                jArr[i16] = CppObject.get((CppObject) commonTableExpressionArr[i16]);
            }
            configWith(this.cppObj, jArr);
            configRecursive(this.cppObj);
        }
        return this;
    }

    public StatementUpdate limit(long j16, ExpressionConvertible expressionConvertible) {
        configLimitRange(this.cppObj, 3, j16, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible));
        return this;
    }

    public StatementUpdate offset(ExpressionConvertible expressionConvertible) {
        configOffset(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible));
        return this;
    }

    public StatementUpdate to(byte b16) {
        configToValue(this.cppObj, 3, b16, 0.0d, null);
        return this;
    }

    public StatementUpdate update(QualifiedTable qualifiedTable) {
        configTable(this.cppObj, Identifier.getCppType((Identifier) qualifiedTable), CppObject.get((CppObject) qualifiedTable), null);
        return this;
    }

    public StatementUpdate limit(ExpressionConvertible expressionConvertible, ExpressionConvertible expressionConvertible2) {
        configLimitRange(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), Identifier.getCppType(expressionConvertible2), CppObject.get(expressionConvertible2));
        return this;
    }

    public StatementUpdate to(short s16) {
        configToValue(this.cppObj, 3, s16, 0.0d, null);
        return this;
    }

    public StatementUpdate limit(ExpressionConvertible expressionConvertible, long j16) {
        configLimitRange(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 3, j16);
        return this;
    }

    public StatementUpdate to(int i16) {
        configToValue(this.cppObj, 3, i16, 0.0d, null);
        return this;
    }

    public StatementUpdate limit(long j16) {
        configLimitCount(this.cppObj, 3, j16);
        return this;
    }

    public StatementUpdate to(long j16) {
        configToValue(this.cppObj, 3, j16, 0.0d, null);
        return this;
    }

    public StatementUpdate limit(ExpressionConvertible expressionConvertible) {
        configLimitCount(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible));
        return this;
    }

    public StatementUpdate set(String... strArr) {
        if (strArr.length == 0) {
            return this;
        }
        configColumns(this.cppObj, 6, null, strArr);
        return this;
    }

    public StatementUpdate setColumnsToBindParameters(String... strArr) {
        if (strArr.length == 0) {
            return this;
        }
        configColumnsToBindParameters(this.cppObj, 6, null, strArr);
        return this;
    }

    public StatementUpdate to(float f16) {
        configToValue(this.cppObj, 5, 0L, f16, null);
        return this;
    }

    public StatementUpdate setColumnsToValues(String[] strArr, Object[] objArr) {
        if (strArr.length != 0 && objArr.length != 0) {
            MultiTypeArray multiTypeArray = new MultiTypeArray(objArr);
            configColumnsToValues(this.cppObj, 6, null, strArr, multiTypeArray.types, multiTypeArray.longValues, multiTypeArray.doubleValues, multiTypeArray.stringValues);
        }
        return this;
    }

    public StatementUpdate to(double d16) {
        configToValue(this.cppObj, 5, 0L, d16, null);
        return this;
    }

    public StatementUpdate to(String str) {
        if (str != null) {
            configToValue(this.cppObj, 6, 0L, 0.0d, str);
        } else {
            configToValue(this.cppObj, 1, 0L, 0.0d, null);
        }
        return this;
    }

    public StatementUpdate to(ExpressionConvertible expressionConvertible) {
        configToValue(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 0.0d, null);
        return this;
    }
}
