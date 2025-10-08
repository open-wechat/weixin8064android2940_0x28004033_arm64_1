package com.tencent.mm.ui.chatting.viewitems;

import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public class ab implements ym.l {

    /* renamed from: d, reason: collision with root package name */
    public WeakReference f190589d;

    public ab(ua uaVar) {
    }

    @Override // ym.l
    public void C() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameShareChattingLifecycleChangedListener", "johnjh onChattingEnterAnimEnd", null);
    }

    @Override // ym.l
    public void G() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameShareChattingLifecycleChangedListener", "johnjh onChattingExitAnimEnd releasePrepareLiteApp", null);
    }

    @Override // ym.l
    public void H() {
        nx4.c cVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameShareChattingLifecycleChangedListener", "johnjh onChattingExitAnimStart", null);
        WeakReference weakReference = this.f190589d;
        if (weakReference == null || (cVar = (nx4.c) weakReference.get()) == null) {
            return;
        }
        nt0.k2.d().e(za.a(cVar));
        ((com.tencent.mm.ui.chatting.component.v3) ((ym.j) cVar.f315255c.a(ym.j.class))).c(this);
    }

    @Override // ym.l
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameShareChattingLifecycleChangedListener", "johnjh onChattingInit", null);
    }

    @Override // ym.l
    public void w() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameShareChattingLifecycleChangedListener", "johnjh onChattingResume", null);
    }

    @Override // ym.l
    public void x() {
    }

    @Override // ym.l
    public void y() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameShareChattingLifecycleChangedListener", "johnjh onChattingEnterAnimStart", null);
    }
}
