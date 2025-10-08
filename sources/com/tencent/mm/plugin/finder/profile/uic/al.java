package com.tencent.mm.plugin.finder.profile.uic;

import androidx.appcompat.app.AppCompatActivity;
import wq4.n71;

/* loaded from: classes2.dex */
public final class al extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ il f116611d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public al(il ilVar) {
        super(0);
        this.f116611d = ilVar;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity activity = this.f116611d.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        return (n71) ((oh5.n) ((FinderProfileAllLayoutUIC) d05.z.f207384a.a(activity).a(FinderProfileAllLayoutUIC.class)).f116503q).getValue();
    }
}
