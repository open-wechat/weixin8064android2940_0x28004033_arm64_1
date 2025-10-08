package hm;

import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.chatroom.storage.GroupToolItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import nt0.kc;
import r53.s3;

@cv4.b
/* loaded from: classes7.dex */
public class k0 extends bv4.w implements s3 {
    public void aa(String str) {
        rm.h hVarC;
        if (!d3.A4(str) || (hVarC = km.l0.c(str)) == null || hVarC.field_queryState == 0) {
            return;
        }
        hVarC.y0(new GroupToolItem("roomaa@app.origin", "", kc.a()));
        m2.j("MicroMsg.roomtools.RoomTodoService", "handleGroupToolByLaunchAA room:%s result:%s", str, Boolean.valueOf(((nm.j) n0.c(nm.j.class)).ga().update(hVarC, new String[0])));
    }

    public void da() {
        ArrayList<rm.h> arrayList = null;
        m2.j("MicroMsg.roomtools.RoomToolsHelp", "resetAllGroupToolsRecentUse", null);
        Cursor cursorL = ((nm.j) n0.c(nm.j.class)).ga().f346930d.l("GroupTools", rm.h.f346925v.f264827c, null, null, null, null, null);
        if (cursorL != null) {
            try {
                arrayList = new ArrayList();
                while (cursorL.moveToNext()) {
                    rm.h hVar = new rm.h();
                    hVar.convertFrom(cursorL);
                    arrayList.add(hVar);
                }
            } finally {
                cursorL.close();
            }
        }
        if (arrayList != null) {
            for (rm.h hVar2 : arrayList) {
                hVar2.field_queryState = 0;
                ((nm.j) n0.c(nm.j.class)).ga().update(hVar2, new String[0]);
            }
        }
    }
}
