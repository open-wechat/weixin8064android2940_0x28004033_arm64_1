package b64;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import java.text.SimpleDateFormat;
import r44.f0;
import s44.r1;
import v55.c1;
import v55.y;

/* loaded from: classes7.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f12808d = new a();

    public a() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = c1.f378898a.i(y.RepairerConfig_TextStatus_ForceUseNewClusterId_Int, 0);
        if (i16 > 0) {
            m2.j("MicroMsg.TextStatus.TextStatusClusterHelper", "isClusterOpen init true by force", null);
            return Integer.valueOf(i16);
        }
        SimpleDateFormat simpleDateFormat = r1.f351856a;
        if (!(((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_text_state_square_new_cluster_and, 1) == 1)) {
            m2.j("MicroMsg.TextStatus.TextStatusClusterHelper", "isClusterOpen init false by xswitch closed", null);
            return 0;
        }
        int iE = f0.f341985a.H().e();
        m2.j("MicroMsg.TextStatus.TextStatusClusterHelper", "isClusterValid init: %s", Integer.valueOf(iE));
        return Integer.valueOf(iE);
    }
}
