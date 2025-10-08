package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;
import java.util.Arrays;

/* loaded from: classes10.dex */
public class StatementSelect extends Statement implements TableOrSubqueryConvertible {
    public StatementSelect() {
        this.cppObj = createCppObj();
    }

    private static native void configCondition(long j16, long j17);

    private static native void configDistinct(long j16);

    private static native void configExcept(long j16);

    private static native void configGroups(long j16, int[] iArr, long[] jArr, double[] dArr, String[] strArr);

    private static native void configHaving(long j16, long j17);

    private static native void configIntersect(long j16);

    private static native void configLimitCount(long j16, int i16, long j17);

    private static native void configLimitRange(long j16, int i16, long j17, int i17, long j18);

    private static native void configOffset(long j16, int i16, long j17);

    private static native void configOrders(long j16, long[] jArr);

    private static native void configRecursive(long j16);

    private static native void configResultColumns(long j16, int[] iArr, long[] jArr, double[] dArr, String[] strArr);

    private static native void configTableOrSubqueries(long j16, int[] iArr, long[] jArr, double[] dArr, String[] strArr);

    private static native void configUnion(long j16);

    private static native void configUnionAll(long j16);

    private static native void configWith(long j16, long[] jArr);

    private static native long createCppObj();

    public StatementSelect distinct() {
        configDistinct(this.cppObj);
        return this;
    }

    public StatementSelect except() {
        configExcept(this.cppObj);
        return this;
    }

