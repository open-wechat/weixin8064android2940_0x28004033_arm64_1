package com.tencent.mm.plugin.music.ui;

import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FloatBallMusicViewNew f141922d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(FloatBallMusicViewNew floatBallMusicViewNew) {
        super(0);
        this.f141922d = floatBallMusicViewNew;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f141922d.getResources().getDimensionPixelSize(R.dimen.cs));
    }
}
