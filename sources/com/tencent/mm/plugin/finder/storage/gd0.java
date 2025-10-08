package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes2.dex */
public final class gd0 extends ht4.l0 {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f119717d;

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f119718e;

    static {
        int i16 = gl.r4.T2;
        f119717d = new String[]{"CREATE INDEX IF NOT EXISTS " + gl.dd.V2 + " ON WxIdentityMsg ( id, flag, type, userVersion)", "CREATE INDEX IF NOT EXISTS Finder_Mention_Id_Create_Time ON FinderIdentityMsg(createTime, id)", "CREATE INDEX IF NOT EXISTS Finder_Mention_Type ON WxIdentityMsg(type)", "CREATE INDEX IF NOT EXISTS Finder_Object_Id ON WxIdentityMsg(objectId)", "CREATE INDEX IF NOT EXISTS Finder_Comment_Id ON WxIdentityMsg(commentId)"};
        f119718e = new String[]{ht4.l0.getCreateSQLs(gl.dd.U2, "WxIdentityMsg")};
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public gd0(ht4.i0 db6) {
        kotlin.jvm.internal.o.g(db6, "db");
        ht4.e0 e0Var = gl.dd.U2;
        ht4.e0 e0Var2 = gl.dd.U2;
        int i16 = gl.r4.T2;
        super(db6, e0Var2, "WxIdentityMsg", f119717d);
    }
}
