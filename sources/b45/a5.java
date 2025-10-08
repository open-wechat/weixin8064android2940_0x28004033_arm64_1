package b45;

import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.ui.transmit.SendAppMessageWrapperUI;
import java.util.List;

/* loaded from: classes7.dex */
public class a5 implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ List f11968d;

    /* renamed from: e */
    public final /* synthetic */ SendAppMessageWrapperUI f11969e;

    public a5(SendAppMessageWrapperUI sendAppMessageWrapperUI, List list) {
        this.f11969e = sendAppMessageWrapperUI;
        this.f11968d = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int i16 = SendAppMessageWrapperUI.C;
        this.f11969e.Y6(this.f11968d, (WXMediaMessage) obj);
        return null;
    }
}
