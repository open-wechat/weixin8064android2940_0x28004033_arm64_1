package sr2;

import com.tencent.pigeon.flutter_voip.FLTextureInfo;
import com.tencent.pigeon.flutter_voip.VoIPFlutterApi;

/* loaded from: classes12.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ or2.f f358340d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f358341e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f358342f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f358343g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f358344h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f358345i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f358346m;

    public q(or2.f fVar, int i16, int i17, int i18, int i19, int i26, int i27) {
        this.f358340d = fVar;
        this.f358341e = i16;
        this.f358342f = i17;
        this.f358343g = i18;
        this.f358344h = i19;
        this.f358345i = i26;
        this.f358346m = i27;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FLTextureInfo fLTextureInfo = new FLTextureInfo(this.f358340d.f321495a, this.f358341e, this.f358342f, this.f358343g, false);
        VoIPFlutterApi voIPFlutterApi = b0.f358302e;
        if (voIPFlutterApi != null) {
            voIPFlutterApi.onTextureInfoChanged(fLTextureInfo, new p(this.f358340d, this.f358341e, this.f358342f, this.f358343g, this.f358344h, this.f358345i, this.f358346m, fLTextureInfo));
        }
    }
}
