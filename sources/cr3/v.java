package cr3;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.plugin.downloader.model.FileDownloadTaskInfo;
import com.tencent.mm.plugin.downloader.model.r0;
import com.tencent.mm.plugin.sns.ad.download.DownloadHelper;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.j3;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import gx.v1;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f205631d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f205632e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ DownloadHelper f205633f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f205634g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j3 f205635h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ mr3.g f205636i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f205637m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ pw3.c f205638n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(String str, DownloadHelper downloadHelper, int i16, j3 j3Var, mr3.g gVar, int i17, pw3.c cVar, Continuation continuation) {
        super(2, continuation);
        this.f205632e = str;
        this.f205633f = downloadHelper;
        this.f205634g = i16;
        this.f205635h = j3Var;
        this.f205636i = gVar;
        this.f205637m = i17;
        this.f205638n = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1$3");
        v vVar = new v(this.f205632e, this.f205633f, this.f205634g, this.f205635h, this.f205636i, this.f205637m, this.f205638n, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1$3");
        return vVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1$3");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1$3");
        Object objInvokeSuspend = ((v) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1$3");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1$3");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        f0 f0Var;
        Object objG;
        Object objG2;
        Object objG3;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1$3");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f205631d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((v1) ((hx.v1) n0.c(hx.v1.class))).getClass();
            r0 r0VarI = r0.i();
            String str = this.f205632e;
            FileDownloadTaskInfo fileDownloadTaskInfoQ = r0VarI.q(str);
            if (fileDownloadTaskInfoQ != null && fileDownloadTaskInfoQ.f91600d >= 0) {
                ConcurrentHashMap callbackIds = mx3.k.g().f307588g;
                kotlin.jvm.internal.o.f(callbackIds, "callbackIds");
                callbackIds.put(str, new Long(fileDownloadTaskInfoQ.f91600d));
            }
            kotlin.jvm.internal.f0 f0Var2 = new kotlin.jvm.internal.f0();
            if (fileDownloadTaskInfoQ != null) {
                if (fileDownloadTaskInfoQ.f91602f == 3 && !TextUtils.isEmpty(fileDownloadTaskInfoQ.f91603g) && w6.k(fileDownloadTaskInfoQ.f91603g)) {
                    f0Var2.f292775d = 3;
                } else {
                    int i17 = fileDownloadTaskInfoQ.f91602f;
                    if (i17 == 1) {
                        f0Var2.f292775d = 1;
                    } else if (i17 == 2) {
                        f0Var2.f292775d = 2;
                    }
                }
            }
            m2.j("DownloadHelper", "doExternalClick, cost time is " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
            int i18 = f0Var2.f292775d;
            DownloadHelper downloadHelper = this.f205633f;
            downloadHelper.getClass();
            SnsMethodCalculate.markStartTimeMs("setExternalClickDownloadStatus", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
            downloadHelper.f152901r = i18;
            SnsMethodCalculate.markEndTimeMs("setExternalClickDownloadStatus", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper");
            int i19 = f0Var2.f292775d;
            f0Var = f0.f319900a;
            int i26 = this.f205634g;
            if (i19 == 1) {
                mx3.k.g().v(DownloadHelper.e(downloadHelper).b(), DownloadHelper.d(downloadHelper), DownloadHelper.e(downloadHelper).f(), true, new l(DownloadHelper.e(downloadHelper).b(), DownloadHelper.e(downloadHelper).f(), true, 2, this.f205634g), this.f205635h);
                m.a(i26, 1);
            } else if (i19 != 2) {
                if (i19 == 3) {
                    mx3.k.g().j(a3.f181960a, this.f205632e, DownloadHelper.e(downloadHelper).f(), new l(DownloadHelper.e(downloadHelper).b(), DownloadHelper.e(downloadHelper).f(), false, 1, this.f205634g), DownloadHelper.e(downloadHelper).h());
                    o0 o0Var = p1.f293214a;
                    th5.l lVarPlus = kotlinx.coroutines.internal.b0.f293133a.plus(DownloadHelper.b(downloadHelper));
                    t tVar = new t(downloadHelper, null);
                    this.f205631d = 2;
                    objG2 = kotlinx.coroutines.l.g(lVarPlus, tVar, this);
                    if (objG2 == aVar) {
                        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1$3");
                        return aVar;
                    }
                    f0Var = (f0) objG2;
                } else if (kotlin.jvm.internal.o.b(DownloadHelper.e(downloadHelper).j(), Boolean.TRUE)) {
                    jr3.a aVarE = DownloadHelper.e(downloadHelper);
                    aVarE.getClass();
                    SnsMethodCalculate.markStartTimeMs("getUseGameDownloadWidget", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdDownloadParams");
                    Boolean bool = aVarE.f283232d;
                    SnsMethodCalculate.markEndTimeMs("getUseGameDownloadWidget", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdDownloadParams");
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                    mx3.k kVarG = mx3.k.g();
                    String strB = DownloadHelper.e(downloadHelper).b();
                    jr3.a aVarE2 = DownloadHelper.e(downloadHelper);
                    aVarE2.getClass();
                    SnsMethodCalculate.markStartTimeMs("getWxAppId", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdDownloadParams");
                    String str2 = aVarE2.f283231c;
                    SnsMethodCalculate.markEndTimeMs("getWxAppId", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdDownloadParams");
                    String strF = DownloadHelper.e(downloadHelper).f();
                    mr3.g gVar = this.f205636i;
                    kVarG.w(strB, str2, strF, gVar.c(), gVar.b(), gVar.a(), true, new l(DownloadHelper.e(downloadHelper).b(), DownloadHelper.e(downloadHelper).f(), true, 2, this.f205634g), DownloadHelper.d(downloadHelper), zBooleanValue, this.f205635h);
                    m.a(i26, 4);
                } else {
                    o0 o0Var2 = p1.f293214a;
                    th5.l lVarPlus2 = kotlinx.coroutines.internal.b0.f293133a.plus(DownloadHelper.b(downloadHelper));
                    u uVar = new u(this.f205638n, this.f205633f, f0Var2, this.f205637m, this.f205634g, null);
                    this.f205631d = 3;
                    objG3 = kotlinx.coroutines.l.g(lVarPlus2, uVar, this);
                    if (objG3 == aVar) {
                        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1$3");
                        return aVar;
                    }
                    f0Var = (f0) objG3;
                }
            } else if (kotlin.jvm.internal.o.b(DownloadHelper.e(downloadHelper).j(), Boolean.TRUE)) {
                mx3.k.g().v(DownloadHelper.e(downloadHelper).b(), DownloadHelper.d(downloadHelper), DownloadHelper.e(downloadHelper).f(), true, new l(DownloadHelper.e(downloadHelper).b(), DownloadHelper.e(downloadHelper).f(), true, 2, this.f205634g), this.f205635h);
                m.a(i26, 2);
            } else {
                int i27 = mx3.k.g().i(DownloadHelper.e(downloadHelper).b());
                m2.j("DownloadHelper", "paused and progress is " + i27, null);
                o0 o0Var3 = p1.f293214a;
                th5.l lVarPlus3 = kotlinx.coroutines.internal.b0.f293133a.plus(DownloadHelper.b(downloadHelper));
                s sVar = new s(this.f205633f, f0Var2, this.f205637m, i27, this.f205634g, null);
                this.f205631d = 1;
                objG = kotlinx.coroutines.l.g(lVarPlus3, sVar, this);
                if (objG == aVar) {
                    SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1$3");
                    return aVar;
                }
                f0Var = (f0) objG;
            }
        } else if (i16 == 1) {
            ResultKt.throwOnFailure(obj);
            objG = obj;
            f0Var = (f0) objG;
        } else if (i16 == 2) {
            ResultKt.throwOnFailure(obj);
            objG2 = obj;
            f0Var = (f0) objG2;
        } else {
            if (i16 != 3) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1$3");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            objG3 = obj;
            f0Var = (f0) objG3;
        }
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1$3");
        return f0Var;
    }
}
