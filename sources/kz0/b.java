package kz0;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ht4.i0;
import ht4.l0;

/* loaded from: classes4.dex */
public class b extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f294642e = {l0.getCreateSQLs(a.f294641t, "AAPayRecord")};

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f294643f = {"*", "rowid"};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f294644d;

    public b(i0 i0Var) {
        super(i0Var, a.f294641t, "AAPayRecord", null);
        this.f294644d = i0Var;
    }

    public a x0(String str) {
        if (x8.K0(str)) {
            return null;
        }
        Cursor cursorK = this.f294644d.k("AAPayRecord", f294643f, "payMsgId=?", new String[]{str}, null, null, null, 2);
        try {
            try {
                if (cursorK.moveToFirst()) {
                    a aVar = new a();
                    aVar.convertFrom(cursorK);
                    cursorK.close();
                    return aVar;
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.AAPayRecordStorage", "getByPayMsgId error: %s", e16.getMessage());
                if (cursorK != null) {
                }
            }
            cursorK.close();
            return null;
        } catch (Throwable th6) {
            if (cursorK != null) {
                cursorK.close();
            }
            throw th6;
        }
    }
}
