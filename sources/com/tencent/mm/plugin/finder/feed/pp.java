package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class pp implements com.tencent.mm.plugin.finder.feed.model.internal.q0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ tp f102897a;

    public pp(tp tpVar) {
        this.f102897a = tpVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
    public void call(int i16) {
        tp tpVar = this.f102897a;
        int initPos = tpVar.f103244f.n().getInitPos();
        int iA = tpVar.a(initPos);
        MMActivity context = tpVar.f103242d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar != null) {
            jzVar.f126825f = initPos;
        }
        com.tencent.mm.sdk.platformtools.m2.j(tpVar.f103243e, "onRefreshEnd firstLoadMore " + tpVar.f103247i + " initPos " + initPos + " insertIndex:" + iA, null);
        if (!tpVar.f103247i || initPos < 0) {
            return;
        }
        tpVar.f103247i = false;
        ah0.v.V(new op(tpVar, initPos));
    }
}
