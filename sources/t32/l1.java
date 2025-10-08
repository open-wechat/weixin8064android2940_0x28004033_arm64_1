package t32;

import android.content.res.Resources;
import android.graphics.Bitmap;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class l1 extends vh5.l implements di5.p {
    public final /* synthetic */ String A;
    public final /* synthetic */ int B;
    public final /* synthetic */ int C;
    public final /* synthetic */ boolean D;
    public final /* synthetic */ String E;
    public final /* synthetic */ String F;
    public final /* synthetic */ FinderJumpInfo G;
    public final /* synthetic */ int H;

    /* renamed from: d, reason: collision with root package name */
    public int f360457d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zk5.w f360458e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r1 f360459f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f360460g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f360461h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f360462i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f360463m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f360464n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f360465o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f360466p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f360467q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ String f360468r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ String f360469s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ boolean f360470t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ boolean f360471u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ long f360472v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ long f360473w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ int f360474x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ int f360475y;

    /* renamed from: z, reason: collision with root package name */
    public final /* synthetic */ int f360476z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(zk5.w wVar, r1 r1Var, String str, String str2, long j16, kotlin.jvm.internal.f0 f0Var, String str3, int i16, String str4, String str5, String str6, String str7, boolean z16, boolean z17, long j17, long j18, int i17, int i18, int i19, String str8, int i26, int i27, boolean z18, String str9, String str10, FinderJumpInfo finderJumpInfo, int i28, Continuation continuation) {
        super(2, continuation);
        this.f360458e = wVar;
        this.f360459f = r1Var;
        this.f360460g = str;
        this.f360461h = str2;
        this.f360462i = j16;
        this.f360463m = f0Var;
        this.f360464n = str3;
        this.f360465o = i16;
        this.f360466p = str4;
        this.f360467q = str5;
        this.f360468r = str6;
        this.f360469s = str7;
        this.f360470t = z16;
        this.f360471u = z17;
        this.f360472v = j17;
        this.f360473w = j18;
        this.f360474x = i17;
        this.f360475y = i18;
        this.f360476z = i19;
        this.A = str8;
        this.B = i26;
        this.C = i27;
        this.D = z18;
        this.E = str9;
        this.F = str10;
        this.G = finderJumpInfo;
        this.H = i28;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l1(this.f360458e, this.f360459f, this.f360460g, this.f360461h, this.f360462i, this.f360463m, this.f360464n, this.f360465o, this.f360466p, this.f360467q, this.f360468r, this.f360469s, this.f360470t, this.f360471u, this.f360472v, this.f360473w, this.f360474x, this.f360475y, this.f360476z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException, Resources.NotFoundException {
        Object objN;
        Bitmap bitmap;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f360457d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f360457d = 1;
            objN = this.f360458e.n(this);
            if (objN == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objN = obj;
        }
        Bitmap bitmap2 = (Bitmap) objN;
        kotlin.jvm.internal.f0 f0Var = this.f360463m;
        if (bitmap2 != null) {
            bitmap = bitmap2;
            this.f360459f.l(this.f360460g, this.f360461h, this.f360462i, f0Var.f292775d, this.f360464n, this.f360465o, this.f360466p, this.f360467q, this.f360468r, this.f360469s, bitmap, this.f360470t, this.f360471u, this.f360472v, this.f360473w, this.f360474x, this.f360475y, this.f360476z, this.A, this.B, this.C, this.D, this.E, this.F, this.G);
        } else {
            bitmap = bitmap2;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23669, this.f360466p, "return", new Long(System.currentTimeMillis()), "13", new Integer(this.H), new Integer(f0Var.f292775d));
        }
        m2.j("Finder.GlobalPushNewXmlConsumer", "loadLinkIcon resource :" + bitmap, null);
        return oh5.f0.f319900a;
    }
}
