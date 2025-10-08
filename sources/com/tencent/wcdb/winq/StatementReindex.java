package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes10.dex */
public class StatementReindex extends Statement {
    public StatementReindex() {
        this.cppObj = createCppObj();
    }

    private static native void configCollation(long j16, String str);

    private static native void configIndex(long j16, String str);

    private static native void configSchema(long j16, int i16, long j17, String str);

    private static native void configTable(long j16, String str);

    private static native long createCppObj();

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 54;
    }

    public StatementReindex of(String str) {
        configSchema(this.cppObj, 6, 0L, str);
        return this;
    }

    public StatementReindex reindex(String str) {
        configIndex(this.cppObj, str);
        return this;
    }

    public StatementReindex reindexCollation(String str) {
        configCollation(this.cppObj, str);
        return this;
    }

    public StatementReindex reindexTable(String str) {
        configTable(this.cppObj, str);
        return this;
    }

    public StatementReindex of(Schema schema) {
        configSchema(this.cppObj, Identifier.getCppType((Identifier) schema), CppObject.get((CppObject) schema), null);
        return this;
    }
}
