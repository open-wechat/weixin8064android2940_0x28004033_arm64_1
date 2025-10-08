package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes2.dex */
public final class n30 extends ht4.l0 {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f120073d;

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f120074e;

    static {
        int i16 = gl.r4.T2;
        f120073d = new String[]{"CREATE INDEX IF NOT EXISTS " + gl.dd.V2 + " ON FinderIdentityMsg ( id, flag, type, userVersion)", "CREATE INDEX IF NOT EXISTS Finder_Mention_Id_Create_Time ON FinderIdentityMsg(createTime, id)", "CREATE INDEX IF NOT EXISTS Finder_Mention_Type ON FinderIdentityMsg(type)", "CREATE INDEX IF NOT EXISTS Finder_Object_Id ON FinderIdentityMsg(objectId)", "CREATE INDEX IF NOT EXISTS Finder_Comment_Id ON FinderIdentityMsg(commentId)", "CREATE INDEX IF NOT EXISTS Finder_Business_Type ON FinderIdentityMsg(businessType)"};
        f120074e = new String[]{ht4.l0.getCreateSQLs(gl.dd.U2, "FinderIdentityMsg")};
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public n30(ht4.i0 db6) {
        kotlin.jvm.internal.o.g(db6, "db");
        ht4.e0 e0Var = gl.dd.U2;
        ht4.e0 e0Var2 = gl.dd.U2;
        int i16 = gl.r4.T2;
        super(db6, e0Var2, "FinderIdentityMsg", f120073d);
    }
}
