package t42;

import android.util.ArrayMap;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.Map;
import wq4.al2;

/* loaded from: classes2.dex */
public final class m3 implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ long f361087a;

    /* renamed from: b */
    public final /* synthetic */ o3 f361088b;

    /* renamed from: c */
    public final /* synthetic */ y42.l0 f361089c;

    /* renamed from: d */
    public final /* synthetic */ Object f361090d;

    /* renamed from: e */
    public final /* synthetic */ al2 f361091e;

    public m3(long j16, o3 o3Var, y42.l0 l0Var, Object obj, al2 al2Var) {
        this.f361087a = j16;
        this.f361088b = o3Var;
        this.f361089c = l0Var;
        this.f361090d = obj;
        this.f361091e = al2Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[8];
        lVarArr[0] = new oh5.l("feed_id", ah0.v.t(this.f361087a));
        ArrayMap arrayMap = this.f361088b.B;
        y42.l0 l0Var = this.f361089c;
        lVarArr[1] = new oh5.l("getredbuttontype", Integer.valueOf(kotlin.jvm.internal.o.b(arrayMap.get(l0Var.f429607a.getJump_page_id()), Boolean.TRUE) ? 2 : 1));
        lVarArr[2] = new oh5.l("feed_report_extra_data", this.f361090d);
        al2 al2Var = this.f361091e;
        lVarArr[3] = new oh5.l("finder_tab_context_id", al2Var != null ? al2Var.getString(2) : null);
        lVarArr[4] = new oh5.l("finder_context_id", al2Var != null ? al2Var.getString(1) : null);
        lVarArr[5] = new oh5.l("comment_scene", al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : null);
        String report_info = l0Var.f429607a.getReport_info();
        if (report_info == null) {
            report_info = "";
        }
        lVarArr[6] = new oh5.l("component_report_info", report_info);
        BaseFinderFeed baseFinderFeed = l0Var.f429616f;
        lVarArr[7] = new oh5.l("session_buffer", baseFinderFeed != null ? baseFinderFeed.c0() : "");
        return ph5.c1.j(lVarArr);
    }
}
