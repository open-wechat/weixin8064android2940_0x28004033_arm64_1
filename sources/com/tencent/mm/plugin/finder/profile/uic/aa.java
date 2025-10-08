package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class aa implements pj0.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ lb f116594a;

    public aa(lb lbVar) {
        this.f116594a = lbVar;
    }

    @Override // pj0.p
    public void a(pj0.d task, pj0.u status) {
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(status, "status");
        pj0.u uVar = pj0.u.f327775g;
        lb lbVar = this.f116594a;
        if (status == uVar) {
            tw4.u7.makeText(lbVar.getActivity(), lbVar.getString(R.string.f9b), 0).show();
        } else {
            tw4.u7.makeText(lbVar.getActivity(), lbVar.getString(R.string.f9d), 0).show();
        }
    }
}
