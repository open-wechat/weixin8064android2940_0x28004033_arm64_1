package com.tencent.mm.pluginsdk.ui;

import android.os.Looper;
import android.os.Message;

/* loaded from: classes4.dex */
public class d extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractVideoView f180367a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(AbstractVideoView abstractVideoView, Looper looper) {
        super(looper);
        this.f180367a = abstractVideoView;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int i16 = message.what;
        AbstractVideoView abstractVideoView = this.f180367a;
        if (i16 == 1) {
            abstractVideoView.N.run();
        } else {
            if (i16 != 2) {
                return;
            }
            abstractVideoView.P.run();
        }
    }
}
