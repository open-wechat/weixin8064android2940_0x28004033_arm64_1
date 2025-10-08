package com.tencent.mm.ui.conversation;

import android.database.Cursor;
import com.tencent.mm.pointers.PBool;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f194550d;

    public b1(c1 c1Var) {
        this.f194550d = c1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConvDelLogic", "deleteConv onClick() convBox threadpool execute", null);
        com.tencent.mm.storage.q3 q3Var = (com.tencent.mm.storage.q3) nt0.n8.b().s();
        q3Var.getClass();
        LinkedList<com.tencent.mm.storage.p3> linkedList = new LinkedList();
        Cursor cursorS = q3Var.s(1, null, "conversationboxservice", -1);
        if (cursorS != null && cursorS.getCount() > 0) {
            while (cursorS.moveToNext()) {
                com.tencent.mm.storage.p3 p3Var = new com.tencent.mm.storage.p3();
                p3Var.convertFrom(cursorS);
                linkedList.add(p3Var);
            }
            cursorS.close();
        }
        for (com.tencent.mm.storage.p3 p3Var2 : linkedList) {
            com.tencent.mm.storage.i8 i8VarR7 = ((com.tencent.mm.storage.k8) nt0.n8.b().v()).r7(p3Var2.l1());
            ((lv0.b0) nt0.n8.b().x()).f(new lv0.m(p3Var2.l1(), i8VarR7.P0()));
            boolean zE4 = com.tencent.mm.storage.d3.E4(p3Var2.l1());
            c1 c1Var = this.f194550d;
            if (zE4) {
                u1.b(c1Var.f194698e, p3Var2.l1(), new PBool(), null, false);
            } else {
                u1.d(c1Var.f194698e, p3Var2.l1(), p3Var2, new PBool(), null, false);
            }
        }
    }
}
