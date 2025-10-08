package com.tencent.mm.plugin.appbrand.jsapi.webview;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.jvm.internal.h0;

/* loaded from: classes3.dex */
public final class e implements yp.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EmojiFetcher$EmojiArgs f78949a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f78950b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h0 f78951c;

    public e(EmojiFetcher$EmojiArgs emojiFetcher$EmojiArgs, kotlinx.coroutines.q qVar, h0 h0Var) {
        this.f78949a = emojiFetcher$EmojiArgs;
        this.f78950b = qVar;
        this.f78951c = h0Var;
    }

    @Override // yp.p
    public void a(boolean z16) {
        m2.j("MicroMsg.AppBrandHTMLWebView.EmojiFetcher.MMLogic", "load with args:" + this.f78949a + ", async load success:" + z16, null);
        kotlinx.coroutines.q qVar = this.f78950b;
        if (!z16) {
            qVar.resumeWith(Result.m311constructorimpl(null));
        } else {
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(this.f78951c.f292782d));
        }
    }
}
