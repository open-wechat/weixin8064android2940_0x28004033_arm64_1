package xs0;

import com.tencent.mm.mj_template.sns.compose.widget.b7;
import j1.d5;
import java.util.ArrayList;
import java.util.TreeMap;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class n2 implements b7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v2 f427421a;

    public n2(v2 v2Var) {
        this.f427421a = v2Var;
    }

    @Override // com.tencent.mm.mj_template.sns.compose.widget.b7
    public void a(int i16, String templateId) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
    }

    @Override // com.tencent.mm.mj_template.sns.compose.widget.b7
    public void b(kk3.o0 launchType) {
        kotlin.jvm.internal.o.g(launchType, "launchType");
        yi3.f.f437074a.c(this.f427421a.getContext(), launchType);
    }

    @Override // com.tencent.mm.mj_template.sns.compose.widget.a7
    public void c(String templateId, int i16) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        lp1.f fVar = lp1.g.f299044a;
        jp1.u uVar = jp1.u.f281697e;
        fVar.j("SnsTemplate", "egviewcnt", 1, uVar);
        fVar.n("SnsTemplate", "egdetail", "egids", templateId, uVar, "#");
        if (kotlin.jvm.internal.o.b(templateId, "@@miaojian@@")) {
            ms0.j jVar = ms0.j.f306493a;
            ms0.j.f306494b.f56125l = 1;
            b(kk3.o0.f290964f);
        } else {
            ms0.j jVar2 = ms0.j.f306493a;
            ArrayList arrayList = (ArrayList) ms0.j.f306496d;
            if (arrayList.contains(templateId)) {
                return;
            }
            arrayList.add(templateId);
        }
    }

    @Override // com.tencent.mm.mj_template.sns.compose.widget.a7
    public void d(String templateId) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        ms0.j jVar = ms0.j.f306493a;
        ms0.j.f306504l = new ms0.h(templateId, false, null, null, 14, null);
    }

    @Override // com.tencent.mm.mj_template.sns.compose.widget.b7
    public void e(int i16, String templateId) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        if (kotlin.jvm.internal.o.b(templateId, "@@@miaojian@@@")) {
            ms0.j jVar = ms0.j.f306493a;
            ms0.j.f306494b.f56125l = 1;
            b(kk3.o0.f290965g);
        } else {
            TreeMap treeMap = ms0.j.f306497e;
            if (treeMap.containsKey(Integer.valueOf(i16))) {
                return;
            }
            treeMap.put(Integer.valueOf(i16), templateId);
        }
    }

    @Override // com.tencent.mm.mj_template.sns.compose.widget.a7
    public void f(String templateId, int i16) throws JSONException {
        d5 d5Var;
        d5 d5Var2;
        kotlin.jvm.internal.o.g(templateId, "templateId");
        lp1.f fVar = lp1.g.f299044a;
        jp1.u uVar = jp1.u.f281697e;
        fVar.j("SnsTemplate", "egpreviewcnt", 1, uVar);
        long jCurrentTimeMillis = System.currentTimeMillis();
        v2 v2Var = this.f427421a;
        lp1.f.o(fVar, "SnsTemplate", "editdetail", "egpreviewtime", Long.valueOf(jCurrentTimeMillis - v2Var.f427486J), uVar, false, null, null, 224, null);
        es0.b1 b1Var = v2Var.f427301m;
        lp1.f.o(fVar, "SnsTemplate", "editdetail", "musicStatus", Integer.valueOf(((b1Var == null || (d5Var2 = b1Var.f223353d) == null || !((Boolean) d5Var2.getValue()).booleanValue()) ? 0 : 1) ^ 1), null, false, null, null, 240, null);
        es0.b1 b1Var2 = v2Var.f427301m;
        lp1.f.o(fVar, "SnsTemplate", "editdetail", "oriMusicStatus", Integer.valueOf(1 ^ ((b1Var2 == null || (d5Var = b1Var2.f223354e) == null || !((Boolean) d5Var.getValue()).booleanValue()) ? 0 : 1)), null, false, null, null, 240, null);
        lp1.f.o(fVar, "SnsTemplate", "editdetail", "td", Integer.valueOf(v2Var.I), null, true, "egtd", null, 144, null);
        lp1.f.o(fVar, "SnsTemplate", "editdetail", "maasSessionKey", ms0.a.f306465a, null, false, null, null, 240, null);
        lp1.f.o(fVar, "SnsTemplate", "editdetail", "egid", templateId, null, false, null, null, 240, null);
        lp1.f.o(fVar, "SnsTemplate", "editdetail", "eglocation", Integer.valueOf(i16), null, false, null, null, 240, null);
        lp1.f.o(fVar, "SnsTemplate", "editdetail", "musicSearchFlag", 0, null, false, null, null, 240, null);
        lp1.f.o(fVar, "SnsTemplate", "editdetail", "musiccnt", 0, uVar, false, null, null, 224, null);
        ms0.j jVar = ms0.j.f306493a;
        jVar.a(templateId, "");
        jVar.b(templateId, "");
    }
}
