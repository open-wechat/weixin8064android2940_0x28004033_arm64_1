package com.tencent.mm.feature.emoji;

import android.content.Context;
import com.tencent.mm.storage.emotion.EmojiInfo;

/* loaded from: classes10.dex */
public final class h3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f62464d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EmojiInfo f62465e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f62466f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f62467g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f62468h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f62469i;

    public h3(Context context, EmojiInfo emojiInfo, boolean z16, int i16, int i17, String str) {
        this.f62464d = context;
        this.f62465e = emojiInfo;
        this.f62466f = z16;
        this.f62467g = i16;
        this.f62468h = i17;
        this.f62469i = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ru1.e.d(ru1.e.f349658a, this.f62464d, this.f62465e, this.f62466f, null, null, null, 0, 0L, this.f62467g, this.f62468h, 0L, null, null, this.f62469i, 7416, null);
    }
}
