package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes10.dex */
public class StatementExplain extends Statement {
    public StatementExplain() {
        this.cppObj = createCppObj();
    }

    private static native long createCppObj();

    private static native void explain(long j16, long j17, boolean z16);

    public StatementExplain explain(Statement statement) {
        explain(this.cppObj, CppObject.get((CppObject) statement), false);
        return this;
    }

    public StatementExplain explainQueryPlan(Statement statement) {
        explain(this.cppObj, CppObject.get((CppObject) statement), true);
        return this;
    }

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 56;
    }
}
