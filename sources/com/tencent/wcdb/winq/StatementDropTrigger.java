package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes10.dex */
public class StatementDropTrigger extends Statement {
    public StatementDropTrigger() {
        this.cppObj = createCppObj();
    }

    private static native void configIfExist(long j16);

    private static native void configSchema(long j16, int i16, long j17, String str);

    private static native void configTrigger(long j16, String str);

    private static native long createCppObj();

    public StatementDropTrigger dropTrigger(String str) {
        configTrigger(this.cppObj, str);
        return this;
    }

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 51;
    }

    public StatementDropTrigger ifExist() {
        configIfExist(this.cppObj);
        return this;
    }

    public StatementDropTrigger of(String str) {
        configSchema(this.cppObj, 6, 0L, str);
        return this;
    }

    public StatementDropTrigger of(Schema schema) {
        configSchema(this.cppObj, Identifier.getCppType((Identifier) schema), CppObject.get((CppObject) schema), null);
        return this;
    }
}
