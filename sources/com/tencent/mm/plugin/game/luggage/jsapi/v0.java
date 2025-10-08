package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.api.IEmojiInfo;

/* loaded from: classes10.dex */
public final class v0 implements yp.q {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.webview.luggage.jsapi.q5 f131344a;

    /* renamed from: b */
    public final /* synthetic */ w0 f131345b;

    /* renamed from: c */
    public final /* synthetic */ Context f131346c;

    public v0(com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var, w0 w0Var, Context context) {
        this.f131344a = q5Var;
        this.f131345b = w0Var;
        this.f131346c = context;
    }

    @Override // yp.q
    public void a(int i16, IEmojiInfo emojiInfo, Object obj) {
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var = this.f131344a;
        if (i16 == -1) {
            q5Var.a("emoji load failed", null);
            return;
        }
        if (i16 == 1) {
            w0 w0Var = this.f131345b;
            w0Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("getStoreEmoticonImage", "EmojiLoader.loadCover StateSuccess cover path = " + emojiInfo.i0(), null);
            if (up4.a.b(emojiInfo.i0())) {
                w0Var.f(emojiInfo, q5Var);
            } else {
                emojiInfo.c0(this.f131346c);
                w0Var.f(emojiInfo, q5Var);
            }
        }
    }
}
