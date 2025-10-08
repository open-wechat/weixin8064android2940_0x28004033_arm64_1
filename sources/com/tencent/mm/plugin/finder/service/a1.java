package com.tencent.mm.plugin.finder.service;

import android.content.Context;
import gf5.cc0;
import gf5.fz;
import gf5.jx;
import gf5.kb0;
import gf5.vc0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import pp2.x4;

@cv4.b
/* loaded from: classes2.dex */
public final class a1 extends bv4.w implements x4 {
    public final kb0 aa(com.tencent.mm.plugin.finder.feed.model.c cVar) {
        kb0 kb0Var = new kb0();
        kb0Var.j(new fz().parseFrom(cVar.f101874i));
        kb0Var.g(cVar.f101870e);
        cc0 cc0Var = new cc0();
        cc0Var.c(1.0f);
        cc0Var.d(0);
        kb0Var.i(cc0Var);
        return kb0Var;
    }

    public void da(Context context, com.tencent.mm.plugin.finder.feed.model.c info, List infoList, int i16) {
        jx from;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(infoList, "infoList");
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        kb0 kb0VarAa = aa(info);
        vc0 vc0Var = vc0.TingScene_BizAudioTab;
        ArrayList arrayList = new ArrayList(ph5.d0.q(infoList, 10));
        Iterator it = infoList.iterator();
        while (it.hasNext()) {
            arrayList.add(aa((com.tencent.mm.plugin.finder.feed.model.c) it.next()));
        }
        byte[] bArr = info.f101875j;
        if (bArr != null) {
            from = new jx().parseFrom(bArr);
            kotlin.jvm.internal.o.f(from, "parseFrom(...)");
        } else {
            from = null;
        }
        j0Var.hh(context, kb0VarAa, vc0Var, arrayList, from, i16, false);
    }
}
