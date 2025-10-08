package com.tencent.mm.plugin.wenote.ui.nativenote;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.n8;
import wq4.pl0;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes13.dex */
public class p1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f178046d;

    public p1(m1 m1Var) {
        this.f178046d = m1Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        LinkedList linkedList;
        m1 m1Var = this.f178046d;
        m1Var.f178028d.f178020d.f177945n.a();
        pl4.a aVar = new pl4.a();
        aVar.f328356b = false;
        aVar.f328362h = false;
        m1Var.f178028d.f178020d.C1.b(aVar, false);
        NoteEditorUI noteEditorUI = m1Var.f178028d.f178020d;
        tl4.n0 n0Var = noteEditorUI.f177945n;
        int i16 = n0Var.f365683q;
        n0Var.f365683q = 3;
        String strP = noteEditorUI.C1.p(false);
        NoteEditorUI noteEditorUI2 = m1Var.f178028d.f178020d;
        ol4.s sVar = noteEditorUI2.D1;
        tl0 tl0VarN = noteEditorUI2.C1.n(strP);
        sVar.f320588a = strP;
        LinkedList linkedList2 = new LinkedList();
        if (tl0VarN == null || tl0VarN.f410838f.size() <= 1) {
            linkedList = null;
        } else {
            Iterator it = tl0VarN.f410838f.iterator();
            while (it.hasNext()) {
                zk0 zk0Var = (zk0) it.next();
                String strC = ol4.k.c(zk0Var);
                if (!x8.K0(strC) && zk0Var.I == 2 && w6.k(strC)) {
                    pl0 pl0Var = new pl0();
                    pl0Var.f407436d = zk0Var.M;
                    pl0Var.f407437e = zk0Var.f416111u;
                    pl0Var.f407438f = zk0Var.f416107s;
                    linkedList2.add(pl0Var);
                }
            }
            linkedList = linkedList2;
        }
        n8.e().g(new ol4.e(i16, 1, sVar.f320588a, linkedList, null));
    }
}
