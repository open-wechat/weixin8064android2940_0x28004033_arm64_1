package vu4;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.e0;
import ht4.i0;
import ht4.l0;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class b extends l0 {

    /* renamed from: e */
    public static final String[] f386247e = {l0.getCreateSQLs(a.f386246v, "FileMsgInfo")};

    /* renamed from: f */
    public static final String[] f386248f = {"CREATE INDEX IF NOT EXISTS FileMsgInfo_overwriteNewMsgIdIndex ON FileMsgInfo ( overwriteNewMsgId )"};

    /* renamed from: d */
    public final i0 f386249d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(i0 db6) {
        super(db6, a.f386246v, "FileMsgInfo", f386248f);
        o.g(db6, "db");
        e0 e0Var = a.f386246v;
        this.f386249d = db6;
    }

    public final a G0(long j16) {
        if (j16 == 0) {
            return null;
        }
        i0 i0Var = this.f386249d;
        e0 e0Var = a.f386246v;
        Cursor cursorL = i0Var.l("FileMsgInfo", a.f386246v.f264827c, "overwriteNewMsgId=?", new String[]{String.valueOf(j16)}, null, null, null);
        try {
            try {
                ArrayList arrayList = new ArrayList();
                while (cursorL.moveToNext()) {
                    a aVar = new a();
                    aVar.convertFrom(cursorL);
                    arrayList.add(aVar);
                }
                a aVar2 = arrayList.size() > 0 ? (a) arrayList.get(0) : null;
                cursorL.close();
                return aVar2;
            } catch (Exception e16) {
                m2.e("MicroMsg.FileMsgInfoStorage", "getFileMsgInfoByOverwriteMsgId Exception:" + e16.getMessage(), null);
                if (cursorL != null) {
                    cursorL.close();
                }
                return null;
            }
        } catch (Throwable th6) {
            if (cursorL != null) {
                cursorL.close();
            }
            throw th6;
        }
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: O0 */
    public boolean insert(a aVar) {
        if (aVar == null) {
            return false;
        }
        return super.insert(aVar);
    }

    public final a x0(long j16) {
        if (j16 == 0) {
            return null;
        }
        i0 i0Var = this.f386249d;
        e0 e0Var = a.f386246v;
        Cursor cursorL = i0Var.l("FileMsgInfo", a.f386246v.f264827c, "msgSvrId=?", new String[]{String.valueOf(j16)}, null, null, null);
        try {
            try {
                ArrayList arrayList = new ArrayList();
                while (cursorL.moveToNext()) {
                    a aVar = new a();
                    aVar.convertFrom(cursorL);
                    arrayList.add(aVar);
                }
                a aVar2 = arrayList.size() > 0 ? (a) arrayList.get(0) : null;
                cursorL.close();
                return aVar2;
            } catch (Exception e16) {
                m2.e("MicroMsg.FileMsgInfoStorage", "getFileMsgInfo Exception:" + e16.getMessage(), null);
                if (cursorL != null) {
                    cursorL.close();
                }
                return null;
            }
        } catch (Throwable th6) {
            if (cursorL != null) {
                cursorL.close();
            }
            throw th6;
        }
    }
}
