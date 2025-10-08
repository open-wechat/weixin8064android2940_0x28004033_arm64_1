package cc2;

import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;

/* loaded from: classes.dex */
public final class f4 extends dc2.c {

    /* renamed from: h */
    public final String f22242h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22242h = "";
    }

    @Override // dc2.e
    public String g() {
        return this.f22242h;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x002c  */
    @Override // dc2.c, dc2.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean l() {
        /*
            r5 = this;
            boolean r0 = r5.k()
            r1 = 0
            if (r0 != 0) goto Lc
            r0 = 3
            int r2 = r5.f209954b
            if (r2 != r0) goto L3e
        Lc:
            zd2.q6 r0 = r5.t()
            boolean r0 = r0.d()
            cc2.p8 r2 = r5.f209953a
            java.lang.Class<y62.m> r3 = y62.m.class
            r4 = 1
            if (r0 == 0) goto L2c
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r0 = r2.e(r3)
            y62.m r0 = (y62.m) r0
            if (r0 == 0) goto L29
            boolean r0 = r0.f431225s
            if (r0 != r4) goto L29
            r0 = r4
            goto L2a
        L29:
            r0 = r1
        L2a:
            if (r0 != 0) goto L3d
        L2c:
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r0 = r2.e(r3)
            y62.m r0 = (y62.m) r0
            if (r0 == 0) goto L3a
            boolean r0 = r0.f431224r
            if (r0 != r4) goto L3a
            r0 = r4
            goto L3b
        L3a:
            r0 = r1
        L3b:
            if (r0 == 0) goto L3e
        L3d:
            r1 = r4
        L3e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cc2.f4.l():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0157  */
    @Override // dc2.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(cc2.p8 r12, com.tencent.mm.plugin.finder.view.w2 r13, java.lang.Integer r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 449
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cc2.f4.q(cc2.p8, com.tencent.mm.plugin.finder.view.w2, java.lang.Integer):void");
    }

    public final zd2.q6 t() {
        return (zd2.q6) ((kotlinx.coroutines.flow.g3) ((zd2.z0) this.f209953a.c(zd2.z0.class)).f444372s).getValue();
    }

    public final void u(int i16) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("element", 6);
        jSONObject.put("sub_element", t().d() ? 9 : 8);
        jSONObject.put("sub_type", i16);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.L6((qa) mVarC, yc2.i4.f434030x1, jSONObject.toString(), null, 4, null);
    }
}
