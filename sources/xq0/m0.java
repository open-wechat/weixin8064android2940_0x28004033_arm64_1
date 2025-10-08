package xq0;

import com.tencent.maas.camerafun.MJAuditCaptureSettings;
import com.tencent.maas.instamovie.MJRecordingSettings;
import com.tencent.maas.instamovie.base.asset.MJAssetInfo;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class m0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f426537d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f426538e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MJAssetInfo f426539f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f426540g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MJRecordingSettings f426541h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ MJAuditCaptureSettings f426542i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.l f426543m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(e1 e1Var, MJAssetInfo mJAssetInfo, String str, MJRecordingSettings mJRecordingSettings, MJAuditCaptureSettings mJAuditCaptureSettings, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f426538e = e1Var;
        this.f426539f = mJAssetInfo;
        this.f426540g = str;
        this.f426541h = mJRecordingSettings;
        this.f426542i = mJAuditCaptureSettings;
        this.f426543m = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m0(this.f426538e, this.f426539f, this.f426540g, this.f426541h, this.f426542i, this.f426543m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426537d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            e1 e1Var = this.f426538e;
            MJAssetInfo mJAssetInfo = this.f426539f;
            String str = this.f426540g;
            MJRecordingSettings mJRecordingSettings = this.f426541h;
            MJAuditCaptureSettings mJAuditCaptureSettings = this.f426542i;
            this.f426537d = 1;
            obj = e1.a(e1Var, mJAssetInfo, str, mJRecordingSettings, mJAuditCaptureSettings, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        this.f426538e.f(zBooleanValue ? d0.f426280f : d0.f426278d);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaterialImportHelper", "enterImportPreview: after beginUseAssetInput importPreviewState = " + this.f426538e.f426317b, null);
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        l0 l0Var = new l0(this.f426538e, this.f426541h, zBooleanValue, this.f426543m, null);
        this.f426537d = 2;
        if (kotlinx.coroutines.l.g(f3Var, l0Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
