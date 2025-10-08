package com.tencent.mm.plugin.fav.ui;

import android.os.Looper;
import android.os.Message;

/* loaded from: classes13.dex */
public class d0 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FavBaseUI f94988a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(FavBaseUI favBaseUI, Looper looper) {
        super(looper);
        this.f94988a = favBaseUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (message.what == 52428) {
            FavBaseUI.L6(this.f94988a);
        }
    }
}
