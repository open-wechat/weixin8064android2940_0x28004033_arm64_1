package os0;

import com.tencent.maas.model.MJTemplateInfo;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import ls0.l7;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class h1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f321893d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f321894e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(MaasSdkUIC maasSdkUIC, List list, Continuation continuation) {
        super(2, continuation);
        this.f321893d = maasSdkUIC;
        this.f321894e = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h1(this.f321893d, this.f321894e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        h1 h1Var = (h1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        h1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        pf.n nVarF;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        l7 l7Var = this.f321893d.f65677d;
        if (l7Var != null && (nVarF = l7Var.f()) != null) {
            ms0.j jVar = ms0.j.f306493a;
            List<MJTemplateInfo> list = this.f321894e;
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            for (MJTemplateInfo mJTemplateInfo : list) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("tid", mJTemplateInfo.getTemplateID());
                if (nVarF.getFixedTemplateIdsList().contains(mJTemplateInfo.getTemplateID())) {
                    jSONObject.put("src", 1);
                } else {
                    jSONObject.put("src", 2);
                }
                arrayList.add(jSONObject);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Maas.MaasReport25621", "markRecommendListJson: size=" + arrayList.size(), null);
            ArrayList arrayList2 = (ArrayList) ms0.j.f306499g;
            arrayList2.addAll(ms0.j.f306498f);
            arrayList2.addAll(arrayList);
        }
        return oh5.f0.f319900a;
    }
}
