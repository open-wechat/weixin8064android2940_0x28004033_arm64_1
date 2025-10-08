package com.tencent.mm.plugin.game.ui.message;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class u implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ v f133193a;

    public u(v vVar) {
        this.f133193a = vVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        yt2.c cVar;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.InteractiveMsgMRecycleView", "do CgiGetInteractiveMsgContentRequest errtype: %s, errcode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        int i16 = fVar.f66520a;
        v vVar = this.f133193a;
        if (i16 == 0 && fVar.f66521b == 0 && (cVar = ((yt2.d) fVar.f66523d).f439364d) != null) {
            Iterator it = cVar.f439360d.iterator();
            while (it.hasNext()) {
                yt2.i iVar = (yt2.i) it.next();
                InteractiveMsgMRecycleView.j1(vVar.f133195d, iVar.f439426d, iVar.f439428f, iVar.f439429g);
            }
        }
        vVar.f133195d.q1();
        return null;
    }
}
