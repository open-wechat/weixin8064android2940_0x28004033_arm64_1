package b90;

import com.tencent.mm.autogen.events.KindaNotifyEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.ji;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class i1 extends com.tencent.mm.sdk.event.n {
    public i1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ji jiVar;
        HashMap map;
        String str;
        KindaNotifyEvent kindaNotifyEvent = (KindaNotifyEvent) iEvent;
        if (kindaNotifyEvent == null || (jiVar = kindaNotifyEvent.f51806g) == null || (map = jiVar.f213281a) == null || map.get("url") == null || !(map.get("url") instanceof String) || (str = (String) map.get("url")) == null) {
            return false;
        }
        boolean zEqualsIgnoreCase = str.equalsIgnoreCase("floatPay");
        yo3.l lVar = yo3.l.INSTANCE;
        if (zEqualsIgnoreCase || str.equalsIgnoreCase("jointPay")) {
            ((rd5.t0) rd5.t0.f344539d).h(new a90.i(), "SIRWorker");
            lVar.b9(2);
            return false;
        }
        if (str.equalsIgnoreCase("offline")) {
            lVar.ub();
            return false;
        }
        if (str.equalsIgnoreCase("walletUseCase")) {
            lVar.b9(5);
            return false;
        }
        if (str.equalsIgnoreCase("faceCheckFrontUseCase")) {
            lVar.s3(540999729);
            return false;
        }
        if (str.equalsIgnoreCase("faceCheckResultUseCase")) {
            lVar.s3(540999730);
            return false;
        }
        if (str.equalsIgnoreCase("liteAppRealNameUseCase")) {
            lVar.s3(540999733);
            return false;
        }
        if (str.equalsIgnoreCase("addPayCard")) {
            lVar.s3(540999735);
            return false;
        }
        if (str.equalsIgnoreCase("unbindBankCardUseCase")) {
            lVar.s3(540999736);
            return false;
        }
        if (str.equalsIgnoreCase("changeRealnameUseCase")) {
            lVar.s3(540999737);
            return false;
        }
        if (str.equalsIgnoreCase("nfcPayOpenUseCase")) {
            lVar.s3(540999738);
            return false;
        }
        if (str.equalsIgnoreCase("modifyPwdUseCase")) {
            lVar.s3(540999739);
            return false;
        }
        if (!str.equalsIgnoreCase("resetPwdUseCase")) {
            return false;
        }
        lVar.s3(540999740);
        return false;
    }
}
