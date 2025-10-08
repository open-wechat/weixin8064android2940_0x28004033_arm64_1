package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes10.dex */
public class StatementDelete extends Statement {
    public StatementDelete() {
        this.cppObj = createCppObj();
    }

    private static native void configCondition(long j16, long j17);

    private static native void configLimitCount(long j16, int i16, long j17);

    private static native void configLimitRange(long j16, int i16, long j17, int i17, long j18);

    private static native void configOffset(long j16, int i16, long j17);

    private static native void configOrders(long j16, long[] jArr);

    private static native void configRecursive(long j16);

    private static native void configTable(long j16, int i16, long j17, String str);

    private static native void configWith(long j16, long[] jArr);

    private static native long createCppObj();

    public StatementDelete deleteFrom(String str) {
        configTable(this.cppObj, 6, 0L, str);
        return this;
    }

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 44;
    }

    public StatementDelete limit(long j16, long j17) {
        configLimitRange(this.cppObj, 3, j16, 3, j17);
        return this;
    }

    public StatementDelete offset(long j16) {
        configOffset(this.cppObj, 3, j16);
        return this;
    }

    public StatementDelete orderBy(OrderingTerm... orderingTermArr) {
        if (orderingTermArr != null && orderingTermArr.length != 0) {
            long[] jArr = new long[orderingTermArr.length];
            for (int i16 = 0; i16 < orderingTermArr.length; i16++) {
                jArr[i16] = CppObject.get((CppObject) orderingTermArr[i16]);
            }
            configOrders(this.cppObj, jArr);
        }
        return this;
    }

    public StatementDelete where(Expression expression) {
        configCondition(this.cppObj, CppObject.get((CppObject) expression));
        return this;
    }

    public StatementDelete with(CommonTableExpression... commonTableExpressionArr) {
        if (commonTableExpressionArr != null && commonTableExpressionArr.length != 0) {
            long[] jArr = new long[commonTableExpressionArr.length];
            for (int i16 = 0; i16 < commonTableExpressionArr.length; i16++) {
                jArr[i16] = CppObject.get((CppObject) commonTableExpressionArr[i16]);
            }
            configWith(this.cppObj, jArr);
        }
        return this;
    }

    public StatementDelete withRecursive(CommonTableExpression... commonTableExpressionArr) {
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

    public StatementDelete deleteFrom(QualifiedTable qualifiedTable) {
        configTable(this.cppObj, Identifier.getCppType((Identifier) qualifiedTable), CppObject.get((CppObject) qualifiedTable), null);
        return this;
    }

    public StatementDelete limit(long j16, ExpressionConvertible expressionConvertible) {
        configLimitRange(this.cppObj, 3, j16, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible));
        return this;
    }

    public StatementDelete offset(ExpressionConvertible expressionConvertible) {
        configOffset(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible));
        return this;
    }

    public StatementDelete limit(ExpressionConvertible expressionConvertible, ExpressionConvertible expressionConvertible2) {
        configLimitRange(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), Identifier.getCppType(expressionConvertible2), CppObject.get(expressionConvertible2));
        return this;
    }

    public StatementDelete limit(ExpressionConvertible expressionConvertible, long j16) {
        configLimitRange(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 3, j16);
        return this;
    }

    public StatementDelete limit(long j16) {
        configLimitCount(this.cppObj, 3, j16);
        return this;
    }

    public StatementDelete limit(ExpressionConvertible expressionConvertible) {
        configLimitCount(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible));
        return this;
    }
}
