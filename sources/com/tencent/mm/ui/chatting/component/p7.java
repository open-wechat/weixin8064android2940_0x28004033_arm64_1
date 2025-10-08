package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.storage.emotion.SmileyPanelConfigInfo;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class p7 implements Runnable {
    public p7(t7 t7Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList;
        com.tencent.mm.smiley.d1 d1VarB = com.tencent.mm.smiley.d1.b();
        synchronized (d1VarB.f182752c) {
            arrayList = new ArrayList(d1VarB.f182752c);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            com.tencent.mm.smiley.d1.b().c(((SmileyPanelConfigInfo) it.next()).field_key);
        }
    }
}
