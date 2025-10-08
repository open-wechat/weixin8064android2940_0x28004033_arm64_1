package xw3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import di5.p;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class j extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f427991d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(SnsInfo snsInfo, Continuation continuation) {
        super(2, continuation);
        this.f427991d = snsInfo;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig$setMediaIdToPredictAfterLoadThumb$1$1");
        j jVar = new j(this.f427991d, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig$setMediaIdToPredictAfterLoadThumb$1$1");
        return jVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig$setMediaIdToPredictAfterLoadThumb$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig$setMediaIdToPredictAfterLoadThumb$1$1");
        j jVar = (j) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        jVar.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig$setMediaIdToPredictAfterLoadThumb$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig$setMediaIdToPredictAfterLoadThumb$1$1");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig$setMediaIdToPredictAfterLoadThumb$1$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m mVar = m.f427995a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f427991d);
        m.c(mVar, arrayList, false, c.f427983h);
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig$setMediaIdToPredictAfterLoadThumb$1$1");
        return f0Var;
    }
}
