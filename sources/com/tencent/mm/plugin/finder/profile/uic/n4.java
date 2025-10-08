package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class n4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedUIC f117160d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4(FinderProfileFeedUIC finderProfileFeedUIC) {
        super(0);
        this.f117160d = finderProfileFeedUIC;
    }

    @Override // di5.a
    public Object invoke() {
        Activity context = this.f117160d.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            return (n2) zVar.a((AppCompatActivity) context).a(n2.class);
        }
        throw new IllegalStateException("Check failed.".toString());
    }
}
