package com.tencent.mm.chatroom.ui;

import java.io.UnsupportedEncodingException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public class ta implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ab f61544d;

    public ta(ab abVar) {
        this.f61544d = abVar;
    }

    @Override // java.lang.Runnable
    public void run() throws UnsupportedEncodingException {
        boolean zEquals;
        this.f61544d.f61103m = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ab abVar = this.f61544d;
        List listQ6 = abVar.f61105o.Q6();
        if (listQ6 == null) {
            abVar.getClass();
        } else {
            abVar.f61102i.clear();
            for (int i16 = 0; i16 < listQ6.size(); i16++) {
                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n((String) listQ6.get(i16), true);
                SelectMemberUI selectMemberUI = abVar.f61105o;
                selectMemberUI.getClass();
                if (((selectMemberUI instanceof SeeMemberRecordUI) || !nt0.w1.K(d3VarN.h1())) && ((!(zEquals = d3VarN.h1().equals(abVar.f61100g)) || selectMemberUI.f61043t) && !selectMemberUI.L6().contains(d3VarN.h1()))) {
                    if (zEquals && selectMemberUI.f61043t) {
                        abVar.f61102i.add(0, new ra(selectMemberUI, 1, d3VarN));
                    } else {
                        abVar.f61102i.add(new ra(selectMemberUI, 1, d3VarN));
                    }
                }
            }
            Collections.sort(abVar.f61102i, new za(abVar));
            abVar.f61101h = abVar.f61102i;
        }
        ab abVar2 = this.f61544d;
        List list = abVar2.f61102i;
        if (list != null) {
            Iterator it = list.iterator();
            int i17 = 0;
            String str = null;
            while (it.hasNext()) {
                com.tencent.mm.storage.d3 d3Var = ((ra) it.next()).f61503a;
                if (d3Var != null) {
                    String strA = yy0.k.a(abVar2.a(d3Var));
                    String strSubstring = com.tencent.mm.sdk.platformtools.x8.K0(strA) ? "" : strA.startsWith(abVar2.f61097d) ? "#" : strA.toUpperCase().substring(0, 1);
                    HashMap map = abVar2.f61104n;
                    if (i17 == 0) {
                        map.put(strSubstring, Integer.valueOf(i17));
                    } else if (str != null && !strSubstring.equals(str)) {
                        map.put(strSubstring, Integer.valueOf(i17));
                    }
                    str = strSubstring;
                } else {
                    str = null;
                }
                i17++;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectMemberAdapter", "[load data] cost:%sms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        com.tencent.mm.sdk.platformtools.x3.h(new sa(this));
    }
}
