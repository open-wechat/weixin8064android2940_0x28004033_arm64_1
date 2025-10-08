package ez3;

import com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC;
import com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveItem;
import com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveList;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveUnreadUIC f224711d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(ImproveUnreadUIC improveUnreadUIC, Continuation continuation) {
        super(2, continuation);
        this.f224711d = improveUnreadUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$onStop$1");
        m mVar = new m(this.f224711d, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$onStop$1");
        return mVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$onStop$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$onStop$1");
        m mVar = (m) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        mVar.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$onStop$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$onStop$1");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        String str;
        String str2;
        Iterator it;
        long j16;
        String str3 = "invokeSuspend";
        String str4 = "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$onStop$1";
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$onStop$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        SnsMethodCalculate.markStartTimeMs("access$saveUnreadInfo", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        ImproveUnreadUIC improveUnreadUIC = this.f224711d;
        improveUnreadUIC.getClass();
        SnsMethodCalculate.markStartTimeMs("saveUnreadInfo", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        m2.j("MicroMsg.Improve.UnreadUIC", "saveUnreadInfo", null);
        SnsUnreadSaveList snsUnreadSaveList = new SnsUnreadSaveList(new ArrayList());
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        r rVarE3 = improveUnreadUIC.E3();
        rVarE3.getClass();
        SnsMethodCalculate.markStartTimeMs("getJumpMaxInterval", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
        SnsMethodCalculate.markEndTimeMs("getJumpMaxInterval", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig");
        long j17 = jCurrentTimeMillis - rVarE3.f224718b;
        Iterator it5 = improveUnreadUIC.f159113g.entrySet().iterator();
        while (true) {
            boolean zHasNext = it5.hasNext();
            arrayList = snsUnreadSaveList.f159126d;
            if (!zHasNext) {
                str = str3;
                str2 = str4;
                break;
            }
            Map.Entry entry = (Map.Entry) it5.next();
            String str5 = (String) entry.getKey();
            s sVar = (s) entry.getValue();
            nz3.p pVarC = sVar.c();
            if (pVarC != null) {
                it = it5;
                int createTime = pVarC.getCreateTime();
                str = str3;
                str2 = str4;
                j16 = createTime;
            } else {
                str = str3;
                str2 = str4;
                it = it5;
                j16 = 1 + j17;
            }
            if (j16 < j17) {
                break;
            }
            m2.j("MicroMsg.Improve.UnreadUIC", "add valid feed:" + str5 + " indicator:" + sVar.b(), null);
            SnsMethodCalculate.markStartTimeMs("getItems", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveList");
            SnsMethodCalculate.markEndTimeMs("getItems", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveList");
            arrayList.add(new SnsUnreadSaveItem(str5, sVar.a(), sVar.b()));
            str3 = str;
            it5 = it;
            str4 = str2;
        }
        StringBuilder sb6 = new StringBuilder("feedMap size:");
        SnsMethodCalculate.markStartTimeMs("getItems", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveList");
        SnsMethodCalculate.markEndTimeMs("getItems", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveList");
        sb6.append(arrayList.size());
        m2.j("MicroMsg.Improve.UnreadUIC", sb6.toString(), null);
        improveUnreadUIC.f159111e.z("Key-Unread-Sns-Id", snsUnreadSaveList);
        SnsMethodCalculate.markEndTimeMs("saveUnreadInfo", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        SnsMethodCalculate.markEndTimeMs("access$saveUnreadInfo", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs(str, str2);
        return f0Var;
    }
}
