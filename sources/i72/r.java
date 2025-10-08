package i72;

import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.av1;
import wq4.th1;
import zd2.d4;

/* loaded from: classes3.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f267911d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0 f267912e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xd2.p f267913f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(m82.h hVar, Continuation continuation, r0 r0Var, xd2.p pVar) {
        super(2, continuation);
        this.f267911d = hVar;
        this.f267912e = r0Var;
        this.f267913f = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f267911d, continuation, this.f267912e, this.f267913f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        r rVar = (r) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        rVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        Object obj2;
        Object objRemove;
        FinderContact finderContact;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("AnchorMicTRTCController", "accept pk response success sessionId: " + ((av1) ((m82.i) this.f267911d).f303345b).getString(1), null);
        List list = ((d4) this.f267912e.business(d4.class)).f443702q;
        kotlin.jvm.internal.o.f(list, "<get-newLinkMicUserList>(...)");
        ah0.v.H(list, new l(this.f267913f));
        zd2.p2 p2Var = (zd2.p2) this.f267912e.business(zd2.p2.class);
        xd2.p pVar = this.f267913f;
        if (pVar != null) {
            List list2 = p2Var.f443993w;
            kotlin.jvm.internal.o.d(list2);
            ah0.v.F(list2, new zd2.n2(pVar));
            list2.add(pVar);
        } else {
            p2Var.getClass();
        }
        com.tencent.mm.sdk.platformtools.m2.j("LiveLinkMicLogicSlice", "safeAddReportAnchorMicUserList , user = " + pVar, null);
        qa2.s sVar = qa2.s.f334078a;
        String str = this.f267913f.f422719a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("type", new Integer(2));
        sVar.e(1, str, jSONObject.toString());
        d4 d4Var = (d4) this.f267912e.business(d4.class);
        xd2.p pVar2 = this.f267913f;
        d4Var.getClass();
        if (pVar2 != null) {
            StringBuilder sb6 = new StringBuilder("safeAddAnchorCarryPkMicUser sdkUserId: ");
            sb6.append(pVar2.f422719a);
            sb6.append(" nickName: ");
            th1 th1Var = pVar2.f422736r;
            sb6.append((th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact.getNickname());
            sb6.append(" roomId: ");
            sb6.append(pVar2.f422727i);
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveLinkMicSlice", sb6.toString(), null);
            Map map = d4Var.f443710u;
            kotlin.jvm.internal.o.d(map);
            String str2 = pVar2.f422719a;
            synchronized (map) {
                obj2 = map.get(str2);
            }
            ArrayList arrayList = (ArrayList) obj2;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    d4Var.w4((xd2.p) it.next());
                }
            }
            Map map2 = d4Var.f443710u;
            kotlin.jvm.internal.o.d(map2);
            String str3 = pVar2.f422719a;
            synchronized (map2) {
                objRemove = map2.remove(str3);
            }
        }
        return oh5.f0.f319900a;
    }
}
