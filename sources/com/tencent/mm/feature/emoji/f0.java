package com.tencent.mm.feature.emoji;

import com.tencent.mm.storage.emotion.EmojiInfo;

/* loaded from: classes10.dex */
public class f0 implements yp.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.k4 f62426a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EmojiInfo f62427b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b0 f62428c;

    public f0(b0 b0Var, com.tencent.mm.storage.k4 k4Var, EmojiInfo emojiInfo) {
        this.f62428c = b0Var;
        this.f62426a = k4Var;
        this.f62427b = emojiInfo;
    }

    @Override // yp.p
    public void a(boolean z16) {
        b0 b0Var = this.f62428c;
        b0Var.Fa(this.f62426a);
        com.tencent.mm.feature.emoji.api.q5 q5Var = b0Var.f62373n;
        if (q5Var != null) {
            q5Var.a(z16, this.f62427b);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiFeatureService", "doCDNDownloadScene callback is null", null);
        }
    }
}
