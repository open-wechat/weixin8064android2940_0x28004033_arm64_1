package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes2.dex */
public final class hh implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileUI f104367d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderJumpInfo f104368e;

    public hh(FinderProfileUI finderProfileUI, FinderJumpInfo finderJumpInfo) {
        this.f104367d = finderProfileUI;
        this.f104368e = finderJumpInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y42.t2 t2Var = y42.t2.f429717a;
        FinderProfileUI finderProfileUI = this.f104367d;
        y42.l0 l0Var = new y42.l0(this.f104368e);
        l0Var.f429625o = "commentScene=" + this.f104367d.getA();
        y42.t2.g(t2Var, finderProfileUI, l0Var, 0, null, 12, null);
    }
}
