package b45;

import com.tencent.mm.ui.transmit.SendAppMessageWrapperUI;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class y4 implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ List f12477d;

    /* renamed from: e */
    public final /* synthetic */ SendAppMessageWrapperUI f12478e;

    public y4(SendAppMessageWrapperUI sendAppMessageWrapperUI, List list) {
        this.f12478e = sendAppMessageWrapperUI;
        this.f12477d = list;
    }

    @Override // di5.a
    public Object invoke() {
        SendAppMessageWrapperUI sendAppMessageWrapperUI = this.f12478e;
        LinkedList linkedList = new LinkedList(this.f12477d);
        int i16 = SendAppMessageWrapperUI.C;
        sendAppMessageWrapperUI.Q6(2, null, null, "", 0, linkedList);
        return null;
    }
}
