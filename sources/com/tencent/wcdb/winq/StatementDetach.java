package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes10.dex */
public class StatementDetach extends Statement {
    public StatementDetach() {
        this.cppObj = createCppObj();
    }

    private static native void configSchema(long j16, int i16, long j17, String str);

    private static native long createCppObj();

    public StatementDetach detach(String str) {
        configSchema(this.cppObj, 6, 0L, str);
        return this;
    }

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 48;
    }

    public StatementDetach detach(Schema schema) {
        configSchema(this.cppObj, Identifier.getCppType((Identifier) schema), CppObject.get((CppObject) schema), null);
        return this;
    }
}
