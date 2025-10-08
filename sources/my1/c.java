package my1;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import wq4.kd;
import wq4.oh5;
import wq4.t73;

/* loaded from: classes4.dex */
public final class c {
    public c(i iVar) {
    }

    public final void a(t73 t73Var) {
        try {
            if (t73Var.BaseResponse == null) {
                kd kdVar = new kd();
                t73Var.BaseResponse = kdVar;
                kdVar.f403044d = 0;
                kdVar.f403045e = new oh5();
                oh5 oh5Var = t73Var.BaseResponse.f403045e;
                if (oh5Var != null) {
                    oh5Var.c("");
                }
            }
            byte[] byteArray = t73Var.toByteArray();
            o.f(byteArray, "toByteArray(...)");
            gx1.c.d("hell_resp_mkv_key", byteArray);
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.HellResponseDao", e16, "HellResponseDao, write: " + e16.getMessage(), new Object[0]);
        }
    }
}
