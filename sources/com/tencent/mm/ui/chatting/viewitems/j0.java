package com.tencent.mm.ui.chatting.viewitems;

import java.util.LinkedList;
import wq4.jz6;

/* loaded from: classes7.dex */
public class j0 implements bu0.d0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f191540d;

    /* renamed from: e, reason: collision with root package name */
    public final nx4.c f191541e;

    public j0(nx4.c cVar, String str) {
        this.f191540d = str;
        this.f191541e = cVar;
    }

    @Override // bu0.d0
    public void a(LinkedList linkedList) {
        bu0.e0 e0VarMa = bu0.x2.Ma();
        synchronized (e0VarMa.f17812d) {
            if (e0VarMa.f17816h.contains(this)) {
                e0VarMa.f17816h.remove(this);
            }
        }
        if (linkedList == null || linkedList.size() <= 0) {
            return;
        }
        Integer numValueOf = Integer.valueOf(linkedList.size());
        String str = this.f191540d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItem", "onKFSceneEnd, workers size : %d. callbackid=%s", numValueOf, str);
        if (this.f191541e != null) {
            boolean z16 = false;
            if (linkedList.size() != 0) {
                int i16 = 0;
                while (true) {
                    if (i16 >= linkedList.size()) {
                        break;
                    }
                    jz6 jz6Var = (jz6) linkedList.get(i16);
                    if (jz6Var != null && !com.tencent.mm.sdk.platformtools.x8.K0(jz6Var.f402779d) && jz6Var.f402779d.equals(str)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItem", "needCallback find match kfopenid", null);
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(jz6Var.f402781f)) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItem", "needCallback: true", null);
                            z16 = true;
                            break;
                        }
                    }
                    i16++;
                }
            }
            if (z16) {
                com.tencent.mm.sdk.platformtools.x3.h(new i0(this));
            }
        }
    }

    @Override // bu0.d0
    public String d() {
        return this.f191540d;
    }
}
