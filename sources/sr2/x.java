package sr2;

import com.tencent.pigeon.flutter_voip.FLTextureInfo;
import com.tencent.pigeon.flutter_voip.VoIPFlutterApi;

/* loaded from: classes12.dex */
public final class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ or2.f f358374d;

    public x(or2.f fVar) {
        this.f358374d = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        or2.f fVar = this.f358374d;
        int i16 = fVar.f321498d;
        int i17 = fVar.f321499e;
        int i18 = fVar.f321500f;
        FLTextureInfo fLTextureInfo = new FLTextureInfo(fVar.f321495a, i16, i17, i18, false);
        VoIPFlutterApi voIPFlutterApi = b0.f358302e;
        if (voIPFlutterApi != null) {
            voIPFlutterApi.onTextureInfoChanged(fLTextureInfo, new b("callback onTextureInfoChanged textureId:" + fLTextureInfo.getTextureId() + ", width:" + fLTextureInfo.getWidth() + ", height:" + fLTextureInfo.getHeight() + ", orientation:" + i18 + ", oldWidth:" + i16 + ", oldHeight:" + i17 + ", "));
        }
    }
}
