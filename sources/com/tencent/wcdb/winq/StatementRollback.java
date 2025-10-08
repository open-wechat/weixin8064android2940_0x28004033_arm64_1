package com.tencent.wcdb.winq;

/* loaded from: classes10.dex */
public class StatementRollback extends Statement {
    public StatementRollback() {
        this.cppObj = createCppObj();
    }

    private static native void configSavepoint(long j16, String str);

    private static native long createCppObj();

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 36;
    }

    public StatementRollback rollbackTo(String str) {
        configSavepoint(this.cppObj, str);
        return this;
    }
}
