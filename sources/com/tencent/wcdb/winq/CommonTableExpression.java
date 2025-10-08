package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes10.dex */
public class CommonTableExpression extends Identifier {
    public CommonTableExpression(String str) {
        this.cppObj = createCPPObject(str);
    }

    private static native void configColumn(long j16, long j17);

    private static native void configSelect(long j16, long j17);

    private static native long createCPPObject(String str);

    public CommonTableExpression as(StatementSelect statementSelect) {
        configSelect(this.cppObj, CppObject.get((CppObject) statementSelect));
        return this;
    }

    public CommonTableExpression column(Column column) {
        configColumn(this.cppObj, CppObject.get((CppObject) column));
        return this;
    }

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 20;
    }
}
