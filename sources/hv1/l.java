package hv1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class l extends n implements q {

    /* renamed from: t */
    public final String f265311t;

    public l() {
        super(0, 1, null);
        this.f265311t = "MicroMsg.EmojiCapturePreviewRenderer";
    }

    @Override // hv1.q
    public lm0.c c() {
        Object obj = this.f328715g;
        q qVar = obj instanceof q ? (q) obj : null;
        if (qVar != null) {
            return qVar.c();
        }
        return null;
    }

    @Override // pm0.c
    public rm0.a f() {
        m2.j(this.f265311t, "doInitRenderProc, useCpuCrop:false", null);
        return new a(this.f328709a, this.f328710b, this.f328711c, this.f328712d, this.f328713e, this.f328714f);
    }
}
