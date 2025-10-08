package sl1;

import bv4.n0;
import com.tencent.mm.autogen.events.BypCommonBizAIMediaGenerateCompleteEvent;
import com.tencent.mm.autogen.events.BypCommonBizEcsBrandServiceNotifyEvent;
import com.tencent.mm.autogen.events.BypCommonBizEcsWeShopNotifyEvent;
import com.tencent.mm.autogen.events.BypCommonBizFinderCheckPreFetchNotifyEvent;
import com.tencent.mm.autogen.events.BypCommonBizMMECCardHolderEntranceNotifyEvent;
import com.tencent.mm.autogen.events.BypCommonBizMMECRedDotNotifyEvent;
import com.tencent.mm.autogen.events.BypCommonBizMMTypingTicketNotifyEvent;
import com.tencent.mm.autogen.events.BypCommonBizWebSearchRedDotEvent;
import com.tencent.mm.autogen.events.BypNotifyActionEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.k1;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import oh5.f0;
import ph5.z;
import wq4.dc5;

/* loaded from: classes8.dex */
public final class a extends com.tencent.mm.sdk.event.n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        Object objM311constructorimpl;
        HashSet hashSet;
        BypNotifyActionEvent event = (BypNotifyActionEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        k1 k1Var = event.f51366g;
        f0 f0Var = null;
        if (k1Var.f213372a != 11) {
            m2.j("MicroMsg.BypCommonBizEventListener", "skipped an event that is not of a BypNotifyActionEvent.", null);
            return false;
        }
        m2.j("MicroMsg.BypCommonBizEventListener", "Received a BypNotifyActionEvent.", null);
        try {
            Result.Companion companion = Result.INSTANCE;
            dc5 dc5Var = new dc5();
            dc5Var.parseFrom(k1Var.f213373b);
            long j16 = dc5Var.f397273d;
            if (j16 > 0) {
                hashSet = new HashSet();
                int i16 = 0;
                while (true) {
                    long j17 = 1 << i16;
                    if (j17 > j16) {
                        break;
                    }
                    if ((j17 & j16) > 0) {
                        hashSet.add(Integer.valueOf(i16));
                    }
                    i16++;
                }
            } else {
                hashSet = null;
            }
            com.tencent.mm.protobuf.g gVar = dc5Var.f397274e;
            byte[] bArr = gVar != null ? gVar.f181696a : null;
            StringBuilder sb6 = new StringBuilder();
            sb6.append("onDispatch BYPCommonEvent, bizTypeSet: ");
            sb6.append(hashSet);
            sb6.append(", dataBytes: ");
            sb6.append(bArr != null ? z.q0(bArr) : null);
            m2.j("MicroMsg.BypCommonBizEventListener", sb6.toString(), null);
            if (hashSet != null) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    List list = ul1.g.f373982a;
                    if (((Map) ((oh5.n) ul1.g.f373983b).getValue()).containsKey(Integer.valueOf(iIntValue))) {
                        ((tl1.s) ((ol1.w) n0.c(ol1.w.class))).da(bArr, iIntValue, 3);
                    } else if (iIntValue != 0) {
                        if (iIntValue == 1) {
                            BypCommonBizWebSearchRedDotEvent bypCommonBizWebSearchRedDotEvent = new BypCommonBizWebSearchRedDotEvent();
                            bypCommonBizWebSearchRedDotEvent.f51365g.f213214a = bArr;
                            bypCommonBizWebSearchRedDotEvent.e();
                        } else if (iIntValue == 2) {
                            BypCommonBizAIMediaGenerateCompleteEvent bypCommonBizAIMediaGenerateCompleteEvent = new BypCommonBizAIMediaGenerateCompleteEvent();
                            bypCommonBizAIMediaGenerateCompleteEvent.f51363g.f212978a = true;
                            bypCommonBizAIMediaGenerateCompleteEvent.e();
                        } else if (iIntValue == 3) {
                            BypCommonBizAIMediaGenerateCompleteEvent bypCommonBizAIMediaGenerateCompleteEvent2 = new BypCommonBizAIMediaGenerateCompleteEvent();
                            bypCommonBizAIMediaGenerateCompleteEvent2.f51363g.f212978a = false;
                            bypCommonBizAIMediaGenerateCompleteEvent2.e();
                        } else if (iIntValue == 4) {
                            new BypCommonBizMMECCardHolderEntranceNotifyEvent().e();
                        } else if (iIntValue == 5) {
                            BypCommonBizMMECRedDotNotifyEvent bypCommonBizMMECRedDotNotifyEvent = new BypCommonBizMMECRedDotNotifyEvent();
                            bypCommonBizMMECRedDotNotifyEvent.f51364g.f213114a = dc5Var.f397274e.f181696a;
                            bypCommonBizMMECRedDotNotifyEvent.e();
                        } else if (iIntValue == 7) {
                            new BypCommonBizMMTypingTicketNotifyEvent().e();
                        } else if (iIntValue == 18) {
                            new BypCommonBizEcsBrandServiceNotifyEvent().e();
                        } else if (iIntValue == 9) {
                            new BypCommonBizFinderCheckPreFetchNotifyEvent().e();
                        } else if (iIntValue != 10) {
                            m2.s("MicroMsg.BypCommonBizEventListener", "onDispatch BYPCommonEvent, unsupported bizType: " + iIntValue, null);
                        } else {
                            new BypCommonBizEcsWeShopNotifyEvent().e();
                        }
                    }
                }
                f0Var = f0.f319900a;
            }
            objM311constructorimpl = Result.m311constructorimpl(f0Var);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            m2.n("MicroMsg.BypCommonBizEventListener", thM314exceptionOrNullimpl, "", new Object[0]);
        }
        return true;
    }
}
