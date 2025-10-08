package com.tencent.mm.ui.conversation;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public class ib implements s53.z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ServiceNotifyConversationUI f194871d;

    public ib(ServiceNotifyConversationUI serviceNotifyConversationUI) {
        this.f194871d = serviceNotifyConversationUI;
    }

    @Override // s53.z
    public void T0(s53.e0 e0Var, s53.d0 d0Var) {
        ArrayList arrayList;
        pb pbVar;
        if (e0Var == null || (arrayList = d0Var.f351946c) == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) it.next();
            if (i8Var != null && "notifymessage".equals(d0Var.f351944a)) {
                String strS0 = ((com.tencent.mm.storage.w8) nt0.n8.b().w()).S0(i8Var);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(strS0) && (pbVar = this.f194871d.f194496g) != null) {
                    pbVar.onNotifyChange(strS0, null);
                }
            }
        }
    }
}
