package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes10.dex */
public class TableOrSubquery extends Identifier implements TableOrSubqueryConvertible {
    private TableOrSubquery() {
    }

    private static native void argument(long j16, int i16, long j17, double d16, String str);

    private static native void as(long j16, String str);

    private static native long createCppObj(int i16, long j16, String str);

    private static native long createCppObj(int i16, long[] jArr, String[] strArr);

    public static native long createWithFunction(String str);

    public static TableOrSubquery function(String str) {
        TableOrSubquery tableOrSubquery = new TableOrSubquery();
        tableOrSubquery.cppObj = createWithFunction(str);
        return tableOrSubquery;
    }

    private static native void indexedBy(long j16, String str);

    private static native void notIndexed(long j16);

    private static native void schema(long j16, int i16, long j17, String str);

    public TableOrSubquery argument(boolean z16) {
        argument(this.cppObj, 2, z16 ? 1L : 0L, 0.0d, null);
        return this;
    }

    public TableOrSubquery as(String str) {
        as(this.cppObj, str);
        return this;
    }

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 26;
    }

    public TableOrSubquery indexedBy(String str) {
        indexedBy(this.cppObj, str);
        return this;
    }

    public TableOrSubquery notIndexd() {
        notIndexed(this.cppObj);
        return this;
    }

    public TableOrSubquery schema(String str) {
        schema(this.cppObj, 6, 0L, str);
        return this;
    }

    public TableOrSubquery(TableOrSubqueryConvertible tableOrSubqueryConvertible) {
        this.cppObj = createCppObj(Identifier.getCppType(tableOrSubqueryConvertible), CppObject.get(tableOrSubqueryConvertible), (String) null);
    }

    public TableOrSubquery argument(byte b16) {
        argument(this.cppObj, 3, b16, 0.0d, null);
        return this;
    }

    public TableOrSubquery schema(Schema schema) {
        schema(this.cppObj, Identifier.getCppType((Identifier) schema), CppObject.get((CppObject) schema), null);
        return this;
    }

    public TableOrSubquery argument(short s16) {
        argument(this.cppObj, 3, s16, 0.0d, null);
        return this;
    }

    public TableOrSubquery(String str) {
        this.cppObj = createCppObj(6, 0L, str);
    }

    public TableOrSubquery argument(int i16) {
        argument(this.cppObj, 3, i16, 0.0d, null);
        return this;
    }

    public TableOrSubquery argument(long j16) {
        argument(this.cppObj, 3, j16, 0.0d, null);
        return this;
    }

    public TableOrSubquery(TableOrSubqueryConvertible... tableOrSubqueryConvertibleArr) {
        if (tableOrSubqueryConvertibleArr.length == 0) {
            this.cppObj = createCppObj(6, new long[0], (String[]) null);
            return;
        }
        long[] jArr = new long[tableOrSubqueryConvertibleArr.length];
        for (int i16 = 0; i16 < tableOrSubqueryConvertibleArr.length; i16++) {
            jArr[i16] = CppObject.get(tableOrSubqueryConvertibleArr[i16]);
        }
        this.cppObj = createCppObj(Identifier.getCppType(tableOrSubqueryConvertibleArr[0]), jArr, (String[]) null);
    }

    public TableOrSubquery argument(float f16) {
        argument(this.cppObj, 5, 0L, f16, null);
        return this;
    }

    public TableOrSubquery argument(double d16) {
        argument(this.cppObj, 5, 0L, d16, null);
        return this;
    }

    public TableOrSubquery argument(String str) {
        if (str != null) {
            argument(this.cppObj, 6, 0L, 0.0d, str);
        } else {
            argument(this.cppObj, 1, 0L, 0.0d, null);
        }
        return this;
    }

    public TableOrSubquery argument(ExpressionConvertible expressionConvertible) {
        argument(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 0.0d, null);
        return this;
    }

    public TableOrSubquery(String... strArr) {
        this.cppObj = createCppObj(6, (long[]) null, strArr);
    }
}
