package mx1;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import wq4.wv2;

/* loaded from: classes14.dex */
public abstract class f {
    public static wv2 a() {
        byte[] bArrA = gx1.c.a("hell_mmkv_fbm__");
        if (bArrA != null && bArrA.length > 0) {
            wv2 wv2Var = new wv2();
            try {
                wv2Var.parseFrom(bArrA);
                return wv2Var;
            } catch (IOException e16) {
                m2.n("HABBYGE-MALI.FragmentFrontBackMonitor", e16, "FragmentFrontBack, _read, crash: %s", e16.getMessage());
            }
        }
        return null;
    }

    public static void b(wv2 wv2Var) {
        if (wv2Var == null) {
            return;
        }
        try {
            gx1.c.d("hell_mmkv_fbm__", wv2Var.toByteArray());
        } catch (IOException e16) {
            m2.n("HABBYGE-MALI.FragmentFrontBackMonitor", e16, "HellMsgQDao, _write, crash: %s", e16.getMessage());
        }
    }
}
