package com.tencent.mm.plugin.game.model;

import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class u1 extends t1 {

    /* renamed from: a, reason: collision with root package name */
    public final vv2.n2 f132047a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedList f132048b;

    /* renamed from: c, reason: collision with root package name */
    public final int f132049c;

    public u1(com.tencent.mm.protobuf.f fVar, int i16, int i17) {
        int i18;
        this.f132049c = 0;
        if (fVar == null) {
            this.f132047a = new vv2.n2();
            return;
        }
        vv2.n2 n2Var = (vv2.n2) fVar;
        this.f132047a = n2Var;
        this.f132049c = i16;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = n2Var.f386636d;
        if (linkedList2 != null) {
            int i19 = i17 + 1;
            Iterator it = linkedList2.iterator();
            while (it.hasNext()) {
                b bVarA = t1.a((vv2.h) it.next());
                if (bVarA != null) {
                    int i26 = this.f132049c;
                    if (i26 != 1) {
                        if (i26 == 2) {
                            bVarA.f131779h2 = 15;
                            bVarA.f131780i2 = com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi.v.CTRL_INDEX;
                            i18 = i19 + 1;
                            bVarA.f131781j2 = i19;
                        }
                        linkedList.add(bVarA);
                    } else {
                        bVarA.f131779h2 = 16;
                        bVarA.f131780i2 = 1601;
                        i18 = i19 + 1;
                        bVarA.f131781j2 = i19;
                    }
                    i19 = i18;
                    linkedList.add(bVarA);
                }
            }
        }
        this.f132048b = linkedList;
        aw2.n.c(linkedList);
    }
}
