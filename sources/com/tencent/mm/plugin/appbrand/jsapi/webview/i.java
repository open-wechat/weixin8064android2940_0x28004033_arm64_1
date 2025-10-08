package com.tencent.mm.plugin.appbrand.jsapi.webview;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f78960a = new i();

    /* renamed from: b, reason: collision with root package name */
    public static final mn0.i f78961b = new mn0.i(10);

    public final Object a(String str, String str2, String str3, String str4, String str5, Continuation continuation) {
        byte[] bArr = (byte[]) f78961b.get(str);
        if (bArr != null) {
            return bArr;
        }
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        EmojiFetcher$EmojiArgs emojiFetcher$EmojiArgs = new EmojiFetcher$EmojiArgs(str, str2, str3, str4, str5);
        df0.a.b(emojiFetcher$EmojiArgs, g.f78956d, new h(emojiFetcher$EmojiArgs, rVar, str));
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }
}
