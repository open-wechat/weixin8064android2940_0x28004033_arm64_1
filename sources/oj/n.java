package oj;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import ph5.c1;
import rg0.j1;
import xu4.a0;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a */
    public static final n f320210a = new n();

    /* renamed from: b */
    public static b f320211b;

    public final List a(String bizName, String slotId) {
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(slotId, "slotId");
        b bVarB = b();
        if (bVarB != null) {
            String strConcat = "select * from AdvertisePushDBInfo where message_slotid=".concat(slotId);
            arrayList = new ArrayList();
            Cursor cursorRawQuery = bVarB.rawQuery(strConcat, new String[0]);
            while (cursorRawQuery.moveToNext()) {
                a aVar = new a();
                aVar.convertFrom(cursorRawQuery);
                arrayList.add(aVar);
            }
            cursorRawQuery.close();
            m2.j("MicroMsg.AdvertisePushDBInfoStorage", "getSpecificSlotMsg:" + arrayList, null);
        } else {
            arrayList = new ArrayList();
        }
        g0.INSTANCE.c(27060, bizName, 1, slotId, Integer.valueOf(arrayList.size()));
        return arrayList;
    }

    public final b b() {
        if (f320211b == null && j1.a()) {
            synchronized (this) {
                if (f320211b == null) {
                    f320211b = f320210a.c();
                }
            }
        }
        return f320211b;
    }

    public final b c() {
        String str = j1.u().h() + "AdvertisePushMsg.db";
        a0 a0Var = new a0();
        if (a0Var.x(str, c1.h(new oh5.l(1254747469, m.f320209a)), true, true)) {
            return new b(a0Var);
        }
        throw new SQLiteException("AdvertisePushMsg db init failed");
    }
}
