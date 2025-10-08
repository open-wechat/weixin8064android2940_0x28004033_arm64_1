package com.tencent.mm.ui.chatting.component;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class qb implements s53.z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sb f188007d;

    public qb(sb sbVar) {
        this.f188007d = sbVar;
    }

    @Override // s53.z
    public void T0(s53.e0 e0Var, s53.d0 d0Var) {
        ArrayList arrayList;
        sb sbVar = this.f188007d;
        if (sbVar.f188080e || e0Var == null || d0Var == null || d0Var.f351944a == null || (arrayList = d0Var.f351946c) == null || arrayList.isEmpty()) {
            return;
        }
        nx4.c cVar = sbVar.f186947d;
        String str = cVar.f315263k;
        String strV = cVar.v();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) it.next();
            String strG0 = i8Var.G0();
            String strV0 = i8Var.V0();
            if (strG0 != null && strV0 != null && str != null && kotlin.jvm.internal.o.b(str, strG0) && kotlin.jvm.internal.o.b(strV0, strV)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HasSentMsgComponent", "has sent msg from " + strG0 + ", to " + strV0, null);
                boolean z16 = true;
                sbVar.f188080e = true;
                long longExtra = sbVar.f186947d.g().getIntent().getLongExtra("from_create_group_exit_type", 0L);
                int intExtra = sbVar.f186947d.g().getIntent().getIntExtra("from_create_group_scene", 0);
                if (!(longExtra == 5 || longExtra == 6) && longExtra != 7) {
                    z16 = false;
                }
                if (z16) {
                    ah0.v.J(null, new rb(sbVar, longExtra, intExtra));
                    return;
                }
                return;
            }
        }
    }
}
