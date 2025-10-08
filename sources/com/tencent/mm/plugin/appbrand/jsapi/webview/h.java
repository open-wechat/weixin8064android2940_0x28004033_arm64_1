package com.tencent.mm.plugin.appbrand.jsapi.webview;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import kotlin.Result;

/* loaded from: classes6.dex */
public final class h implements com.tencent.mm.ipcinvoker.s {

    /* renamed from: d */
    public final /* synthetic */ EmojiFetcher$EmojiArgs f78957d;

    /* renamed from: e */
    public final /* synthetic */ kotlinx.coroutines.q f78958e;

    /* renamed from: f */
    public final /* synthetic */ String f78959f;

    public h(EmojiFetcher$EmojiArgs emojiFetcher$EmojiArgs, kotlinx.coroutines.q qVar, String str) {
        this.f78957d = emojiFetcher$EmojiArgs;
        this.f78958e = qVar;
        this.f78959f = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v8 */
    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        IPCString iPCString = (IPCString) obj;
        byte[] bArr = null;
        String strM311constructorimpl = iPCString != null ? iPCString.f64406d : 0;
        StringBuilder sb6 = new StringBuilder("fetch with args:");
        EmojiFetcher$EmojiArgs emojiFetcher$EmojiArgs = this.f78957d;
        sb6.append(emojiFetcher$EmojiArgs);
        sb6.append(", onCallback(");
        sb6.append((String) strM311constructorimpl);
        sb6.append(')');
        m2.j("MicroMsg.AppBrandHTMLWebView.EmojiFetcher", sb6.toString(), null);
        boolean z16 = strM311constructorimpl == 0 || strM311constructorimpl.length() == 0;
        kotlinx.coroutines.q qVar = this.f78958e;
        try {
            if (z16) {
                ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(null));
                return;
            }
            try {
                byte[] bArrC = wm5.d.c(w6.F(strM311constructorimpl));
                i.f78961b.put(this.f78959f, bArrC);
                w6.h(strM311constructorimpl);
                bArr = bArrC;
            } catch (IOException e16) {
                m2.e("MicroMsg.AppBrandHTMLWebView.EmojiFetcher", "fetch with args:" + emojiFetcher$EmojiArgs + ", decode gif bytes with exception:" + e16, null);
                w6.h(strM311constructorimpl);
            }
            strM311constructorimpl = Result.m311constructorimpl(bArr);
            ((kotlinx.coroutines.r) qVar).resumeWith(strM311constructorimpl);
        } catch (Throwable th6) {
            w6.h(strM311constructorimpl);
            throw th6;
        }
    }

    @Override // com.tencent.mm.ipcinvoker.s
    public void b(Exception exc) {
        m2.e("MicroMsg.AppBrandHTMLWebView.EmojiFetcher", "fetch with args:" + this.f78957d + ", onCaughtInvokeException(" + exc + ')', null);
        this.f78958e.resumeWith(Result.m311constructorimpl(null));
    }

    @Override // com.tencent.mm.ipcinvoker.s
    public void d() {
        m2.e("MicroMsg.AppBrandHTMLWebView.EmojiFetcher", "fetch with args:" + this.f78957d + ", onBridgeNotFound()", null);
        this.f78958e.resumeWith(Result.m311constructorimpl(null));
    }
}
