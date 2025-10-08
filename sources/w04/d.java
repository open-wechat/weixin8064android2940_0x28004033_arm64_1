package w04;

import ah0.v;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes4.dex */
public final class d extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f388263d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f388264e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a f388265f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e f388266g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(a aVar, e eVar, Continuation continuation) {
        super(2, continuation);
        this.f388265f = aVar;
        this.f388266g = eVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr$launchJob$1");
        d dVar = new d(this.f388265f, this.f388266g, continuation);
        dVar.f388264e = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr$launchJob$1");
        return dVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr$launchJob$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr$launchJob$1");
        Object objInvokeSuspend = ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr$launchJob$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr$launchJob$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        x0 x0Var;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr$launchJob$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f388263d;
        a aVar2 = this.f388265f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var2 = (x0) this.f388264e;
            m2.j("SnsPublish.SnsPublishLivePhotoWorkMgr", "launchJob >> thread name: " + Thread.currentThread().getName() + " mediaId: " + aVar2.b().f() + " mediaKey: " + aVar2.b().g(), null);
            this.f388264e = x0Var2;
            this.f388263d = 1;
            SnsMethodCalculate.markStartTimeMs("startWork", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoJob");
            Object objG = ((x04.c) aVar2.f388254a).g(aVar2.f388255b, this);
            SnsMethodCalculate.markEndTimeMs("startWork", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoJob");
            if (objG == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr$launchJob$1");
                return aVar;
            }
            x0Var = x0Var2;
            obj = objG;
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr$launchJob$1");
                throw illegalStateException;
            }
            x0Var = (x0) this.f388264e;
            ResultKt.throwOnFailure(obj);
        }
        v04.d dVar = (v04.d) obj;
        StringBuilder sb6 = new StringBuilder("job is finish >> id: ");
        dVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getMediaKey", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult");
        SnsMethodCalculate.markEndTimeMs("getMediaKey", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult");
        sb6.append(dVar.f377736a);
        sb6.append(" res: ");
        sb6.append(dVar.a());
        sb6.append(" errMsg: ");
        SnsMethodCalculate.markStartTimeMs("getErrorMsg", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult");
        SnsMethodCalculate.markEndTimeMs("getErrorMsg", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoDealResult");
        sb6.append(dVar.f377738c);
        m2.j("SnsPublish.SnsPublishLivePhotoWorkMgr", sb6.toString(), null);
        v.V(new c(x0Var, dVar, this.f388266g, aVar2));
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.livephoto.SnsPublishLivePhotoWorkMgr$launchJob$1");
        return f0Var;
    }
}
