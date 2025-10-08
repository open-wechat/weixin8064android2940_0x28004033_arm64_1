package qm;

import bv4.n0;
import com.tencent.mm.storage.d3;
import kotlin.jvm.internal.o;
import lq1.v;
import nt0.w1;
import oh5.l;
import ph5.c1;

/* loaded from: classes7.dex */
public final class e {

    /* renamed from: a */
    public static final e f338061a = new e();

    public final void a(c cVar, d dVar, a aVar, String str, b bVar) {
        ((kq1.a) ((v) n0.c(v.class))).lc("chat_top", c1.j(new l("top_obj", Integer.valueOf(cVar.f338056d)), new l("top_result", Integer.valueOf(dVar.f338060d)), new l("chat_username", str), new l("chat_type", Integer.valueOf(aVar.f338047d)), new l("top_action_source", Integer.valueOf(bVar.f338051d))), 34574);
    }

    public final void b(String talker, d topResult, b topActionSource) {
        o.g(talker, "talker");
        o.g(topResult, "topResult");
        o.g(topActionSource, "topActionSource");
        String strS = w1.s();
        if (d3.K3(talker)) {
            a(c.f338054g, topResult, a.f338044e, talker, topActionSource);
            return;
        }
        if (o.b(strS, talker)) {
            a(c.f338053f, topResult, a.f338044e, talker, topActionSource);
        } else if (d3.E4(talker)) {
            a(c.f338052e, topResult, a.f338045f, talker, topActionSource);
        } else {
            a(c.f338052e, topResult, a.f338044e, talker, topActionSource);
        }
    }
}
