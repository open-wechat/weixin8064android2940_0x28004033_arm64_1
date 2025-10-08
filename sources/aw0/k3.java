package aw0;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes7.dex */
public class k3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f9802d;

    /* renamed from: e */
    public final /* synthetic */ int f9803e;

    /* renamed from: f */
    public final /* synthetic */ int f9804f;

    /* renamed from: g */
    public final /* synthetic */ n3 f9805g;

    public k3(n3 n3Var, com.tencent.mm.modelbase.n1 n1Var, int i16, int i17) {
        this.f9805g = n3Var;
        this.f9802d = n1Var;
        this.f9803e = i16;
        this.f9804f = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        String str;
        n3.f9830y++;
        com.tencent.mm.modelbase.n1 n1Var = this.f9802d;
        int type = n1Var.getType();
        int i17 = this.f9803e;
        n3 n3Var = this.f9805g;
        if (type == 150) {
            n3Var.f9840p = false;
            p0 p0Var = (p0) n1Var;
            i16 = p0Var.f9875r;
            n3Var.f9845u = null;
            str = p0Var.f9866f;
        } else {
            if (n1Var.getType() != 149) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoService", "onSceneEnd Error SceneType:" + n1Var.getType(), null);
                n3.f9830y = n3.f9830y + (-1);
                return;
            }
            if (i17 == 4 && this.f9804f == 102) {
                if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_ignore_c2c_retry_upload_video_error, true)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoService", "upload video returns 102 code, waiting for the retried response", null);
                    n3.f9830y--;
                    return;
                }
            }
            if (n1Var instanceof u0) {
                u0 u0Var = (u0) n1Var;
                i16 = u0Var.f9995i;
                HashMap map = (HashMap) n3Var.f9839o;
                str = u0Var.f9992f;
                if (!map.containsKey(str)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoService", "call end duplicate, just return, file name = " + str, null);
                    return;
                }
            } else if (n1Var instanceof o1) {
                str = ((o1) n1Var).f9852f;
                i16 = 0;
            } else {
                i16 = 0;
                str = null;
            }
            n3Var.f9841q = false;
            n3Var.f9846v = null;
        }
        if (str != null && ((HashMap) n3Var.f9839o).get(str) != null) {
            Map map2 = n3Var.f9839o;
            ((eo.j) ((HashMap) map2).get(str)).a();
            ((HashMap) map2).remove(str);
        }
        n1Var.getType();
        Objects.toString(n1Var);
        if (i17 == 3 && i16 != 0) {
            n3Var.f9843s--;
        } else if (i17 != 0) {
            n3Var.f9843s = 0;
        }
        int i18 = n3Var.f9843s;
        boolean z16 = n3Var.f9840p;
        boolean z17 = n3Var.f9841q;
        if (i18 > 0) {
            n3.b(n3Var);
        } else if (!z17 && !z16) {
            n3Var.n();
        }
        n3.f9830y--;
    }

    public String toString() {
        return super.toString() + "|onSceneEnd";
    }
}
