package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes10.dex */
public class StatementDropTable extends Statement {
    public StatementDropTable() {
        this.cppObj = createCppObj();
    }

    private static native void configIfExist(long j16);

    private static native void configSchema(long j16, int i16, long j17, String str);

    private static native void configTableName(long j16, String str);

    private static native long createCppObj();

    public StatementDropTable dropTable(String str) {
        configTableName(this.cppObj, str);
        return this;
    }

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 50;
    }

    public StatementDropTable ifExist() {
        configIfExist(this.cppObj);
        return this;
    }

    public StatementDropTable of(String str) {
        configSchema(this.cppObj, 6, 0L, str);
        return this;
    }

    public StatementDropTable of(Schema schema) {
        configSchema(this.cppObj, Identifier.getCppType((Identifier) schema), CppObject.get((CppObject) schema), null);
        return this;
    }
}
