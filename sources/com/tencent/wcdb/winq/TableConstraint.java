package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes10.dex */
public class TableConstraint extends Identifier {
    public TableConstraint() {
        this.cppObj = createCppObj(null);
    }

    private static native void configCheckExpression(long j16, long j17);

    private static native void configConfliction(long j16, int i16);

    private static native void configForeignKey(long j16, int i16, long[] jArr, String[] strArr, long j17);

    private static native void configIndexedColumn(long j16, int i16, long[] jArr, String[] strArr);

    private static native void configPrimaryKey(long j16);

    private static native void configUnique(long j16);

    private static native long createCppObj(String str);

    public TableConstraint check(Expression expression) {
        configCheckExpression(this.cppObj, CppObject.get((CppObject) expression));
        return this;
    }

    public TableConstraint foreignKey(ForeignKey foreignKey, String... strArr) {
        configForeignKey(this.cppObj, 6, null, strArr, CppObject.get((CppObject) foreignKey));
        return this;
    }

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 19;
    }

    public TableConstraint indexedBy(IndexedColumnConvertible... indexedColumnConvertibleArr) {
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

    public TableConstraint onConflict(ConflictAction conflictAction) {
        configConfliction(this.cppObj, conflictAction.ordinal());
        return this;
    }

    public TableConstraint primaryKey() {
        configPrimaryKey(this.cppObj);
        return this;
    }

    public TableConstraint unique() {
        configUnique(this.cppObj);
        return this;
    }

    public TableConstraint(String str) {
        this.cppObj = createCppObj(str);
    }

    public TableConstraint foreignKey(ForeignKey foreignKey, Column... columnArr) {
        long[] jArr = new long[columnArr.length];
        for (int i16 = 0; i16 < columnArr.length; i16++) {
            jArr[i16] = CppObject.get((CppObject) columnArr[i16]);
        }
        configForeignKey(this.cppObj, 7, jArr, null, CppObject.get((CppObject) foreignKey));
        return this;
    }

    public TableConstraint indexedBy(String... strArr) {
        configIndexedColumn(this.cppObj, 6, null, strArr);
        return this;
    }
}
