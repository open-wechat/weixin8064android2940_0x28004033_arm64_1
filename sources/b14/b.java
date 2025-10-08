package b14;

import android.content.Context;
import br.q;
import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONException;
import vh5.l;
import vj.u7;
import yo.s0;
import yo.t0;

/* loaded from: classes3.dex */
public final class b extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f11092d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vq.b f11093e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ vq.b f11094f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f11095g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f11096h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f11097i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f11098m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f11099n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Context f11100o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f11101p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f11102q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f11103r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f11104s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(vq.b bVar, vq.b bVar2, String str, String str2, String str3, long j16, long j17, Context context, String str4, int i16, int i17, int i18, Continuation continuation) {
        super(2, continuation);
        this.f11093e = bVar;
        this.f11094f = bVar2;
        this.f11095g = str;
        this.f11096h = str2;
        this.f11097i = str3;
        this.f11098m = j16;
        this.f11099n = j17;
        this.f11100o = context;
        this.f11101p = str4;
        this.f11102q = i16;
        this.f11103r = i17;
        this.f11104s = i18;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.util.livephoto.export.SnsLivePhotoExportHelper$exportLivePhoto$1");
        b bVar = new b(this.f11093e, this.f11094f, this.f11095g, this.f11096h, this.f11097i, this.f11098m, this.f11099n, this.f11100o, this.f11101p, this.f11102q, this.f11103r, this.f11104s, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.util.livephoto.export.SnsLivePhotoExportHelper$exportLivePhoto$1");
        return bVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.util.livephoto.export.SnsLivePhotoExportHelper$exportLivePhoto$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.util.livephoto.export.SnsLivePhotoExportHelper$exportLivePhoto$1");
        Object objInvokeSuspend = ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.util.livephoto.export.SnsLivePhotoExportHelper$exportLivePhoto$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.util.livephoto.export.SnsLivePhotoExportHelper$exportLivePhoto$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        Object objA;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.util.livephoto.export.SnsLivePhotoExportHelper$exportLivePhoto$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f11092d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            u7 u7Var = (u7) n0.c(u7.class);
            vq.b bVar = this.f11093e;
            bVar.b(this.f11094f);
            String str = this.f11095g;
            String str2 = this.f11096h;
            String exportPath = this.f11097i;
            o.f(exportPath, "$exportPath");
            t0 t0Var = new t0(str, str2, exportPath, this.f11098m, null, 16, null);
            this.f11092d = 1;
            ((q) u7Var).getClass();
            objA = oo.b.f321161a.a(bVar, t0Var, this);
            if (objA == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.util.livephoto.export.SnsLivePhotoExportHelper$exportLivePhoto$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.util.livephoto.export.SnsLivePhotoExportHelper$exportLivePhoto$1");
                    throw illegalStateException;
                }
                ResultKt.throwOnFailure(obj);
                f0 f0Var = f0.f319900a;
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.util.livephoto.export.SnsLivePhotoExportHelper$exportLivePhoto$1");
                return f0Var;
            }
            ResultKt.throwOnFailure(obj);
            objA = obj;
        }
        s0 s0Var = (s0) objA;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f11099n;
        m2.j("MicroMsg.SnsLivePhotoExportHelper", "cost " + jCurrentTimeMillis + ", result: " + s0Var.f438063a + " code:" + s0Var.f438064b, null);
        o0 o0Var = p1.f293214a;
        f3 f3Var = b0.f293133a;
        a aVar2 = new a(s0Var, this.f11100o, this.f11097i, this.f11101p, this.f11102q, this.f11103r, this.f11104s, jCurrentTimeMillis, null);
        this.f11092d = 2;
        if (kotlinx.coroutines.l.g(f3Var, aVar2, this) == aVar) {
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.util.livephoto.export.SnsLivePhotoExportHelper$exportLivePhoto$1");
            return aVar;
        }
        f0 f0Var2 = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.util.livephoto.export.SnsLivePhotoExportHelper$exportLivePhoto$1");
        return f0Var2;
    }
}
