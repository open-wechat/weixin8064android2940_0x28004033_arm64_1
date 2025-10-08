package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes3.dex */
public final class qm implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kn f108003d;

    public qm(kn knVar) {
        this.f108003d = knVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        FinderJumpInfo finderJumpInfo = (FinderJumpInfo) obj;
        if (finderJumpInfo != null) {
            kn knVar = this.f108003d;
            synchronized (knVar) {
                ah0.v.V(new cn(knVar, finderJumpInfo));
            }
        }
    }
}
