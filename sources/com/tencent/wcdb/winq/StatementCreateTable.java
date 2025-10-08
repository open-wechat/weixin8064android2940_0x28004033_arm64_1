package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes10.dex */
public class StatementCreateTable extends Statement {
    public StatementCreateTable() {
        this.cppObj = createCppObj();
    }

    private static native void configAs(long j16, long j17);

    private static native void configColumn(long j16, long j17);

    private static native void configColumns(long j16, long[] jArr);

    private static native void configConstraints(long j16, long[] jArr);

    private static native void configIfNotExist(long j16);

    private static native void configSchema(long j16, int i16, long j17, String str);

    private static native void configTableName(long j16, String str);

    private static native void configTemp(long j16);

    private static native void configWithoutRowid(long j16);

    private static native long createCppObj();

    public StatementCreateTable as(StatementSelect statementSelect) {
        configAs(this.cppObj, CppObject.get((CppObject) statementSelect));
        return this;
    }

    public StatementCreateTable constraint(TableConstraint... tableConstraintArr) {
        if (tableConstraintArr != null && tableConstraintArr.length != 0) {
            long[] jArr = new long[tableConstraintArr.length];
            for (int i16 = 0; i16 < tableConstraintArr.length; i16++) {
                jArr[i16] = CppObject.get((CppObject) tableConstraintArr[i16]);
            }
            configConstraints(this.cppObj, jArr);
        }
        return this;
    }

    public StatementCreateTable createTable(String str) {
        configTableName(this.cppObj, str);
        return this;
    }

    public StatementCreateTable createTempTable(String str) {
        configTableName(this.cppObj, str);
        configTemp(this.cppObj);
        return this;
    }

    public StatementCreateTable define(ColumnDef columnDef) {
        configColumn(this.cppObj, CppObject.get((CppObject) columnDef));
        return this;
    }

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 40;
    }

    public StatementCreateTable ifNotExist() {
        configIfNotExist(this.cppObj);
        return this;
    }

    public StatementCreateTable of(String str) {
        configSchema(this.cppObj, 6, 0L, str);
        return this;
    }

    public StatementCreateTable withoutRowid() {
        configWithoutRowid(this.cppObj);
        return this;
    }

    public StatementCreateTable define(ColumnDef... columnDefArr) {
        if (columnDefArr.length == 0) {
            return this;
        }
        long[] jArr = new long[columnDefArr.length];
        for (int i16 = 0; i16 < columnDefArr.length; i16++) {
            jArr[i16] = CppObject.get((CppObject) columnDefArr[i16]);
        }
        configColumns(this.cppObj, jArr);
        return this;
    }

    public StatementCreateTable of(Schema schema) {
        configSchema(this.cppObj, Identifier.getCppType((Identifier) schema), CppObject.get((CppObject) schema), null);
        return this;
    }

    public StatementCreateTable constraint(TableConstraint tableConstraint) {
        configConstraints(this.cppObj, new long[]{CppObject.get((CppObject) tableConstraint)});
        return this;
    }
}
