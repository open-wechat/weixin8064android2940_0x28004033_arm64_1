package com.tencent.mm.plugin.ipcall.model;

import android.database.Cursor;
import android.os.Looper;
import android.os.Message;
import com.tencent.mm.plugin.ipcall.ui.a1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import ht4.i0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import xu4.a0;

/* loaded from: classes10.dex */
public class e extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f133994a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, Looper looper) {
        super(looper);
        this.f133994a = gVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        System.currentTimeMillis();
        bz2.d dVarAa = r.aa();
        ArrayList<bz2.c> arrayList = (ArrayList) message.obj;
        dVarAa.getClass();
        if (arrayList != null && arrayList.size() > 0) {
            long id6 = Thread.currentThread().getId();
            i0 i0Var = dVarAa.f18728d;
            long jB = i0Var instanceof a0 ? ((a0) i0Var).b(id6) : -1L;
            m2.j("MicroMsg.IPCallAddressStorage", "getContactIdMap start", null);
            Cursor cursorK = dVarAa.f18728d.k("IPCallAddressItem", new String[]{"contactId"}, null, null, null, null, null, 2);
            HashMap map = new HashMap();
            if (cursorK != null && cursorK.moveToFirst()) {
                do {
                    String string = cursorK.getString(0);
                    if (!map.containsKey(string)) {
                        map.put(string, Boolean.TRUE);
                    }
                } while (cursorK.moveToNext());
            }
            if (cursorK != null) {
                cursorK.close();
            }
            m2.j("MicroMsg.IPCallAddressStorage", "getContactIdMap end", null);
            for (bz2.c cVar : arrayList) {
                if (!map.containsKey(cVar.field_contactId)) {
                    dVarAa.insert(cVar);
                }
            }
            dVarAa.x0(jB);
        }
        System.currentTimeMillis();
        System.currentTimeMillis();
        g gVar = this.f133994a;
        gVar.f133996a = false;
        gVar.getClass();
        gVar.getClass();
        ArrayList arrayList2 = gVar.f133997b;
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            if (fVar != null) {
                ((a1) fVar).f134274a.f134095x.sendEmptyMessage(1);
            }
        }
        arrayList2.clear();
    }
}
