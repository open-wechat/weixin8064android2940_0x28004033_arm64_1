package com.tencent.mm.ui.tools;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public class mb implements com.tencent.mm.modelbase.j1 {

    /* renamed from: d, reason: collision with root package name */
    public static final List f197267d = new LinkedList();

    public static void b(final lb lbVar, androidx.lifecycle.y yVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncOnSceneEnd", "addListener() called with: listener = [" + lbVar + "], owner = [" + yVar + "]", null);
        if (yVar == null) {
            return;
        }
        ((LinkedList) f197267d).add(lbVar);
        yVar.getLifecycle().a(new androidx.lifecycle.f() { // from class: com.tencent.mm.ui.tools.SyncOnSceneEnd$1
            @Override // androidx.lifecycle.f, androidx.lifecycle.h
            public void onDestroy(androidx.lifecycle.y yVar2) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncOnSceneEnd", "onDestroy() called with: owner = [" + yVar2 + "]", null);
                ((LinkedList) mb.f197267d).remove(lbVar);
            }
        });
    }

    @Override // com.tencent.mm.modelbase.j1
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        StringBuilder sb6 = new StringBuilder("current is wechat = ");
        sb6.append(nt0.b2.X());
        sb6.append(", listeners = ");
        List list = f197267d;
        sb6.append(list);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncOnSceneEnd", sb6.toString(), null);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((lb) it.next()).a();
        }
    }
}
