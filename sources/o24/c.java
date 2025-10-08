package o24;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.thumbplayer.core.common.TPPixelFormat;
import nt0.n8;

/* loaded from: classes4.dex */
public class c implements u0 {
    public c() {
        n8.e().a(TPPixelFormat.TP_PIX_FMT_MEDIACODEC, this);
        n8.e().g(new b());
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        n8.e().s(TPPixelFormat.TP_PIX_FMT_MEDIACODEC, this);
    }
}
