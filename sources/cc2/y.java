package cc2;

import com.tencent.mm.R;
import java.util.Map;
import org.json.JSONObject;
import pp2.qa;

/* loaded from: classes.dex */
public final class y extends dc2.c {

    /* renamed from: h, reason: collision with root package name */
    public final String f22791h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22791h = k() ? "anchorlive.more.commentmanage.comment" : "startlive.more.commentmanage.comment";
    }

    @Override // dc2.e
    public String g() {
        return this.f22791h;
    }

    @Override // dc2.c, dc2.e
    public boolean l() {
        return (k() && md2.k4.f304092a.J1(this.f209953a.f22517b)) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    @Override // dc2.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(cc2.p8 r40, com.tencent.mm.plugin.finder.view.w2 r41, java.lang.Integer r42) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 596
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cc2.y.q(cc2.p8, com.tencent.mm.plugin.finder.view.w2, java.lang.Integer):void");
    }

    @Override // dc2.c
    public Integer r() {
        return Integer.valueOf(R.id.c7r);
    }

    public final void t(int i16, int i17, int i18) {
        if (k()) {
            Map mapD = ph5.b1.d(new oh5.l("status", String.valueOf(i18)));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("element", 13);
            jSONObject.put("type", i16);
            jSONObject.put("sub_element", 10);
            jSONObject.put("sub_type", i17);
            for (Map.Entry entry : mapD.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.L6((qa) mVarC, yc2.i4.f434030x1, jSONObject.toString(), null, 4, null);
            return;
        }
        Map mapD2 = ph5.b1.d(new oh5.l("status", String.valueOf(i18)));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("element", 5);
        jSONObject2.put("type", i16);
        jSONObject2.put("sub_element", 10);
        jSONObject2.put("sub_type", i17);
        for (Map.Entry entry2 : mapD2.entrySet()) {
            jSONObject2.put((String) entry2.getKey(), entry2.getValue());
        }
        bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        qa qaVar = (qa) mVarC2;
        yc2.a1 a1Var = yc2.a1.f433727e;
        qa.wf(qaVar, 37L, jSONObject2.toString(), null, 4, null);
    }
}
