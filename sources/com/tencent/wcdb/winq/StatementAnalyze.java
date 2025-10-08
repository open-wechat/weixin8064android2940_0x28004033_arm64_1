package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes10.dex */
public class StatementAnalyze extends Statement {
    public StatementAnalyze() {
        this.cppObj = createCppObj();
    }

    private static native void configIndex(long j16, String str);

    private static native void configSchema(long j16, int i16, long j17, String str);

    private static native void configTable(long j16, String str);

    private static native void configToAnalyze(long j16);

    private static native long createCppObj();

    public StatementAnalyze analyze() {
        configToAnalyze(this.cppObj);
        return this;
    }

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 32;
    }

    public StatementAnalyze index(String str) {
        configIndex(this.cppObj, str);
        return this;
    }

    public StatementAnalyze schema(String str) {
        configSchema(this.cppObj, 6, 0L, str);
        return this;
    }

    public StatementAnalyze table(String str) {
        configTable(this.cppObj, str);
        return this;
    }

    public StatementAnalyze schema(Schema schema) {
        configSchema(this.cppObj, Identifier.getCppType((Identifier) schema), CppObject.get((CppObject) schema), null);
        return this;
    }
}
