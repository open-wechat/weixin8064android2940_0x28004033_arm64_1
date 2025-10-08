package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.api.IEmojiInfo;

/* loaded from: classes10.dex */
public class hi implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ IEmojiInfo f138358d;

    /* renamed from: e */
    public final /* synthetic */ boolean f138359e;

    /* renamed from: f */
    public final /* synthetic */ qi f138360f;

    public hi(qi qiVar, IEmojiInfo iEmojiInfo, boolean z16) {
        this.f138360f = qiVar;
        this.f138358d = iEmojiInfo;
        this.f138359e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.x3.h(new gi(this));
    }
}
