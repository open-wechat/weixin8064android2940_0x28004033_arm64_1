package com.tencent.mm.pluginsdk.ui.otherway;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.kc;
import wq4.fi6;
import wq4.o85;
import wq4.us5;

/* loaded from: classes6.dex */
public final class e0 {

    /* renamed from: a */
    public static final e0 f180502a = new e0();

    public final void a(String str, String str2) {
        Object next;
        m2.j("MicroMsg.OpenByOtherMMKV", "addUseRecord: " + str + ", " + str2, null);
        if (x8.K0(str) || x8.K0(str2)) {
            return;
        }
        r4 r4VarI = r4.I("recent_use_app_mmkv", 2, null);
        o85 o85Var = new o85();
        byte[] bArrJ = r4VarI.j(str2);
        if (bArrJ != null) {
            o85Var.parseFrom(bArrJ);
        }
        LinkedList records = o85Var.f406379d;
        kotlin.jvm.internal.o.f(records, "records");
        Iterator it = records.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (kotlin.jvm.internal.o.b(((fi6) next).f399108d, str)) {
                    break;
                }
            }
        }
        fi6 fi6Var = (fi6) next;
        if (fi6Var != null) {
            fi6Var.f399109e = kc.c();
        } else {
            fi6 fi6Var2 = new fi6();
            fi6Var2.f399108d = str;
            fi6Var2.f399109e = kc.c();
            records.add(fi6Var2);
        }
        r4VarI.D(str2, o85Var.toByteArray());
        us5 us5Var = new us5();
        byte[] bArrJ2 = r4VarI.j("shortcut:" + str2);
        if (bArrJ2 != null) {
            us5Var.parseFrom(bArrJ2);
        }
        LinkedList linkedList = us5Var.f411930d;
        if (linkedList != null) {
            linkedList.remove(str);
            linkedList.add(0, str);
            while (linkedList.size() > 3) {
                m2.j("MicroMsg.OpenByOtherMMKV", "addShortCupApp remove: " + ((String) linkedList.remove(linkedList.size() - 1)), null);
            }
        }
        r4VarI.D("shortcut:" + str2, us5Var.toByteArray());
    }
}
