package ic1;

import android.database.Cursor;
import com.tencent.mm.plugin.appbrand.tipsmsg.TipsMsgInfo;
import com.tencent.mm.sdk.platformtools.m2;
import gl.bb;
import ht4.i0;
import ht4.l0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes8.dex */
public final class n extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f269246e;

    /* renamed from: d, reason: collision with root package name */
    public final i0 f269247d;

    static {
        TipsMsgInfo.CREATOR.getClass();
        f269246e = new String[]{l0.getCreateSQLs(TipsMsgInfo.D, "TipsMsgInfo")};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(i0 DB) {
        super(DB, TipsMsgInfo.D, "TipsMsgInfo", bb.f248568q);
        kotlin.jvm.internal.o.g(DB, "DB");
        TipsMsgInfo.CREATOR.getClass();
        this.f269247d = DB;
    }

    public final boolean G0(TipsMsgInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        m2.j("MicroMsg.TipsMsgStorage", "[delete] msgId: " + info.field_msgId + '.', null);
        return super.delete(info, new String[0]);
    }

    public final void x0(TipsMsgInfo info) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(info, "info");
        Cursor cursorRawQuery = rawQuery("select * from TipsMsgInfo where appId = '" + info.field_appId + "' AND busiType = " + info.field_busiType, new String[0]);
        while (cursorRawQuery.moveToNext()) {
            try {
                TipsMsgInfo tipsMsgInfo = new TipsMsgInfo();
                tipsMsgInfo.convertFrom(cursorRawQuery);
                G0(tipsMsgInfo);
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    ai5.b.a(cursorRawQuery, th6);
                    throw th7;
                }
            }
        }
        ai5.b.a(cursorRawQuery, null);
        if (insert(info)) {
            return;
        }
        update(info, new String[0]);
    }
}
