package i73;

import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.i8;
import gl.d4;
import java.util.ArrayList;
import java.util.Iterator;
import r53.i3;
import rd5.t0;
import rg0.j1;

/* loaded from: classes7.dex */
public interface i extends bv4.m {
    public static final /* synthetic */ int G0 = 0;

    static void J3() {
        ll.o oVar = (ll.o) ((i) n0.c(i.class));
        oVar.getClass();
        ((t0) t0.f344539d).q(new ll.k(oVar), "reportC2CMediaInfo");
        r4.G().y("last_calcC2CMediaInfo", System.currentTimeMillis());
    }

    static void eb() {
        ArrayList arrayList;
        ((ll.o) ((i) n0.c(i.class))).getClass();
        Cursor cursorR = ((u1) ((i3) j1.s(i3.class))).ga().r(null, 0, 100);
        try {
            ArrayList arrayList2 = new ArrayList();
            int columnIndex = cursorR.getColumnIndex(d4.COL_USERNAME);
            while (cursorR.moveToNext()) {
                arrayList2.add(cursorR.getString(columnIndex));
            }
            Iterator it = arrayList2.iterator();
            int i16 = 0;
            int i17 = 0;
            while (it.hasNext()) {
                String str = (String) it.next();
                int i18 = 0;
                int i19 = 0;
                int i26 = 0;
                do {
                    arrayList = new ArrayList();
                    Cursor cursorR1 = ((u1) ((i3) j1.s(i3.class))).Ka().r1(str, i18, 500);
                    while (cursorR1.moveToNext()) {
                        try {
                            i8 i8Var = new i8();
                            i8Var.convertFrom(cursorR1);
                            i18++;
                            arrayList.add(i8Var);
                            if (i8Var.getType() == 3) {
                                i26++;
                            } else if (i8Var.getType() == 43) {
                                i19++;
                            }
                        } finally {
                        }
                    }
                    cursorR1.close();
                    ai5.b.a(cursorR1, null);
                } while (!arrayList.isEmpty());
                if (i16 < i26) {
                    i16 = i26;
                }
                if (i17 < i19) {
                    i17 = i19;
                }
            }
            r4.G().x("daily_storage_max_img_msg_len", i16);
            r4.G().x("daily_storage_max_video_msg_len", i17);
            r4.G().y("last_calcTypeMessageStorage", System.currentTimeMillis());
        } catch (Throwable unused) {
        }
        cursorR.close();
    }
}
