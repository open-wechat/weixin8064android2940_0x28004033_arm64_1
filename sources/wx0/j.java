package wx0;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.f0;
import ht4.l0;
import o60.d0;
import xu4.a0;

/* loaded from: classes4.dex */
public class j extends l0 implements d0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f417834e = {l0.getCreateSQLs(i.f417833p, "OpenIMSnsFlag")};

    /* renamed from: d, reason: collision with root package name */
    public final a0 f417835d;

    public j(a0 a0Var) {
        super(a0Var, i.f417833p, "OpenIMSnsFlag", null);
        this.f417835d = a0Var;
    }

    public long G0(String str) {
        Cursor cursorA = this.f417835d.a("SELECT * FROM OpenIMSnsFlag WHERE openIMUsername = \"" + str + "\"", null, 2);
        long j16 = 0;
        if (cursorA == null) {
            m2.e("MicroMsg.Openim.OpenIMSnsFlagStg", "getFlag failed, openIMUsername:%s", str);
            return 0L;
        }
        if (cursorA.moveToFirst()) {
            i iVar = new i();
            iVar.convertFrom(cursorA);
            j16 = iVar.field_openIMSnsFlag;
        }
        cursorA.close();
        return j16;
    }

    @Override // ht4.l0
    /* renamed from: O0, reason: merged with bridge method [inline-methods] */
    public boolean replace(i iVar) {
        m2.j("MicroMsg.Openim.OpenIMSnsFlagStg", "replace " + iVar.field_openIMUsername + "," + iVar.field_openIMSnsFlag, null);
        return super.replace(iVar);
    }

    @Override // ht4.l0, ht4.g0
    public boolean update(f0 f0Var, String[] strArr) {
        i iVar = (i) f0Var;
        m2.j("MicroMsg.Openim.OpenIMSnsFlagStg", "update " + iVar.field_openIMUsername + "," + iVar.field_openIMSnsFlag, null);
        return super.update(iVar, strArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [xu4.a0] */
    /* JADX WARN: Type inference failed for: r2v1, types: [xu4.a0] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.String] */
    public void x0() {
        ?? r26 = this.f417835d;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jN = 0;
        try {
            try {
                jN = r26.n();
                r26.i("OpenIMSnsFlag", "DROP TABLE OpenIMSnsFlag");
                r26.i("OpenIMSnsFlag", f417834e[0]);
            } catch (Exception e16) {
                m2.e("MicroMsg.Openim.OpenIMSnsFlagStg", "drop table Error :" + e16.getMessage(), null);
            }
            r26.h(jN);
            r26 = "deleteTable cost:%s";
            m2.j("MicroMsg.Openim.OpenIMSnsFlagStg", "deleteTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Throwable th6) {
            r26.h(jN);
            throw th6;
        }
    }
}
