package sr2;

import com.tencent.pigeon.flutter_voip.FLTextureInfo;
import com.tencent.pigeon.flutter_voip.VoIPFlutterApi;

/* loaded from: classes12.dex */
public final class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rr2.a f358355d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f358356e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f358357f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f358358g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f358359h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f358360i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f358361m;

    public s(rr2.a aVar, int i16, int i17, int i18, int i19, int i26, int i27) {
        this.f358355d = aVar;
        this.f358356e = i16;
        this.f358357f = i17;
        this.f358358g = i18;
        this.f358359h = i19;
        this.f358360i = i26;
        this.f358361m = i27;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FLTextureInfo fLTextureInfo = new FLTextureInfo(this.f358355d.f348719a, this.f358356e, this.f358357f, this.f358358g, false);
        VoIPFlutterApi voIPFlutterApi = b0.f358302e;
        if (voIPFlutterApi != null) {
            voIPFlutterApi.onTextureInfoChanged(fLTextureInfo, new r(this.f358355d, this.f358356e, this.f358357f, this.f358358g, this.f358359h, this.f358360i, this.f358361m, fLTextureInfo));
        }
    }
}
