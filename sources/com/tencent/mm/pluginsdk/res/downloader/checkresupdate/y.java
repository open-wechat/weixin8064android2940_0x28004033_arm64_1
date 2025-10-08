package com.tencent.mm.pluginsdk.res.downloader.checkresupdate;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.CursorWindowAllocationException;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes8.dex */
public abstract class y {
    public static List a(int i16) {
        List listEmptyList;
        com.tencent.mm.pluginsdk.res.downloader.model.l0 l0Var = com.tencent.mm.pluginsdk.res.downloader.model.j0.f179380a;
        xu4.a0 a0Var = !l0Var.f179387e ? null : l0Var.f179383a.f179400d;
        if (a0Var == null) {
            return Collections.emptyList();
        }
        StringBuilder sb6 = new StringBuilder("urlKey");
        Locale locale = Locale.US;
        sb6.append(String.format(locale, " like '%d.%%.data'", Integer.valueOf(i16)));
        sb6.append(" and groupId1=");
        sb6.append(String.format(locale, "'%s'", "CheckResUpdate"));
        try {
            Cursor cursorK = a0Var.k("ResDownloaderRecordTable", null, sb6.toString(), null, null, null, null, 2);
            if (cursorK != null) {
                try {
                    if (!cursorK.isClosed()) {
                        if (cursorK.moveToFirst()) {
                            LinkedList linkedList = new LinkedList();
                            do {
                                com.tencent.mm.pluginsdk.res.downloader.model.n0 n0Var = new com.tencent.mm.pluginsdk.res.downloader.model.n0();
                                n0Var.convertFrom(cursorK);
                                linkedList.add(n0Var);
                            } while (cursorK.moveToNext());
                            listEmptyList = linkedList;
                        } else {
                            listEmptyList = Collections.emptyList();
                        }
                        cursorK.close();
                        return listEmptyList;
                    }
                } finally {
                }
            }
            List listEmptyList2 = Collections.emptyList();
            if (cursorK != null) {
                cursorK.close();
            }
            return listEmptyList2;
        } catch (CursorWindowAllocationException e16) {
            m2.e("MicroMsg.CheckResUpdateRecordLogic", "queryAllWithType(%d) get exception:%s", Integer.valueOf(i16), e16);
            return Collections.emptyList();
        }
    }
}
