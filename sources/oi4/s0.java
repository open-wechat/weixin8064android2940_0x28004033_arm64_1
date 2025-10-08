package oi4;

import com.tencent.mm.autogen.mmdata.rpt.ChatImageWebSearchActionStruct;
import com.tencent.mm.plugin.websearch.ui.WebSearchImageLoadingUI;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import mh4.e3;

/* loaded from: classes7.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ String f320051d;

    /* renamed from: e */
    public final /* synthetic */ WebSearchImageLoadingUI f320052e;

    /* renamed from: f */
    public final /* synthetic */ int f320053f;

    /* renamed from: g */
    public final /* synthetic */ String f320054g;

    /* renamed from: h */
    public final /* synthetic */ int f320055h;

    /* renamed from: i */
    public final /* synthetic */ long f320056i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(String str, WebSearchImageLoadingUI webSearchImageLoadingUI, int i16, String str2, int i17, long j16) {
        super(0);
        this.f320051d = str;
        this.f320052e = webSearchImageLoadingUI;
        this.f320053f = i16;
        this.f320054g = str2;
        this.f320055h = i17;
        this.f320056i = j16;
    }

    @Override // di5.a
    public Object invoke() {
        WebSearchImageLoadingUI webSearchImageLoadingUI = this.f320052e;
        i8 i8VarN = sn0.g0.U0.n(webSearchImageLoadingUI.getIntent().getStringExtra("key_msg_talker"), webSearchImageLoadingUI.getIntent().getLongExtra("key_msg_id", 0L));
        ChatImageWebSearchActionStruct chatImageWebSearchActionStruct = new ChatImageWebSearchActionStruct();
        chatImageWebSearchActionStruct.r(String.valueOf(i8VarN != null ? Long.valueOf(i8VarN.P0()) : null));
        chatImageWebSearchActionStruct.f52909f = webSearchImageLoadingUI.getIntent().getIntExtra("key_source", 0);
        chatImageWebSearchActionStruct.f52908e = this.f320053f;
        chatImageWebSearchActionStruct.f52910g = 67;
        chatImageWebSearchActionStruct.q("");
        chatImageWebSearchActionStruct.p("");
        if (d3.E4(i8VarN != null ? i8VarN.V0() : null)) {
            chatImageWebSearchActionStruct.f52913j = 2;
        } else {
            chatImageWebSearchActionStruct.f52913j = 1;
        }
        chatImageWebSearchActionStruct.t(this.f320054g);
        chatImageWebSearchActionStruct.s(rj.k.e(this.f320051d));
        chatImageWebSearchActionStruct.f52917n = this.f320055h;
        chatImageWebSearchActionStruct.f52916m = this.f320056i;
        chatImageWebSearchActionStruct.k();
        e3.m(chatImageWebSearchActionStruct);
        return oh5.f0.f319900a;
    }
}
