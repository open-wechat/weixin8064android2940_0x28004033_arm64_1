package com.tencent.mm.plugin.fts.ui;

import com.tencent.mm.autogen.events.BizPreSearchEvent;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes9.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizPreSearchEvent f129838d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f129839e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FTSAddFriendUI f129840f;

    public r(FTSAddFriendUI fTSAddFriendUI, BizPreSearchEvent bizPreSearchEvent, int i16) {
        this.f129840f = fTSAddFriendUI;
        this.f129838d = bizPreSearchEvent;
        this.f129839e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = FTSAddFriendUI.Y;
        FTSAddFriendUI fTSAddFriendUI = this.f129840f;
        fTSAddFriendUI.getClass();
        x3.h(new s(fTSAddFriendUI));
        if (this.f129838d.f51354h.f214614a) {
            fTSAddFriendUI.S = 1;
        } else {
            fTSAddFriendUI.S = -1;
        }
        FTSAddFriendUI.W6(fTSAddFriendUI, this.f129839e);
    }
}
