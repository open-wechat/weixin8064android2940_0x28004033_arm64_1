package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes10.dex */
public class ColumnConstraint extends Identifier {
    public ColumnConstraint() {
        this.cppObj = createCppObject(null);
    }

    private static native void configAutoIncrement(long j16);

    private static native void configCheck(long j16, long j17);

    private static native void configCollate(long j16, String str);

    private static native void configConflictAction(long j16, int i16);

    private static native void configForeignKey(long j16, long j17);

    private static native void configNotNull(long j16);

    private static native void configOrder(long j16, int i16);

    private static native void configPrimaryKey(long j16);

    private static native void configUnIndex(long j16);

    private static native void configUnique(long j16);

    private static native long createCppObject(String str);

    private static native void defaultTo(long j16, int i16, long j17, double d16, String str);

    public ColumnConstraint autoIncrement() {
        configAutoIncrement(this.cppObj);
        return this;
    }

    public ColumnConstraint check(Expression expression) {
        configCheck(this.cppObj, CppObject.get((CppObject) expression));
        return this;
    }

    public ColumnConstraint collate(String str) {
        configCollate(this.cppObj, str);
        return this;
    }

    public ColumnConstraint conflict(ConflictAction conflictAction) {
        configConflictAction(this.cppObj, conflictAction.ordinal());
        return this;
    }

    public ColumnConstraint defaultTo(boolean z16) {
        defaultTo(this.cppObj, 2, z16 ? 1L : 0L, 0.0d, null);
        return this;
    }

    public ColumnConstraint foreignKey(ForeignKey foreignKey) {
        configForeignKey(this.cppObj, CppObject.get((CppObject) foreignKey));
        return this;
    }

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 10;
    }

    public ColumnConstraint notNull() {
        configNotNull(this.cppObj);
        return this;
    }

    public ColumnConstraint order(Order order) {
        configOrder(this.cppObj, order.ordinal() + 1);
        return this;
    }

    public ColumnConstraint primaryKey() {
        configPrimaryKey(this.cppObj);
        return this;
    }

    public ColumnConstraint unIndex() {
        configUnIndex(this.cppObj);
        return this;
    }

    public ColumnConstraint unique() {
        configUnique(this.cppObj);
        return this;
    }

    public ColumnConstraint defaultTo(byte b16) {
        defaultTo(this.cppObj, 3, b16, 0.0d, null);
        return this;
    }

    public ColumnConstraint(String str) {
        this.cppObj = createCppObject(str);
    }

    public ColumnConstraint defaultTo(short s16) {
        defaultTo(this.cppObj, 3, s16, 0.0d, null);
        return this;
    }

    public ColumnConstraint defaultTo(int i16) {
        defaultTo(this.cppObj, 3, i16, 0.0d, null);
        return this;
    }

    public ColumnConstraint defaultTo(long j16) {
        defaultTo(this.cppObj, 3, j16, 0.0d, null);
        return this;
    }

    public ColumnConstraint defaultTo(float f16) {
        defaultTo(this.cppObj, 5, 0L, f16, null);
        return this;
    }

    public ColumnConstraint defaultTo(double d16) {
        defaultTo(this.cppObj, 5, 0L, d16, null);
        return this;
    }

    public ColumnConstraint defaultTo(String str) {
        if (str != null) {
            defaultTo(this.cppObj, 6, 0L, 0.0d, str);
        } else {
            defaultTo(this.cppObj, 1, 0L, 0.0d, null);
        }
        return this;
    }

    public ColumnConstraint defaultTo(ExpressionConvertible expressionConvertible) {
        defaultTo(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 0.0d, null);
        return this;
    }
}
