package cd3;

import android.hardware.display.DisplayManager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import wq4.xk4;
import wq4.yk4;

/* loaded from: classes8.dex */
public enum l0 {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f23091d = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    public DisplayManager f23092e = null;

    l0() {
    }

    public xk4 h() {
        try {
            byte[] bArrJ = r4.H("normsg_sri").j("sris");
            if (bArrJ != null && bArrJ.length != 0) {
                yk4 yk4Var = new yk4();
                yk4Var.parseFrom(bArrJ);
                Collections.sort(yk4Var.f415298d, new l0$$a());
                return (xk4) yk4Var.f415298d.get(0);
            }
            return null;
        } catch (Throwable th6) {
            m2.e("MicroMsg.SRD", "get sri error:" + th6, null);
            return null;
        }
    }

    public final void i() {
        r4 r4VarH = r4.H("normsg_sri");
        ConcurrentHashMap concurrentHashMap = this.f23091d;
        if (concurrentHashMap.isEmpty()) {
            r4VarH.R("sris");
            return;
        }
        try {
            yk4 yk4Var = new yk4();
            yk4Var.f415298d = new LinkedList(concurrentHashMap.values());
            if (r4VarH.D("sris", yk4Var.toByteArray())) {
                return;
            }
            m2.e("MicroMsg.SRD", "encode sri failed", null);
        } catch (IOException e16) {
            m2.e("MicroMsg.SRD", "update mmkv error: " + e16, null);
        }
    }
}
