package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.DialogInterface;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class j00 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f126719d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f126720e;

    public j00(MMActivity mMActivity, BaseFinderFeed baseFinderFeed) {
        this.f126719d = mMActivity;
        this.f126720e = baseFinderFeed;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.finder.assist.v4.f97129a.I(this.f126719d, this.f126720e.getFeedObject(), true);
    }
}
