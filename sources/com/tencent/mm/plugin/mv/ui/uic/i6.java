package com.tencent.mm.plugin.mv.ui.uic;

import com.tencent.mm.plugin.music.ui.LyricView;

/* loaded from: classes9.dex */
public final class i6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f142391d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f142392e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k6 f142393f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i6(int i16, int i17, k6 k6Var) {
        super(0);
        this.f142391d = i16;
        this.f142392e = i17;
        this.f142393f = k6Var;
    }

    @Override // di5.a
    public Object invoke() {
        LyricView lyricView;
        int i16 = this.f142391d;
        if (i16 >= 0 && this.f142392e >= 0 && (lyricView = this.f142393f.f142437d) != null) {
            lyricView.setCurrentTime(i16);
        }
        return oh5.f0.f319900a;
    }
}
