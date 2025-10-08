package com.tencent.mm.plugin.music.ui;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes9.dex */
public class x extends q3 {

    /* renamed from: a */
    public final /* synthetic */ MusicMainUI f142040a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(MusicMainUI musicMainUI, Looper looper) {
        super(looper);
        this.f142040a = musicMainUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (message.what == 1) {
            int i16 = MusicMainUI.f141884J;
            this.f142040a.P6();
        }
    }
}
