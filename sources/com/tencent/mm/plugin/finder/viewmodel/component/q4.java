package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class q4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAtFeedManageUIC f127470d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f127471e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4(FinderAtFeedManageUIC finderAtFeedManageUIC, AppCompatActivity appCompatActivity) {
        super(0);
        this.f127470d = finderAtFeedManageUIC;
        this.f127471e = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return ((com.tencent.mm.plugin.finder.storage.p) ((oh5.n) this.f127470d.f125451i).getValue()).d(this.f127471e);
    }
}
