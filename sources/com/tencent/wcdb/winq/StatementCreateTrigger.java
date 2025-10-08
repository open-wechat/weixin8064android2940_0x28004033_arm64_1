package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes10.dex */
public class StatementCreateTrigger extends Statement {
    public StatementCreateTrigger() {
        this.cppObj = createCppObj();
    }

    private static native void configAfter(long j16);

    private static native void configBefore(long j16);

    private static native void configColumns(long j16, int i16, long[] jArr, String[] strArr);

    private static native void configDelete(long j16);

    private static native void configForEachRow(long j16);

    private static native void configIfNotExist(long j16);

    private static native void configInsert(long j16);

    private static native void configInsteadOf(long j16);

    private static native void configSchema(long j16, int i16, long j17, String str);

    private static native void configTable(long j16, String str);

    private static native void configTemp(long j16);

    private static native void configTrigger(long j16, String str);

    private static native void configUpdate(long j16);

    private static native void configWhen(long j16, long j17);

    private static native long createCppObj();

    private static native void executeDelete(long j16, long j17);

    private static native void executeInsert(long j16, long j17);

    private static native void executeSelect(long j16, long j17);

    private static native void executeUpdate(long j16, long j17);

    public StatementCreateTrigger after() {
        configAfter(this.cppObj);
        return this;
    }

    public StatementCreateTrigger before() {
        configBefore(this.cppObj);
        return this;
    }

    public StatementCreateTrigger createTempTrigger(String str) {
        configTrigger(this.cppObj, str);
        configTemp(this.cppObj);
        return this;
    }

    public StatementCreateTrigger createTrigger(String str) {
        configTrigger(this.cppObj, str);
        return this;
    }

    public StatementCreateTrigger delete() {
        configDelete(this.cppObj);
        return this;
    }

    public StatementCreateTrigger execute(StatementInsert statementInsert) {
        executeInsert(this.cppObj, CppObject.get((CppObject) statementInsert));
        return this;
    }

    public StatementCreateTrigger forEachRow() {
        configForEachRow(this.cppObj);
        return this;
    }

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 41;
    }

    public StatementCreateTrigger ifNotExist() {
        configIfNotExist(this.cppObj);
        return this;
    }

    public StatementCreateTrigger insert() {
        configInsert(this.cppObj);
        return this;
    }

    public StatementCreateTrigger insteadOf() {
        configInsteadOf(this.cppObj);
        return this;
    }

    public StatementCreateTrigger ofColumns(Column... columnArr) {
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

    public StatementCreateTrigger ofSchema(String str) {
        configSchema(this.cppObj, 6, 0L, str);
        return this;
    }

    public StatementCreateTrigger onTable(String str) {
        configTable(this.cppObj, str);
        return this;
    }

    public StatementCreateTrigger update() {
        configUpdate(this.cppObj);
        return this;
    }

    public StatementCreateTrigger when(Expression expression) {
        configWhen(this.cppObj, CppObject.get((CppObject) expression));
        return this;
    }

    public StatementCreateTrigger execute(StatementUpdate statementUpdate) {
        executeUpdate(this.cppObj, CppObject.get((CppObject) statementUpdate));
        return this;
    }

    public StatementCreateTrigger ofSchema(Schema schema) {
        configSchema(this.cppObj, Identifier.getCppType((Identifier) schema), CppObject.get((CppObject) schema), null);
        return this;
    }

    public StatementCreateTrigger execute(StatementDelete statementDelete) {
        executeDelete(this.cppObj, CppObject.get((CppObject) statementDelete));
        return this;
    }

    public StatementCreateTrigger execute(StatementSelect statementSelect) {
        executeSelect(this.cppObj, CppObject.get((CppObject) statementSelect));
        return this;
    }

    public StatementCreateTrigger ofColumns(String... strArr) {
        if (strArr.length == 0) {
            return this;
        }
        configColumns(this.cppObj, 6, null, strArr);
        return this;
    }
}
