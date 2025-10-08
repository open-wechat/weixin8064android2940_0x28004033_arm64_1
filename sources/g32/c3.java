package g32;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.rq0;
import wq4.wo2;

/* loaded from: classes2.dex */
public final class c3 extends qp2.o {

    /* renamed from: t, reason: collision with root package name */
    public final JSONObject f235390t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ d3 f235391u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x05c5 A[LOOP:3: B:167:0x05bf->B:169:0x05c5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0603 A[LOOP:4: B:171:0x05fd->B:173:0x0603, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x063c  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x064f  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x065c  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x06fd  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0752 A[LOOP:7: B:205:0x074c->B:207:0x0752, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0775  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x07ec  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x082a  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x085b  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x091f  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0923  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0949  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0a37  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0a44  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0b1e  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0b29  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0b32  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0b40  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0b62  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0b6a  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0b79  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0b7c  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0bd6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public c3(g32.d3 r34, wq4.al2 r35) {
        /*
            Method dump skipped, instructions count: 3078
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g32.c3.<init>(g32.d3, wq4.al2):void");
    }

    @Override // qp2.o
    public List A(com.tencent.mm.protobuf.f fVar) {
        wo2 resp = (wo2) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        LinkedList<FinderObject> list = resp.getList(1);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        for (FinderObject finderObject : list) {
            o30 o30Var = FinderItem.Companion;
            kotlin.jvm.internal.o.d(finderObject);
            arrayList.add(o30Var.a(finderObject, 0));
        }
        return arrayList;
    }

    @Override // qp2.o
    public long B() {
        rq0 rq0Var = (rq0) this.f235391u.A.getCustom(4);
        if (rq0Var != null) {
            return rq0Var.getLong(5);
        }
        return 0L;
    }

    @Override // qp2.j, sp2.j
    public JSONObject C() {
        return this.f235390t;
    }

    @Override // qp2.j
    public boolean w() {
        return true;
    }

    @Override // qp2.j, sp2.j
    public sp2.f x() {
        return sp2.f.f357892f;
    }

    @Override // qp2.j, sp2.j
    public JSONObject y() throws JSONException {
        String string;
        JSONObject jSONObject = new JSONObject();
        d3 d3Var = this.f235391u;
        jSONObject.put("tabType", d3Var.f235402d);
        jSONObject.put("pullType", d3Var.f235403e);
        al2 al2Var = this.f338750n;
        jSONObject.put("enterScene", (al2Var == null || (string = al2Var.getString(1)) == null) ? "" : wk5.n0.m0(string, "-", string));
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03e2  */
    @Override // qp2.o, qp2.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void z(int r43, int r44, java.lang.String r45, com.tencent.mm.protobuf.f r46, com.tencent.mm.modelbase.n1 r47) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1063
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g32.c3.z(int, int, java.lang.String, com.tencent.mm.protobuf.f, com.tencent.mm.modelbase.n1):void");
    }
}
