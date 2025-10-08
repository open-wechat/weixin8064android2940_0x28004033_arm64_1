package com.tencent.mm.chatroom.ui;

import android.database.Cursor;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public class ib implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mb f61300d;

    public ib(mb mbVar) {
        this.f61300d = mbVar;
    }

    @Override // java.lang.Runnable
    public void run() throws UnsupportedEncodingException {
        this.f61300d.f61394i = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        mb mbVar = this.f61300d;
        List list = mbVar.f61396n.f61057q;
        ((ArrayList) list).clear();
        Cursor cursorR0 = ((com.tencent.mm.storage.w8) ((jd3.e) ((un0.f) bv4.n0.c(un0.f.class))).aa()).R0(null);
        if (cursorR0 != null) {
            try {
                try {
                    cursorR0.moveToFirst();
                    while (!cursorR0.isAfterLast()) {
                        nb nbVar = new nb(null);
                        nbVar.f61423c = cursorR0.getString(0);
                        nbVar.f61422b = cursorR0.getString(1);
                        nbVar.f61424d = cursorR0.getInt(2);
                        if (com.tencent.mm.sdk.platformtools.x8.K0(nbVar.f61423c)) {
                            if (nbVar.f61422b.endsWith("@app")) {
                                h21.b5 b5VarDa = ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).da(nbVar.f61422b);
                                if (b5VarDa != null) {
                                    nbVar.f61423c = b5VarDa.field_nickname;
                                }
                            } else {
                                p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
                                String str = nbVar.f61422b;
                                ((o53.a) u0Var).getClass();
                                nbVar.f61423c = nt0.x1.c(str);
                            }
                        }
                        com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3(nbVar.f61422b);
                        d3Var.U1(nbVar.f61423c);
                        nbVar.f61421a = d3Var;
                        ((ArrayList) list).add(nbVar);
                        cursorR0.moveToNext();
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SelectServiceNotifySenderUI", e16, "", new Object[0]);
                }
            } finally {
                cursorR0.close();
            }
        }
        if (list == null) {
            mbVar.getClass();
        } else {
            mbVar.f61393h.clear();
            int i16 = 0;
            while (true) {
                ArrayList arrayList = (ArrayList) list;
                if (i16 >= arrayList.size()) {
                    break;
                }
                nb nbVar2 = (nb) arrayList.get(i16);
                com.tencent.mm.storage.d3 d3Var2 = nbVar2.f61421a;
                SelectServiceNotifySenderUI selectServiceNotifySenderUI = mbVar.f61396n;
                selectServiceNotifySenderUI.getClass();
                if (!nt0.w1.K(d3Var2.h1()) && ((!d3Var2.h1().equals(null) || selectServiceNotifySenderUI.f61054n) && !new HashSet().contains(d3Var2.h1()))) {
                    mbVar.f61393h.add(nbVar2);
                }
                i16++;
            }
            Collections.sort(mbVar.f61393h, new lb(mbVar));
            mbVar.f61392g = mbVar.f61393h;
        }
        mb mbVar2 = this.f61300d;
        List list2 = mbVar2.f61393h;
        if (list2 != null) {
            Iterator it = list2.iterator();
            String str2 = null;
            int i17 = 0;
            while (it.hasNext()) {
                com.tencent.mm.storage.d3 d3Var3 = ((nb) it.next()).f61421a;
                if (d3Var3 != null) {
                    String strA = yy0.k.a(d3Var3.k2());
                    String strSubstring = com.tencent.mm.sdk.platformtools.x8.K0(strA) ? "" : strA.startsWith(mbVar2.f61389d) ? "#" : strA.toUpperCase().substring(0, 1);
                    HashMap map = mbVar2.f61395m;
                    if (i17 == 0) {
                        map.put(strSubstring, Integer.valueOf(i17));
                    } else if (str2 != null && !strSubstring.equals(str2)) {
                        map.put(strSubstring, Integer.valueOf(i17));
                    }
                    str2 = strSubstring;
                } else {
                    str2 = null;
                }
                i17++;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ServiceNotifyAdapter", "[load data] cost:%sms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        com.tencent.mm.sdk.platformtools.x3.h(new hb(this));
    }
}
