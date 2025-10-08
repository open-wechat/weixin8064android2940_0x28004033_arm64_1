package com.tencent.mm.plugin.finder.feed;

import android.content.DialogInterface;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class el implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kl f100802d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f100803e;

    public el(kl klVar, BaseFinderFeed baseFinderFeed) {
        this.f100802d = klVar;
        this.f100803e = baseFinderFeed;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.finder.assist.v4.f97129a.I(this.f100802d.f101370d, this.f100803e.getFeedObject(), true);
    }
}
