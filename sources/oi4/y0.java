package oi4;

import com.tencent.mm.R;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.plugin.websearch.ui.WebSearchImageLoadingUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;

/* loaded from: classes3.dex */
public final class y0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f320085d;

    /* renamed from: e */
    public final /* synthetic */ long f320086e;

    /* renamed from: f */
    public final /* synthetic */ WebSearchImageLoadingUI f320087f;

    public y0(String str, long j16, WebSearchImageLoadingUI webSearchImageLoadingUI) {
        this.f320085d = str;
        this.f320086e = j16;
        this.f320087f = webSearchImageLoadingUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i8 i8VarN = sn0.g0.U0.n(this.f320085d, this.f320086e);
        if (i8VarN == null) {
            return;
        }
        WebSearchImageLoadingUI webSearchImageLoadingUI = this.f320087f;
        int i16 = WebSearchImageLoadingUI.f171643t;
        webSearchImageLoadingUI.getClass();
        boolean z16 = i8VarN.J0() == 1 ? !i8VarN.C2() : !i8VarN.C2();
        m2.j(this.f320087f.f171644e, "tryDownloadImage msgId: %s, msgSvrId: %s, talker: %s, canDownload: %b", Long.valueOf(this.f320086e), Long.valueOf(i8VarN.P0()), i8VarN.V0(), Boolean.valueOf(z16));
        if (z16) {
            ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
            this.f320087f.f171650n = c2.ya().N2(i8VarN.V0(), i8VarN.P0()).f66876a;
            ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
            com.tencent.mm.modelimage.m mVarGa = c2.ga();
            long j16 = this.f320087f.f171650n;
            long j17 = this.f320086e;
            if (mVarGa.b(j16, new g73.a(j17, this.f320085d), 0, Long.valueOf(j17), R.drawable.bzt, this.f320087f.f171654r, 0, true) == 0) {
                this.f320087f.f171651o = true;
                ((rd5.t0) rd5.t0.f344539d).B(new x0(this.f320087f));
            } else {
                WebSearchImageLoadingUI webSearchImageLoadingUI2 = this.f320087f;
                webSearchImageLoadingUI2.getClass();
                ((rd5.t0) rd5.t0.f344539d).B(new r0(webSearchImageLoadingUI2));
            }
        }
    }
}
