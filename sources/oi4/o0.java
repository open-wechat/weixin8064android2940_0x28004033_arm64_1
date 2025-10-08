package oi4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.websearch.ui.WebSearchImageLoadingUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class o0 implements d30.a0 {

    /* renamed from: d */
    public final /* synthetic */ WebSearchImageLoadingUI f320043d;

    public o0(WebSearchImageLoadingUI webSearchImageLoadingUI) {
        this.f320043d = webSearchImageLoadingUI;
    }

    @Override // d30.a0
    public void f(long j16, long j17, String str, int i16, int i17, Object obj, int i18, int i19, String str2, n1 n1Var) {
        WebSearchImageLoadingUI webSearchImageLoadingUI = this.f320043d;
        m2.j(webSearchImageLoadingUI.f171644e, "onImgTaskEnd msgId: %d, imgLocalId: %d, compressType: %d, errType %d, errCode: %d", Long.valueOf(j17), Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(i18), Integer.valueOf(i19));
        webSearchImageLoadingUI.f171651o = false;
        webSearchImageLoadingUI.N6(false);
    }

    @Override // d30.a0
    public void p(long j16, long j17, String str, int i16, int i17, Object obj) {
        WebSearchImageLoadingUI webSearchImageLoadingUI = this.f320043d;
        m2.j(webSearchImageLoadingUI.f171644e, "onImgTaskCanceled msgId: %d, imgLocalId: %d", Long.valueOf(j17), Long.valueOf(j16));
        webSearchImageLoadingUI.f171651o = false;
    }

    @Override // d30.a0
    public void q(long j16, long j17, String str, int i16, int i17, Object obj, int i18, int i19, n1 n1Var) {
        String str2 = this.f320043d.f171644e;
    }
}
