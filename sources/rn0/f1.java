package rn0;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class f1 extends l0 {
    public f1() {
        this.f347364q = new q0();
    }

    public void b(Bundle bundle) {
        try {
            if (((vg0.c) rg0.j1.p().a()).a()) {
                int i16 = this.f347364q.f347516o;
                if (i16 == 5 || i16 == 8) {
                    LinkedList linkedList = this.f347365r;
                    if (linkedList.size() == 0) {
                        linkedList.add(au.a.b(vj.c.b(this.f347364q.f347513i, 4, true)));
                    }
                }
            }
            bundle.putByteArray("biz_mp_msg_info", toByteArray());
            bundle.putString("rawUrl", this.f347364q.f347509e);
        } catch (IOException e16) {
            m2.e("MicroMsg.MPMsgInfo", "writeToIntent %s", e16.getMessage());
        }
    }
}
