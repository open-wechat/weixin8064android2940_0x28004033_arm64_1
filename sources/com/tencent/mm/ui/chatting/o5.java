package com.tencent.mm.ui.chatting;

import android.view.View;
import com.tencent.mm.ui.chatting.viewitems.gt;

/* loaded from: classes7.dex */
public class o5 implements de3.k {

    /* renamed from: a */
    public final nx4.c f189811a;

    public o5(nx4.c cVar) {
        this.f189811a = cVar;
    }

    @Override // de3.k
    public boolean a(View view) {
        gt gtVar = (gt) view.getTag();
        if (gtVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AvatarDoubleClickListener", "onDoubleClick tag null", null);
            return true;
        }
        String str = gtVar.f191144b;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AvatarDoubleClickListener", "onDoubleClick: %s", str);
        if (((ce3.r) bv4.n0.c(ce3.r.class)).ga()) {
            if (((ce3.l) ((de3.j) bv4.n0.c(de3.j.class))).aa(1, this.f189811a.v(), str)) {
                return false;
            }
        }
        return true;
    }
}
