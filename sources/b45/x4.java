package b45;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.RecordOperationEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.transmit.SendAppMessageWrapperUI;
import dl.hq;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import org.xml.sax.SAXException;
import wq4.s95;

/* loaded from: classes7.dex */
public class x4 implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ List f12463d;

    /* renamed from: e */
    public final /* synthetic */ SendAppMessageWrapperUI f12464e;

    public x4(SendAppMessageWrapperUI sendAppMessageWrapperUI, List list) {
        this.f12464e = sendAppMessageWrapperUI;
        this.f12463d = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws SAXException, IOException {
        String str = (String) obj;
        int i16 = SendAppMessageWrapperUI.C;
        SendAppMessageWrapperUI sendAppMessageWrapperUI = this.f12464e;
        sendAppMessageWrapperUI.getClass();
        boolean zK0 = x8.K0(str);
        List list = this.f12463d;
        if (zK0 || x8.L0(list)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendAppMessageWrapperUI", "dealRecord() called with: msgContent = [" + str + "], userName = [" + list + "]", null);
        } else {
            for (int i17 = 0; i17 < list.size(); i17++) {
                String str2 = (String) list.get(i17);
                if (x8.K0(str) || x8.K0(str2)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendAppMessageWrapperUI", "dealRecord() called with: msgContent = [" + str + "], userName = [" + str2 + "]", null);
                } else {
                    rn0.q qVarU = rn0.q.u(str);
                    if (qVarU != null) {
                        s95 s95VarA = oh3.g2.A(qVarU.f347428g0);
                        String str3 = (s95VarA == null || x8.K0(s95VarA.f409733d)) ? qVarU.f347423f : s95VarA.f409733d;
                        qVarU.f347415d = sendAppMessageWrapperUI.f197656f.field_appId;
                        qVarU.f347423f = sendAppMessageWrapperUI.getContext().getString(R.string.hfl, str3);
                        RecordOperationEvent recordOperationEvent = new RecordOperationEvent();
                        hq hqVar = recordOperationEvent.f52012g;
                        hqVar.f213060a = 4;
                        i8 i8Var = new i8();
                        i8Var.g1(rn0.q.t(qVarU, null, null));
                        hqVar.f213071l = i8Var;
                        hqVar.f213065f = str2;
                        hqVar.f213078s = true;
                        recordOperationEvent.e();
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SendAppMessageWrapperUI", "dealRecord fail msg content is null", null);
                    }
                }
            }
        }
        this.f12464e.Q6(2, null, null, "", 0, new LinkedList(list));
        return null;
    }
}
