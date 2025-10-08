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
public final class d extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f206846d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f206847e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f206848f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String str, ArrayList arrayList, int i16, Continuation continuation) {
        super(2, continuation);
        this.f206846d = str;
        this.f206847e = arrayList;
        this.f206848f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage$updateSnsStarInfoLp$2");
        d dVar = new d(this.f206846d, this.f206847e, this.f206848f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage$updateSnsStarInfoLp$2");
        return dVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage$updateSnsStarInfoLp$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage$updateSnsStarInfoLp$2");
        Object objInvokeSuspend = ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage$updateSnsStarInfoLp$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage$updateSnsStarInfoLp$2");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage$updateSnsStarInfoLp$2");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder("updateSnsStarInfoLp >> ");
        String str = this.f206846d;
        sb6.append(str);
        sb6.append(", snsInfoListSize: ");
        ArrayList arrayList = this.f206847e;
        sb6.append(arrayList.size());
        sb6.append(", ");
        int i16 = this.f206848f;
        sb6.append(i16);
        m2.j("MicroMsg.SnsStarSnsInfoStorage", sb6.toString(), null);
        boolean zIsEmpty = arrayList.isEmpty();
        f0 f0Var = f0.f319900a;
        if (zIsEmpty) {
            m2.j("MicroMsg.SnsStarSnsInfoStorage", "LpSize is 0", null);
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage$updateSnsStarInfoLp$2");
            return f0Var;
        }
        int createTime = ((SnsInfo) n0.g0(arrayList)).getCreateTime();
        e eVar = e.f206849a;
        eVar.e(str, i16, createTime);
        eVar.d(str, createTime);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            eVar.o(eVar.l((SnsInfo) it.next()), str);
        }
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage$updateSnsStarInfoLp$2");
        return f0Var;
    }
}
