package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class wy extends s65.o3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gz f105170a;

    public wy(gz gzVar) {
        this.f105170a = gzVar;
    }

    @Override // s65.o3
    public void e(s65.q3 reason) {
        com.tencent.mm.plugin.finder.viewmodel.component.l1 l1Var;
        kotlin.jvm.internal.o.g(reason, "reason");
        if (reason.f352595h <= 0) {
            CharSequence charSequence = reason.f352590c;
            if ((charSequence == null || charSequence.length() == 0) || (l1Var = (com.tencent.mm.plugin.finder.viewmodel.component.l1) ((oh5.n) this.f105170a.f101000o).getValue()) == null) {
                return;
            }
            com.tencent.mm.plugin.finder.viewmodel.component.l1.F3(l1Var, true, reason.f352590c, 0L, null, 12, null);
        }
    }
}
