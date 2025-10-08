package rz0;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class w1 extends ht4.y0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f351049e = {"CREATE TABLE IF NOT EXISTS qqlist ( qq long  PRIMARY KEY , wexinstatus int  , groupid int  , username text  , nickname text  , pyinitial text  , quanpin text  , qqnickname text  , qqpyinitial text  , qqquanpin text  , qqremark text  , qqremarkpyinitial text  , qqremarkquanpin text  , reserved1 text  , reserved2 text  , reserved3 int  , reserved4 int  ) ", "CREATE INDEX IF NOT EXISTS groupid_index ON qqlist ( groupid ) ", "CREATE INDEX IF NOT EXISTS qq_index ON qqlist ( qq ) "};

    /* renamed from: d, reason: collision with root package name */
    public final xu4.a0 f351050d;

    public w1(xu4.a0 a0Var) {
        this.f351050d = a0Var;
    }

    @Override // ht4.y0
    public boolean f() {
        xu4.a0 a0Var = this.f351050d;
        if (a0Var != null && !a0Var.m()) {
            return true;
        }
        Object[] objArr = new Object[1];
        objArr[0] = a0Var == null ? "null" : Boolean.valueOf(a0Var.m());
        m2.s("MicroMsg.QQListStorage", "shouldProcessEvent db is close :%s", objArr);
        return false;
    }

    public v1 g(long j16) {
        v1 v1Var = null;
        Cursor cursorA = this.f351050d.a("select qqlist.qq,qqlist.wexinstatus,qqlist.groupid,qqlist.username,qqlist.nickname,qqlist.pyinitial,qqlist.quanpin,qqlist.qqnickname,qqlist.qqpyinitial,qqlist.qqquanpin,qqlist.qqremark,qqlist.qqremarkpyinitial,qqlist.qqremarkquanpin,qqlist.reserved1,qqlist.reserved2,qqlist.reserved3,qqlist.reserved4 from qqlist  where qqlist.qq = \"" + j16 + "\"", null, 2);
        if (cursorA == null) {
            return null;
        }
        if (cursorA.moveToFirst()) {
            v1Var = new v1();
            v1Var.a(cursorA);
        }
        cursorA.close();
        return v1Var;
    }

    public v1 h(String str) {
        v1 v1Var = null;
        Cursor cursorA = this.f351050d.a("select qqlist.qq,qqlist.wexinstatus,qqlist.groupid,qqlist.username,qqlist.nickname,qqlist.pyinitial,qqlist.quanpin,qqlist.qqnickname,qqlist.qqpyinitial,qqlist.qqquanpin,qqlist.qqremark,qqlist.qqremarkpyinitial,qqlist.qqremarkquanpin,qqlist.reserved1,qqlist.reserved2,qqlist.reserved3,qqlist.reserved4 from qqlist  where qqlist.username = \"" + str + "\"", null, 2);
        if (cursorA == null) {
            return null;
        }
        if (cursorA.moveToFirst()) {
            v1Var = new v1();
            v1Var.a(cursorA);
        }
        cursorA.close();
        return v1Var;
    }

    public int i(long j16, v1 v1Var) {
        int iE;
        ContentValues contentValuesB = v1Var.b();
        if (contentValuesB.size() > 0) {
            iE = this.f351050d.e("qqlist", contentValuesB, "qq=?", new String[]{"" + j16});
        } else {
            iE = 0;
        }
        if (iE > 0) {
            b(3, this, "" + j16);
        }
        return iE;
    }
}
