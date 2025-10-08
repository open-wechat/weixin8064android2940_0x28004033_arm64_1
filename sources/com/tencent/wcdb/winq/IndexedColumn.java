package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes10.dex */
public class IndexedColumn extends Identifier implements IndexedColumnConvertible {
    public IndexedColumn(IndexedColumnConvertible indexedColumnConvertible) {
        this.cppObj = createCppObj(Identifier.getCppType(indexedColumnConvertible), CppObject.get(indexedColumnConvertible), null);
    }

    private static native void collate(long j16, String str);

    private static native long createCppObj(int i16, long j16, String str);

    private static native void order(long j16, int i16);

    public IndexedColumn collate(String str) {
        collate(this.cppObj, str);
        return this;
    }

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 18;
    }

    public IndexedColumn order(Order order) {
        order(this.cppObj, order.ordinal() + 1);
        return this;
    }

    public IndexedColumn(String str) {
        this.cppObj = createCppObj(6, 0L, str);
    }
}
