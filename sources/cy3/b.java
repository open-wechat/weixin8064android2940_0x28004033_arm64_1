package cy3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.n0;
import vh5.l;

/* loaded from: classes4.dex */
public final class b extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f206840d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f206841e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f206842f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str, ArrayList arrayList, int i16, Continuation continuation) {
        super(2, continuation);
        this.f206840d = str;
        this.f206841e = arrayList;
        this.f206842f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage$updateSnsStarInfo$2");
        b bVar = new b(this.f206840d, this.f206841e, this.f206842f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage$updateSnsStarInfo$2");
        return bVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage$updateSnsStarInfo$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage$updateSnsStarInfo$2");
        Object objInvokeSuspend = ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage$updateSnsStarInfo$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage$updateSnsStarInfo$2");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage$updateSnsStarInfo$2");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder("updateSnsStarInfo >> snsInfoSize: userName: ");
        String str = this.f206840d;
        sb6.append(str);
        sb6.append(", ");
        ArrayList arrayList = this.f206841e;
        sb6.append(arrayList.size());
        sb6.append(", ");
        int i16 = this.f206842f;
        sb6.append(i16);
        m2.j("MicroMsg.SnsStarSnsInfoStorage", sb6.toString(), null);
        boolean zIsEmpty = arrayList.isEmpty();
        f0 f0Var = f0.f319900a;
        if (zIsEmpty) {
            m2.s("MicroMsg.SnsStarSnsInfoStorage", "snsInfo is empty", null);
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage$updateSnsStarInfo$2");
            return f0Var;
        }
        int createTime = ((SnsInfo) n0.g0(arrayList)).getCreateTime();
        e eVar = e.f206849a;
        eVar.e(str, i16, createTime);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            eVar.o(eVar.l((SnsInfo) it.next()), str);
        }
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage$updateSnsStarInfo$2");
        return f0Var;
    }
}
