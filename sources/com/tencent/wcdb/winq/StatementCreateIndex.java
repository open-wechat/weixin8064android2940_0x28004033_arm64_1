package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes10.dex */
public class StatementCreateIndex extends Statement {
    public StatementCreateIndex() {
        this.cppObj = createCppObj();
    }

    private static native void configCondition(long j16, long j17);

    private static native void configIfNotExist(long j16);

    private static native void configIndexedColumns(long j16, int i16, long[] jArr, String[] strArr);

    private static native void configSchema(long j16, int i16, long j17, String str);

    private static native void configTableName(long j16, String str);

    private static native void configUnique(long j16);

    private static native long createCppObj();

    private static native void createIndex(long j16, String str);

    public StatementCreateIndex createIndex(String str) {
        createIndex(this.cppObj, str);
        return this;
    }

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 39;
    }

    public StatementCreateIndex ifNotExist() {
        configIfNotExist(this.cppObj);
        return this;
    }

    public StatementCreateIndex indexedBy(IndexedColumnConvertible... indexedColumnConvertibleArr) {
        if (indexedColumnConvertibleArr.length == 0) {
            return this;
        }
        long[] jArr = new long[indexedColumnConvertibleArr.length];
        for (int i16 = 0; i16 < indexedColumnConvertibleArr.length; i16++) {
            jArr[i16] = CppObject.get(indexedColumnConvertibleArr[i16]);
        }
        configIndexedColumns(this.cppObj, Identifier.getCppType(indexedColumnConvertibleArr[0]), jArr, null);
        return this;
    }

    public StatementCreateIndex of(String str) {
        configSchema(this.cppObj, 6, 0L, str);
        return this;
    }

    public StatementCreateIndex on(String str) {
        configTableName(this.cppObj, str);
        return this;
    }

    public StatementCreateIndex unique() {
        configUnique(this.cppObj);
        return this;
    }

    public StatementCreateIndex where(Expression expression) {
        configCondition(this.cppObj, CppObject.get((CppObject) expression));
        return this;
    }

    public StatementCreateIndex of(Schema schema) {
        configSchema(this.cppObj, Identifier.getCppType((Identifier) schema), CppObject.get((CppObject) schema), null);
        return this;
    }

    public StatementCreateIndex indexedBy(String... strArr) {
        configIndexedColumns(this.cppObj, 6, null, strArr);
        return this;
    }
}
