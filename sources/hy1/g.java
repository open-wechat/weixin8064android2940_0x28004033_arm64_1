package hy1;

import android.util.Pair;
import com.tencent.mm.sdk.platformtools.m2;
import cy1.k;
import cy1.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import wq4.ks4;
import wq4.sm3;
import wq4.wo5;

/* loaded from: classes14.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public final Map f265615a;

    /* renamed from: b, reason: collision with root package name */
    public final ie0.d f265616b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f265617c;

    /* renamed from: d, reason: collision with root package name */
    public String f265618d;

    /* renamed from: e, reason: collision with root package name */
    public int f265619e;

    public g() {
        HashMap map = new HashMap();
        this.f265615a = map;
        this.f265616b = new f(this, null);
        this.f265617c = false;
        this.f265618d = null;
        this.f265619e = 0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Pair.create("finish", "()V"));
        arrayList.add(Pair.create("dealContentView", "(Landroid/view/View;)V"));
        arrayList.add(Pair.create("onKeyDown", "(ILandroid/view/KeyEvent;)Z"));
        map.put("com/tencent/mm/plugin/voip/ui/VideoActivity", arrayList);
    }

    public final void a(long j16) {
        m2.j("HABBYGE-MALI.VoipFloatSession", "onVoipSessionExit", null);
        ks4 ks4VarE = cy1.c.e();
        if (ks4VarE == null) {
            m2.e("HABBYGE-MALI.VoipFloatSession", "_exitVoipSession, \u4e0d\u662f\u5408\u6cd5session !!!", null);
        } else {
            m2.j("HABBYGE-MALI.VoipFloatSession", "_exitVoipSession, curSession: %s", ks4VarE.f403407d);
            ay1.c.g().t(ks4VarE, j16);
        }
        wo5 wo5VarA = k.a();
        if (wo5VarA != null && wo5VarA.f413586h) {
            ks4 ks4Var = wo5VarA.f413582d;
            String strB = com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.b(ks4Var.f403407d);
            if (strB == null) {
                return;
            }
            ks4 ks4VarC = cy1.c.c(ks4Var, strB + "_" + j16, j16);
            sm3 sm3VarB = fx1.b.b(ks4Var.f403407d);
            if (sm3VarB != null) {
                m2.j("HABBYGE-MALI.VoipFloatSession", "restoreLastSesssion, curPage: %s, %s", sm3VarB.f410011d, sm3VarB.f410014g);
                dy1.b.b(ks4VarC, sm3VarB.f410011d, sm3VarB.f410019o, j16);
            }
            String strB2 = m.b();
            if (strB2 == null) {
                strB2 = "";
            }
            ks4VarC.f403422v = strB2;
            cy1.c.a(ks4VarC);
            ay1.c.g().v(ks4VarC);
        }
    }
}
