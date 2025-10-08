package fh4;

import android.content.Intent;
import com.tencent.mm.autogen.events.OmitAllFailNormalMsgEvent;
import com.tencent.mm.autogen.events.ResendAllFailNormalMsgEvent;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.List;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class f extends b {
    @Override // fh4.b
    public List a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(11013);
        arrayList.add(11014);
        arrayList.add(11015);
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // fh4.b
    public byte[] b(int i16, byte[] bArr) {
        switch (i16) {
            case 11013:
                new OmitAllFailNormalMsgEvent().e();
                return null;
            case 11014:
                ArrayList arrayListC2 = ((u1) ((i3) j1.s(i3.class))).Ka().c2();
                if (arrayListC2.size() == 1) {
                    String strV0 = ((i8) arrayListC2.get(0)).V0();
                    Intent intent = new Intent();
                    intent.putExtra("Main_User", strV0);
                    intent.putExtra("From_fail_notify", true);
                    intent.addFlags(67108864);
                    intent.addFlags(536870912);
                    oq4.l.u(a3.f181960a, "com.tencent.mm.ui.LauncherUI", intent, null);
                } else {
                    Intent intent2 = new Intent();
                    intent2.addFlags(67108864);
                    intent2.addFlags(536870912);
                    intent2.putExtra("From_fail_notify", true);
                    oq4.l.u(a3.f181960a, "com.tencent.mm.ui.LauncherUI", intent2, null);
                }
                return null;
            case 11015:
                new ResendAllFailNormalMsgEvent().e();
                return null;
            default:
                return null;
        }
    }
}