    public StatementSelect from(TableOrSubqueryConvertible... tableOrSubqueryConvertibleArr) {
        if (tableOrSubqueryConvertibleArr.length == 0) {
            return this;
        }
        int length = tableOrSubqueryConvertibleArr.length;
        int[] iArr = new int[length];
        long[] jArr = new long[length];
        for (int i16 = 0; i16 < length; i16++) {
            iArr[i16] = Identifier.getCppType(tableOrSubqueryConvertibleArr[i16]);
            jArr[i16] = CppObject.get(tableOrSubqueryConvertibleArr[i16]);
        }
        configTableOrSubqueries(this.cppObj, iArr, jArr, null, null);
        return this;
    }

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 42;
    }

    public StatementSelect groupBy(ExpressionConvertible... expressionConvertibleArr) {
        if (expressionConvertibleArr != null && expressionConvertibleArr.length != 0) {
            int length = expressionConvertibleArr.length;
            int[] iArr = new int[length];
            long[] jArr = new long[length];
            for (int i16 = 0; i16 < length; i16++) {
                iArr[i16] = Identifier.getCppType(expressionConvertibleArr[i16]);
                jArr[i16] = CppObject.get(expressionConvertibleArr[i16]);
            }
            configGroups(this.cppObj, iArr, jArr, null, null);
        }
        return this;
    }

    public StatementSelect having(Expression expression) {
        configHaving(this.cppObj, CppObject.get((CppObject) expression));
        return this;
    }

    public StatementSelect intersect() {
        configIntersect(this.cppObj);
        return this;
    }

    public StatementSelect limit(long j16, long j17) {
        configLimitRange(this.cppObj, 3, j16, 3, j17);
        return this;
    }

    public StatementSelect offset(long j16) {
        configOffset(this.cppObj, 3, j16);
        return this;
    }

    public StatementSelect orderBy(OrderingTerm... orderingTermArr) {
        if (orderingTermArr != null && orderingTermArr.length != 0) {
            long[] jArr = new long[orderingTermArr.length];
            for (int i16 = 0; i16 < orderingTermArr.length; i16++) {
                jArr[i16] = CppObject.get((CppObject) orderingTermArr[i16]);
            }
            configOrders(this.cppObj, jArr);
        }
        return this;
    }

    public StatementSelect select(ResultColumnConvertible... resultColumnConvertibleArr) {
        if (resultColumnConvertibleArr.length == 0) {
            return this;
        }
        int length = resultColumnConvertibleArr.length;
        int[] iArr = new int[length];
        long[] jArr = new long[length];
        for (int i16 = 0; i16 < length; i16++) {
            iArr[i16] = Identifier.getCppType(resultColumnConvertibleArr[i16]);
            jArr[i16] = CppObject.get(resultColumnConvertibleArr[i16]);
        }
        configResultColumns(this.cppObj, iArr, jArr, null, null);
        return this;
    }

    public StatementSelect union() {
        configUnion(this.cppObj);
        return this;
    }

    public StatementSelect unionAll() {
        configUnionAll(this.cppObj);
        return this;
    }

    public StatementSelect where(Expression expression) {
        configCondition(this.cppObj, CppObject.get((CppObject) expression));
        return this;
    }

    public StatementSelect with(CommonTableExpression... commonTableExpressionArr) {
        if (commonTableExpressionArr != null && commonTableExpressionArr.length != 0) {
            long[] jArr = new long[commonTableExpressionArr.length];
            for (int i16 = 0; i16 < commonTableExpressionArr.length; i16++) {
                jArr[i16] = CppObject.get((CppObject) commonTableExpressionArr[i16]);
            }
            configWith(this.cppObj, jArr);
        }
        return this;
    }

    public StatementSelect withRecursive(CommonTableExpression... commonTableExpressionArr) {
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

    public StatementSelect limit(long j16, ExpressionConvertible expressionConvertible) {
        configLimitRange(this.cppObj, 3, j16, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible));
        return this;
    }

    public StatementSelect offset(ExpressionConvertible expressionConvertible) {
        configOffset(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible));
        return this;
    }

    public StatementSelect limit(ExpressionConvertible expressionConvertible, ExpressionConvertible expressionConvertible2) {
        configLimitRange(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), Identifier.getCppType(expressionConvertible2), CppObject.get(expressionConvertible2));
        return this;
    }

    public StatementSelect limit(ExpressionConvertible expressionConvertible, long j16) {
        configLimitRange(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 3, j16);
        return this;
    }

    public StatementSelect limit(long j16) {
        configLimitCount(this.cppObj, 3, j16);
        return this;
    }

    public StatementSelect limit(ExpressionConvertible expressionConvertible) {
        configLimitCount(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible));
        return this;
    }

    public StatementSelect from(String... strArr) {
        if (strArr.length == 0) {
            return this;
        }
        int[] iArr = new int[strArr.length];
        Arrays.fill(iArr, 6);
        configTableOrSubqueries(this.cppObj, iArr, null, null, strArr);
        return this;
    }

    public StatementSelect groupBy(String... strArr) {
        if (strArr != null && strArr.length != 0) {
            int[] iArr = new int[strArr.length];
            Arrays.fill(iArr, 6);
            configGroups(this.cppObj, iArr, null, null, strArr);
        }
        return this;
    }

    public StatementSelect select(String... strArr) {
        if (strArr.length == 0) {
            return this;
        }
        int[] iArr = new int[strArr.length];
        Arrays.fill(iArr, 6);
        configResultColumns(this.cppObj, iArr, null, null, strArr);
        return this;
    }

    public StatementSelect from(Object... objArr) {
        String[] strArr;
        if (objArr.length == 0) {
            return this;
        }
        int length = objArr.length;
        int[] iArr = new int[length];
        long[] jArr = new long[length];
        String[] strArr2 = new String[length];
        int i16 = 0;
        int i17 = 0;
        for (int i18 = 0; i18 < length; i18++) {
            Object obj = objArr[i18];
            if (obj instanceof String) {
                iArr[i18] = 6;
                strArr2[i16] = (String) obj;
                i16++;
            } else if (obj instanceof TableOrSubqueryConvertible) {
                TableOrSubqueryConvertible tableOrSubqueryConvertible = (TableOrSubqueryConvertible) obj;
                iArr[i18] = Identifier.getCppType(tableOrSubqueryConvertible);
                jArr[i17] = CppObject.get(tableOrSubqueryConvertible);
                i17++;
            }
        }
        if (length * 0.75d > i16) {
            strArr = i16 == 0 ? null : (String[]) Arrays.copyOf(strArr2, i16);
        } else {
            strArr = strArr2;
        }
        configTableOrSubqueries(this.cppObj, iArr, jArr, null, strArr);
        return this;
    }

    public StatementSelect groupBy(Object... objArr) {
        String[] strArr;
        if (objArr != null && objArr.length != 0) {
            int length = objArr.length;
            int[] iArr = new int[length];
            long[] jArr = new long[length];
            String[] strArr2 = new String[length];
            int i16 = 0;
            int i17 = 0;
            for (int i18 = 0; i18 < length; i18++) {
                Object obj = objArr[i18];
                if (obj instanceof String) {
                    iArr[i18] = 6;
                    strArr2[i16] = (String) obj;
                    i16++;
                } else if (obj instanceof ExpressionConvertible) {
                    ExpressionConvertible expressionConvertible = (ExpressionConvertible) obj;
                    iArr[i18] = Identifier.getCppType(expressionConvertible);
                    jArr[i17] = CppObject.get(expressionConvertible);
                    i17++;
                }
            }
            if (length * 0.75d > i16) {
                strArr = i16 == 0 ? null : (String[]) Arrays.copyOf(strArr2, i16);
            } else {
                strArr = strArr2;
            }
            configGroups(this.cppObj, iArr, jArr, null, strArr);
        }
        return this;
    }

    public StatementSelect select(Object... objArr) {
        String[] strArr;
        if (objArr.length == 0) {
            return this;
        }
        int length = objArr.length;
        int[] iArr = new int[length];
        long[] jArr = new long[length];
        String[] strArr2 = new String[length];
        int i16 = 0;
        int i17 = 0;
        for (int i18 = 0; i18 < length; i18++) {
            Object obj = objArr[i18];
            if (obj instanceof String) {
                iArr[i18] = 6;
                strArr2[i16] = (String) obj;
                i16++;
            } else if (obj instanceof ResultColumnConvertible) {
                ResultColumnConvertible resultColumnConvertible = (ResultColumnConvertible) obj;
                iArr[i18] = Identifier.getCppType(resultColumnConvertible);
                jArr[i17] = CppObject.get(resultColumnConvertible);
                i17++;
            }
        }
        if (length * 0.75d > i16) {
            strArr = i16 == 0 ? null : (String[]) Arrays.copyOf(strArr2, i16);
        } else {
            strArr = strArr2;
        }
        configResultColumns(this.cppObj, iArr, jArr, null, strArr);
        return this;
    }
}
