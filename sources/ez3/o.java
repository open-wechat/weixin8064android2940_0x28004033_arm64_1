package ez3;

import com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC;
import com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveItem;
import com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveList;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveUnreadUIC f224713d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(ImproveUnreadUIC improveUnreadUIC, Continuation continuation) {
        super(2, continuation);
        this.f224713d = improveUnreadUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$restoreData$1");
        o oVar = new o(this.f224713d, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$restoreData$1");
        return oVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$restoreData$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$restoreData$1");
        o oVar = (o) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        oVar.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$restoreData$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$restoreData$1");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$restoreData$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        SnsMethodCalculate.markStartTimeMs("access$getMmkv$p", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        ImproveUnreadUIC improveUnreadUIC = this.f224713d;
        r4 r4Var = improveUnreadUIC.f159111e;
        SnsMethodCalculate.markEndTimeMs("access$getMmkv$p", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        SnsUnreadSaveList snsUnreadSaveList = (SnsUnreadSaveList) r4Var.q("Key-Unread-Sns-Id", SnsUnreadSaveList.class);
        if (snsUnreadSaveList != null) {
            SnsMethodCalculate.markStartTimeMs("getItems", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveList");
            SnsMethodCalculate.markEndTimeMs("getItems", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveList");
            ArrayList<SnsUnreadSaveItem> arrayList = snsUnreadSaveList.f159126d;
            if (arrayList != null) {
                for (SnsUnreadSaveItem snsUnreadSaveItem : arrayList) {
                    x xVarB3 = ImproveUnreadUIC.B3(improveUnreadUIC);
                    snsUnreadSaveItem.getClass();
                    SnsMethodCalculate.markStartTimeMs("getFeedId", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveItem");
                    SnsMethodCalculate.markEndTimeMs("getFeedId", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveItem");
                    SnsMethodCalculate.markStartTimeMs("getExpose", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveItem");
                    SnsMethodCalculate.markEndTimeMs("getExpose", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveItem");
                    boolean z16 = snsUnreadSaveItem.f159124e;
                    SnsMethodCalculate.markStartTimeMs("getIndicator", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveItem");
                    SnsMethodCalculate.markEndTimeMs("getIndicator", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnreadSaveItem");
                    xVarB3.put(snsUnreadSaveItem.f159123d, new s(z16, snsUnreadSaveItem.f159125f, null, 4, null));
                }
            }
        }
        if (!ImproveUnreadUIC.B3(improveUnreadUIC).isEmpty()) {
            Object objFirstKey = ImproveUnreadUIC.B3(improveUnreadUIC).firstKey();
            kotlin.jvm.internal.o.f(objFirstKey, "firstKey(...)");
            SnsMethodCalculate.markStartTimeMs("access$setRptPageInFeedId$p", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
            improveUnreadUIC.f159116m = (String) objFirstKey;
            SnsMethodCalculate.markEndTimeMs("access$setRptPageInFeedId$p", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC");
        }
        m2.j("MicroMsg.Improve.UnreadUIC", "unread restoreData:" + ImproveUnreadUIC.B3(improveUnreadUIC).size(), null);
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$restoreData$1");
        return f0Var;
    }
}
