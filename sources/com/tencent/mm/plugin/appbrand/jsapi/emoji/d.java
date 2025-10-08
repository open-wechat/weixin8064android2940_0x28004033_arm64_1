package com.tencent.mm.plugin.appbrand.jsapi.emoji;

import com.tencent.mm.feature.emoji.api.o6;
import com.tencent.mm.feature.emoji.r3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JsApiOpenSingleStickerView$OpenEmojiSinglePageResult f76085d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o6 f76086e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f76087f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f76088g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f76089h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ e f76090i;

    public d(e eVar, JsApiOpenSingleStickerView$OpenEmojiSinglePageResult jsApiOpenSingleStickerView$OpenEmojiSinglePageResult, o6 o6Var, String str, String str2, int i16, boolean z16) {
        this.f76090i = eVar;
        this.f76085d = jsApiOpenSingleStickerView$OpenEmojiSinglePageResult;
        this.f76086e = o6Var;
        this.f76087f = str;
        this.f76088g = str2;
        this.f76089h = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.JsApiOpenSingleStickerView", "start showSinglePage", null);
        final JsApiOpenSingleStickerView$OpenEmojiSinglePageResult jsApiOpenSingleStickerView$OpenEmojiSinglePageResult = this.f76085d;
        di5.a aVar = new di5.a() { // from class: com.tencent.mm.plugin.appbrand.jsapi.emoji.d$$a
            @Override // di5.a
            public final Object invoke() {
                d dVar = this.f76091d;
                dVar.getClass();
                JsApiOpenSingleStickerView$OpenEmojiSinglePageResult jsApiOpenSingleStickerView$OpenEmojiSinglePageResult2 = jsApiOpenSingleStickerView$OpenEmojiSinglePageResult;
                jsApiOpenSingleStickerView$OpenEmojiSinglePageResult2.f76081d = true;
                m2.j("MicroMsg.JsApiOpenSingleStickerView", "close emoji page, finishProcess", null);
                dVar.f76090i.finishProcess(jsApiOpenSingleStickerView$OpenEmojiSinglePageResult2);
                return null;
            }
        };
        ((r3) this.f76086e).Sa(this.f76090i.getActivityContext(), this.f76087f, this.f76088g, 42, null, null, 1000042, Boolean.valueOf(this.f76089h), aVar, aVar, aVar);
    }
}
