package com.tencent.mm.plugin.game.model;

import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import vv2.i4;
import vv2.j4;

/* loaded from: classes9.dex */
public class y1 extends t1 {

    /* renamed from: a */
    public final vv2.k2 f132101a;

    /* renamed from: b */
    public final LinkedList f132102b;

    /* renamed from: c */
    public final LinkedList f132103c;

    /* renamed from: d */
    public final int f132104d;

    public y1(com.tencent.mm.protobuf.f fVar, boolean z16, boolean z17, int i16) {
        this.f132104d = 0;
        if (fVar == null) {
            this.f132101a = new vv2.k2();
            return;
        }
        this.f132101a = (vv2.k2) fVar;
        this.f132104d = i16;
        LinkedList linkedListC = c();
        this.f132102b = linkedListC;
        LinkedList linkedListB = b();
        this.f132103c = linkedListB;
        if (z16) {
            ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).sa().R0("pb_library", fVar);
        }
        if (z17) {
            aw2.n.c(linkedListC);
            aw2.n.c(linkedListB);
        }
    }

    public final LinkedList b() {
        b bVarA;
        vv2.d dVar;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = this.f132101a.f386551e;
        if (linkedList2 == null) {
            return linkedList;
        }
        int i16 = this.f132104d;
        int i17 = i16 + 1;
        int i18 = (i16 / 15) + 901;
        Iterator it = linkedList2.iterator();
        while (it.hasNext()) {
            vv2.f fVar = (vv2.f) it.next();
            int i19 = fVar.f386377d;
            if (i19 == 1) {
                bVarA = t1.a(fVar.f386378e);
                if (bVarA != null) {
                    bVarA.f131781j2 = i17;
                    i17++;
                }
            } else if (i19 == 2 && (dVar = fVar.f386379f) != null) {
                b bVarA2 = t1.a(dVar.f386322d);
                if (bVarA2 != null) {
                    bVarA2.f131772a2 = 1;
                    vv2.d dVar2 = fVar.f386379f;
                    bVarA2.f131775d2 = dVar2.f386324f;
                    bVarA2.f131776e2 = dVar2.f386323e;
                    bVarA2.f131781j2 = i18;
                    i18++;
                }
                bVarA = bVarA2;
            } else {
                bVarA = null;
            }
            if (bVarA != null) {
                bVarA.f131779h2 = 11;
                bVarA.f131780i2 = 1111;
                linkedList.add(bVarA);
            }
        }
        return linkedList;
    }

    public final LinkedList c() {
        i4 i4Var;
        LinkedList linkedList;
        LinkedList linkedList2 = new LinkedList();
        vv2.u3 u3Var = this.f132101a.f386550d;
        if (u3Var != null && (i4Var = u3Var.f386813e) != null && (linkedList = i4Var.f386505d) != null) {
            Iterator it = linkedList.iterator();
            int i16 = 1;
            while (it.hasNext()) {
                j4 j4Var = (j4) it.next();
                b bVarA = t1.a(j4Var.f386534d);
                if (bVarA != null) {
                    bVarA.f131784m2 = j4Var.f386534d.f386443t;
                    bVarA.f131779h2 = 11;
                    bVarA.f131780i2 = 1110;
                    bVarA.f131781j2 = i16;
                    linkedList2.add(bVarA);
                    i16++;
                }
            }
        }
        return linkedList2;
    }

    public y1(byte[] bArr) {
        this.f132104d = 0;
        vv2.k2 k2Var = new vv2.k2();
        this.f132101a = k2Var;
        if (bArr == null || bArr.length == 0) {
            return;
        }
        try {
            k2Var.parseFrom(bArr);
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GamePBDataLibrary", "Parsing Failed: %s", e16.getMessage());
        }
        LinkedList linkedListC = c();
        this.f132102b = linkedListC;
        LinkedList linkedListB = b();
        this.f132103c = linkedListB;
        aw2.n.c(linkedListC);
        aw2.n.c(linkedListB);
    }
}
