package x22;

import android.content.Intent;
import bv4.n0;
import by1.g;
import com.tencent.mm.plugin.finder.activity.topic.ui.FinderNewTopicUI;
import fx1.b;
import iw1.f0;
import java.util.Map;
import nz.r;
import ph5.c1;
import rz.m;
import ym5.l;

/* loaded from: classes2.dex */
public final class a implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ FinderNewTopicUI f419526a;

    public a(FinderNewTopicUI finderNewTopicUI) {
        this.f419526a = finderNewTopicUI;
    }

    @Override // tq1.a
    public final Map b(String str) {
        FinderNewTopicUI finderNewTopicUI = this.f419526a;
        String stringExtra = finderNewTopicUI.getIntent().getStringExtra("key_extra_info");
        if (l.e(stringExtra)) {
            stringExtra = m.f350841a;
        }
        oh5.l[] lVarArr = new oh5.l[5];
        String strYa = ((g) ((f0) n0.c(f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        lVarArr[0] = new oh5.l("behaviour_session_id", strYa);
        ((mz.m) ((r) n0.c(r.class))).getClass();
        String strC = b.c();
        if (strC == null) {
            strC = "";
        }
        lVarArr[1] = new oh5.l("finder_context_id", strC);
        ((mz.m) ((r) n0.c(r.class))).getClass();
        String strD = b.d();
        lVarArr[2] = new oh5.l("finder_tab_context_id", strD != null ? strD : "");
        lVarArr[3] = new oh5.l("extra_info", stringExtra);
        Intent intent = finderNewTopicUI.getIntent();
        lVarArr[4] = new oh5.l("enter_source_info", String.valueOf(intent != null ? intent.getStringExtra("key_enter_source_info") : null));
        return c1.j(lVarArr);
    }
}
