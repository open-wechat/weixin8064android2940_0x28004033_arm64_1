package com.tencent.mm.plugin.brandservice.ui.timeline;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;

/* loaded from: classes6.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f88682d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(BizTestUI bizTestUI) {
        super(0);
        this.f88682d = bizTestUI;
    }

    @Override // di5.a
    public Object invoke() throws IOException {
        InputStream inputStreamOpen = this.f88682d.getAssets().open("mbad_video.txt");
        kotlin.jvm.internal.o.f(inputStreamOpen, "open(...)");
        Reader inputStreamReader = new InputStreamReader(inputStreamOpen, wk5.c.f393260a);
        ((av.b) ((yt.p2) bv4.n0.c(yt.p2.class))).da(1, "mock_ad_card_video_" + System.currentTimeMillis(), (inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192)).readLine());
        return oh5.f0.f319900a;
    }
}
