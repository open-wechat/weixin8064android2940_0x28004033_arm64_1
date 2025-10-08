package fh4;

import com.tencent.mm.autogen.events.WearVoipControllerEvent;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class q extends b {
    @Override // fh4.b
    public List a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(11028);
        arrayList.add(11027);
        return arrayList;
    }

    @Override // fh4.b
    public byte[] b(int i16, byte[] bArr) {
        if (i16 == 11027) {
            WearVoipControllerEvent wearVoipControllerEvent = new WearVoipControllerEvent();
            wearVoipControllerEvent.f52325g.f213379a = 1;
            wearVoipControllerEvent.e();
            return null;
        }
        if (i16 != 11028) {
            return null;
        }
        WearVoipControllerEvent wearVoipControllerEvent2 = new WearVoipControllerEvent();
        wearVoipControllerEvent2.f52325g.f213379a = 2;
        wearVoipControllerEvent2.e();
        return null;
    }
}
