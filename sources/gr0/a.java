package gr0;

import bv4.n0;
import js0.m7;
import js0.o7;
import kotlin.jvm.internal.o;
import oh5.l;
import ph5.b1;
import ph5.c1;
import zj0.l0;
import zj0.m0;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f255478a = new a();

    public final void a(boolean z16, String templateID, boolean z17) {
        o.g(templateID, "templateID");
        m0 m0Var = (m0) n0.c(m0.class);
        if (z16) {
            if (z17) {
                return;
            }
            o.d(m0Var);
            m0.h2(m0Var, b1.d(new l("is_template_downloaded", "1")), "mjpublisher_sc_switch_template", null, 4, null);
            m0.h2(m0Var, b1.d(new l("is_template_downloaded", "1")), "mjpublisher_first_load_template", null, 4, null);
            return;
        }
        l0 l0Var = (l0) n0.c(l0.class);
        o7 o7Var = (o7) m0Var;
        o7Var.fa("mjpublisher_sc_download_template", templateID);
        l[] lVarArr = new l[3];
        lVarArr[0] = new l("mj_publisher_session_id", ((m7) l0Var).sa());
        lVarArr[1] = new l("template_id", templateID);
        lVarArr[2] = new l("is_preload", z17 ? "1" : "0");
        o7Var.aa(c1.j(lVarArr), "mjpublisher_sc_download_template", templateID);
        m0.h2(o7Var, b1.d(new l("is_template_downloaded", "0")), "mjpublisher_sc_switch_template", null, 4, null);
        m0.h2(o7Var, b1.d(new l("is_template_downloaded", "0")), "mjpublisher_first_load_template", null, 4, null);
    }
}
