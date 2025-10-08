package sr2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.flutter_voip.FLTextureInfo;
import kotlin.Result;
import oh5.f0;

/* loaded from: classes12.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ or2.f f358332d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f358333e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f358334f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f358335g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f358336h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f358337i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f358338m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ FLTextureInfo f358339n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(or2.f fVar, int i16, int i17, int i18, int i19, int i26, int i27, FLTextureInfo fLTextureInfo) {
        super(1);
        this.f358332d = fVar;
        this.f358333e = i16;
        this.f358334f = i17;
        this.f358335g = i18;
        this.f358336h = i19;
        this.f358337i = i26;
        this.f358338m = i27;
        this.f358339n = fLTextureInfo;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object value = ((Result) obj).getValue();
        boolean zB = kotlin.jvm.internal.o.b(Result.m317isFailureimpl(value) ? null : value, Boolean.TRUE);
        int i16 = this.f358335g;
        int i17 = this.f358337i;
        int i18 = this.f358336h;
        or2.f fVar = this.f358332d;
        if (zB) {
            fVar.f321498d = this.f358333e;
            fVar.f321499e = this.f358334f;
            fVar.f321500f = i16;
        } else {
            fVar.f321498d = i18;
            fVar.f321499e = i17;
            fVar.f321500f = this.f358338m;
        }
        StringBuilder sb6 = new StringBuilder("callback onTextureInfoChanged textureId:");
        FLTextureInfo fLTextureInfo = this.f358339n;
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
