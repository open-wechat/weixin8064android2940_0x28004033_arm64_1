package com.tencent.mm.plugin.finder.feed.ui;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class xk extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTingAudioCollectionUI f104901d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xk(FinderTingAudioCollectionUI finderTingAudioCollectionUI) {
        super(0);
        this.f104901d = finderTingAudioCollectionUI;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity context = this.f104901d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return Boolean.valueOf(((com.tencent.mm.plugin.finder.profile.uic.n2) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.profile.uic.n2.class)).isSelf());
    }
}
