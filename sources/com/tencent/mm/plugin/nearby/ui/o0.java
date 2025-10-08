package com.tencent.mm.plugin.nearby.ui;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.pv3;

/* loaded from: classes9.dex */
public class o0 implements rw4.e {

    /* renamed from: a */
    public final /* synthetic */ q0 f143367a;

    public o0(q0 q0Var) {
        this.f143367a = q0Var;
    }

    @Override // rw4.e
    public int a() {
        return this.f143367a.getCount();
    }

    @Override // rw4.e
    public String b(int i16) {
        if (i16 >= 0) {
            q0 q0Var = this.f143367a;
            if (i16 < q0Var.getCount()) {
                pv3 pv3Var = (pv3) ((LinkedList) q0Var.f143375g.f143267n).get(i16);
                if (pv3Var == null) {
                    return null;
                }
                return pv3Var.f407688d;
            }
        }
        m2.e("MicroMsg.NearbyFriend", "pos is invalid", null);
        return null;
    }
}
