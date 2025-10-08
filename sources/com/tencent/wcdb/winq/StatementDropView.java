package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes10.dex */
public class StatementDropView extends Statement {
    public StatementDropView() {
        this.cppObj = createCppObj();
    }

    private static native void configIfExist(long j16);

    private static native void configSchema(long j16, int i16, long j17, String str);

    private static native void configView(long j16, String str);

    private static native long createCppObj();

    public StatementDropView dropView(String str) {
        configView(this.cppObj, str);
        return this;
    }

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 52;
    }

    public StatementDropView ifExist() {
        configIfExist(this.cppObj);
        return this;
    }

    public StatementDropView of(String str) {
        configSchema(this.cppObj, 6, 0L, str);
        return this;
    }

    public StatementDropView of(Schema schema) {
        configSchema(this.cppObj, Identifier.getCppType((Identifier) schema), CppObject.get((CppObject) schema), null);
        return this;
    }
}
