package oi4;

import com.tencent.mm.autogen.mmdata.rpt.ChatImageWebSearchActionStruct;
import com.tencent.mm.plugin.websearch.ui.WebSearchSnsImageLoadingUI;
import mh4.e3;

/* loaded from: classes7.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ WebSearchSnsImageLoadingUI f320006d;

    /* renamed from: e */
    public final /* synthetic */ int f320007e;

    /* renamed from: f */
    public final /* synthetic */ String f320008f;

    /* renamed from: g */
    public final /* synthetic */ String f320009g;

    /* renamed from: h */
    public final /* synthetic */ int f320010h;

    /* renamed from: i */
    public final /* synthetic */ long f320011i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(WebSearchSnsImageLoadingUI webSearchSnsImageLoadingUI, int i16, String str, String str2, int i17, long j16) {
        super(0);
        this.f320006d = webSearchSnsImageLoadingUI;
        this.f320007e = i16;
        this.f320008f = str;
        this.f320009g = str2;
        this.f320010h = i17;
        this.f320011i = j16;
    }

    @Override // di5.a
    public Object invoke() {
        WebSearchSnsImageLoadingUI webSearchSnsImageLoadingUI = this.f320006d;
        int intExtra = webSearchSnsImageLoadingUI.getIntent().getIntExtra("key_source", 0);
        ChatImageWebSearchActionStruct chatImageWebSearchActionStruct = new ChatImageWebSearchActionStruct();
        chatImageWebSearchActionStruct.r(webSearchSnsImageLoadingUI.f171664o);
        chatImageWebSearchActionStruct.f52909f = intExtra;
        chatImageWebSearchActionStruct.f52908e = this.f320007e;
        switch (intExtra) {
            case 11:
            case 12:
            case 13:
            case 14:
                chatImageWebSearchActionStruct.f52910g = 83;
                break;
            case 15:
            case 16:
                chatImageWebSearchActionStruct.f52910g = webSearchSnsImageLoadingUI.f171661i;
                break;
            case 17:
                chatImageWebSearchActionStruct.f52910g = webSearchSnsImageLoadingUI.f171661i;
                break;
            case 18:
            case 19:
            case 20:
            case 21:
                chatImageWebSearchActionStruct.f52910g = 100;
                break;
            default:
                chatImageWebSearchActionStruct.f52910g = 81;
                break;
        }
        chatImageWebSearchActionStruct.q("");
        chatImageWebSearchActionStruct.p("");
        chatImageWebSearchActionStruct.t(this.f320008f);
        chatImageWebSearchActionStruct.s(rj.k.e(this.f320009g));
        chatImageWebSearchActionStruct.f52917n = this.f320010h;
        chatImageWebSearchActionStruct.f52916m = this.f320011i;
        chatImageWebSearchActionStruct.k();
        e3.m(chatImageWebSearchActionStruct);
        return oh5.f0.f319900a;
    }
}
