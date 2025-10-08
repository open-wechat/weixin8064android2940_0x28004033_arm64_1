package com.tencent.wcdb.winq;

/* loaded from: classes10.dex */
public class StatementCommit extends Statement {
    public StatementCommit() {
        this.cppObj = createCppObj();
    }

    private static native long createCppObj();

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 35;
    }
}
