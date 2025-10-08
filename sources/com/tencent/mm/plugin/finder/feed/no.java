package com.tencent.mm.plugin.finder.feed;

import android.app.Activity;
import android.content.DialogInterface;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class no implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f102717d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f102718e;

    public no(Activity activity, BaseFinderFeed baseFinderFeed) {
        this.f102717d = activity;
        this.f102718e = baseFinderFeed;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.finder.assist.v4.f97129a.I(this.f102717d, this.f102718e.getFeedObject(), true);
    }
}
