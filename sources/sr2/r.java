package sr2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.flutter_voip.FLTextureInfo;
import kotlin.Result;
import oh5.f0;

/* loaded from: classes12.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rr2.a f358347d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f358348e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f358349f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f358350g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f358351h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f358352i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f358353m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ FLTextureInfo f358354n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(rr2.a aVar, int i16, int i17, int i18, int i19, int i26, int i27, FLTextureInfo fLTextureInfo) {
        super(1);
        this.f358347d = aVar;
        this.f358348e = i16;
        this.f358349f = i17;
        this.f358350g = i18;
        this.f358351h = i19;
        this.f358352i = i26;
        this.f358353m = i27;
        this.f358354n = fLTextureInfo;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object value = ((Result) obj).getValue();
        boolean zB = kotlin.jvm.internal.o.b(Result.m317isFailureimpl(value) ? null : value, Boolean.TRUE);
        int i16 = this.f358350g;
        int i17 = this.f358352i;
        int i18 = this.f358351h;
        rr2.a aVar = this.f358347d;
        if (zB) {
            aVar.f348722d = this.f358348e;
            aVar.f348723e = this.f358349f;
            aVar.f348724f = i16;
        } else {
            aVar.f348722d = i18;
            aVar.f348723e = i17;
            aVar.f348724f = this.f358353m;
        }
        StringBuilder sb6 = new StringBuilder("callback onTextureInfoChanged textureId:");
        FLTextureInfo fLTextureInfo = this.f358354n;
        sb6.append(fLTextureInfo.getTextureId());
        sb6.append(", width:");
        sb6.append(fLTextureInfo.getWidth());
        sb6.append(", height:");
        sb6.append(fLTextureInfo.getHeight());
        sb6.append(", orientation:");
        sb6.append(i16);
        sb6.append(", oldWidth:");
        sb6.append(i18);
        sb6.append(", oldHeight:");
        sb6.append(i17);
        sb6.append(", ret:");
        sb6.append((Object) Result.m319toStringimpl(value));
        m2.j("MicroMsg.FlutterVoipService", sb6.toString(), null);
        return f0.f319900a;
    }
}
