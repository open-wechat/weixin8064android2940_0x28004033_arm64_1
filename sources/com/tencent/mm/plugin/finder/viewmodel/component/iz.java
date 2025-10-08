package com.tencent.mm.plugin.finder.viewmodel.component;

import android.os.Message;

/* loaded from: classes2.dex */
public final class iz extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ jz f126714a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iz(jz jzVar, String str) {
        super(str);
        this.f126714a = jzVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (message != null) {
            int i16 = message.what;
            jz jzVar = this.f126714a;
            if (i16 == 1) {
                jz.B3(jzVar);
                sendEmptyMessageDelayed(1, 60000L);
            } else if (i16 == 2) {
                jz.B3(jzVar);
                removeCallbacksAndMessages(null);
            }
        }
    }
}
