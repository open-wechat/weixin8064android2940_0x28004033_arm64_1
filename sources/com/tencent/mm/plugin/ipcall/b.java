package com.tencent.mm.plugin.ipcall;

import android.database.Cursor;
import com.tencent.mm.plugin.ipcall.model.r;
import com.tencent.mm.sdk.platformtools.g5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import ht4.i0;
import java.util.ArrayList;
import java.util.Iterator;
import nt0.n8;
import xu4.a0;

/* loaded from: classes10.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c f133965d;

    public b(c cVar) {
        this.f133965d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        Cursor cursorK;
        c cVar = this.f133965d;
        cVar.getClass();
        System.currentTimeMillis();
        ArrayList arrayListG0 = r.aa().G0();
        if (arrayListG0 != null && arrayListG0.size() > 0) {
            arrayListG0.size();
            bz2.d dVarAa = r.aa();
            long id6 = Thread.currentThread().getId();
            i0 i0Var = dVarAa.f18728d;
            long jB = i0Var instanceof a0 ? ((a0) i0Var).b(id6) : -1L;
            Iterator it = arrayListG0.iterator();
            while (it.hasNext()) {
                bz2.c cVar2 = (bz2.c) it.next();
                String str = cVar2.field_contactId;
                g5 g5Var = cz2.c.f207027a;
                String strI = null;
                strI = null;
                strI = null;
                strI = null;
                Cursor cursor = null;
                strI = null;
                if (!x8.K0(str)) {
                    rz0.b bVarAa = nz0.k.aa();
                    bVarAa.getClass();
                    if (!x8.K0(str)) {
                        try {
                            cursorK = bVarAa.f350877d.k("addr_upload2", null, "peopleid=?", new String[]{str}, null, null, null, 2);
                        } catch (Exception e16) {
                            e = e16;
                            cursorK = null;
                        } catch (Throwable th6) {
                            th = th6;
                        }
                        try {
                            try {
                                if (cursorK.moveToFirst()) {
                                    rz0.a aVar = new rz0.a();
                                    aVar.b(cursorK);
                                    strI = aVar.i();
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                cursor = cursorK;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                throw th;
                            }
                        } catch (Exception e17) {
                            e = e17;
                            m2.e("MicroMsg.AddrUploadStorage", "getFriendUsernameBySystemAddrBookPeopleId, error:%s", e.getMessage());
                            if (cursorK != null) {
                                cursorK.close();
                            }
                            if (cVar2.systemRowid <= 0) {
                            }
                        }
                        cursorK.close();
                    }
                }
                if (cVar2.systemRowid <= 0 && !x8.K0(strI) && ((!x8.K0(cVar2.field_wechatUsername) && !cVar2.field_wechatUsername.equals(strI)) || x8.K0(cVar2.field_wechatUsername))) {
                    cVar2.field_wechatUsername = strI;
                    r.aa().update(cVar2.systemRowid, cVar2);
                }
            }
            r.aa().x0(jB);
        }
        System.currentTimeMillis();
        cVar.f133967d = false;
        n8.b().q().x(y2.USERINFO_IPCALL_ADDRESS_GETMFRIEND_LASTUPDATE_TIME_LONG, Long.valueOf(System.currentTimeMillis()));
    }
}
