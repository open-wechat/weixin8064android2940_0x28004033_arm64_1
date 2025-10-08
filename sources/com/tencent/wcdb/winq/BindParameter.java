package com.tencent.wcdb.winq;

/* loaded from: classes10.dex */
public class BindParameter extends Identifier implements ExpressionConvertible {
    public static final BindParameter def = new BindParameter(0);
    public static final BindParameter _1 = new BindParameter(1);
    public static final BindParameter _2 = new BindParameter(2);
    public static final BindParameter _3 = new BindParameter(3);
    public static final BindParameter _4 = new BindParameter(4);
    public static final BindParameter _5 = new BindParameter(5);
    public static final BindParameter _6 = new BindParameter(6);
    public static final BindParameter _7 = new BindParameter(7);
    public static final BindParameter _8 = new BindParameter(8);
    public static final BindParameter _9 = new BindParameter(9);
    public static final BindParameter _10 = new BindParameter(10);

    public BindParameter(int i16) {
        this.cppObj = createCppObj(i16);
    }

    public static BindParameter at(String str) {
        BindParameter bindParameter = new BindParameter();
        bindParameter.cppObj = atBindParameter(str);
        return bindParameter;
    }

    private static native long atBindParameter(String str);

    public static BindParameter[] bindParameters(int i16) {
        if (i16 == 0) {
            return new BindParameter[0];
        }
        BindParameter[] bindParameterArr = new BindParameter[i16];
        long[] jArrCreateCppObjs = createCppObjs(i16);
        for (int i17 = 0; i17 < i16; i17++) {
            BindParameter bindParameter = new BindParameter();
            bindParameterArr[i17] = bindParameter;
            bindParameter.cppObj = jArrCreateCppObjs[i17];
        }
        return bindParameterArr;
    }

    public static BindParameter colon(String str) {
        return new BindParameter(str);
    }

    private static native long createCppObj(int i16);

    private static native long createCppObj(String str);

    private static native long[] createCppObjs(int i16);

    public static BindParameter dollar(String str) {
        BindParameter bindParameter = new BindParameter();
        bindParameter.cppObj = dollarBindParameter(str);
        return bindParameter;
    }

    private static native long dollarBindParameter(String str);

    @Override // com.tencent.wcdb.winq.Identifier, com.tencent.wcdb.winq.IdentifierConvertible
    public Identifier asIdentifier() {
        return this;
    }

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 14;
    }

    private BindParameter() {
    }

    public BindParameter(String str) {
        this.cppObj = createCppObj(str);
    }
}
