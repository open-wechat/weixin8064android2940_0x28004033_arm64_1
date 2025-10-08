package cc2;

import org.json.JSONException;
import wq4.py1;
import y62.ta;

/* loaded from: classes.dex */
public final class e1 extends dc2.g {

    /* renamed from: h */
    public final String f22180h;

    /* renamed from: i */
    public final int f22181i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22180h = "anchorlive.bottom.tools.link";
        this.f22181i = helper.P;
    }

    @Override // dc2.e
    public String g() {
        return this.f22180h;
    }

    @Override // dc2.e
    public boolean l() {
        md2.j4 j4Var = md2.j4.f304079a;
        p8 p8Var = this.f209953a;
        boolean zD = j4Var.D(p8Var.f22517b);
        boolean z16 = this.f209954b == 0;
        if (!zD) {
            return false;
        }
        if (z16) {
            return true;
        }
        return !(((com.tencent.mm.plugin.finder.live.viewmodel.w4) p8Var.e(com.tencent.mm.plugin.finder.live.viewmodel.w4.class)) != null ? r0.P3(7) : false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0094  */
    @Override // dc2.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void s(cc2.p8 r19, tw4.g4 r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cc2.e1.s(cc2.p8, tw4.g4):void");
    }

    @Override // dc2.g
    public int u() {
        return this.f22181i;
    }

    @Override // dc2.g
    public void x(p8 p8Var) throws JSONException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        p8Var.j(aj0.b.B2, null);
        w62.c.b(w62.c.f389175a, p8Var.f22517b, 2, 0, null, 0, 28, null);
        xc2.e.b(xc2.e.f422337a, this.f22180h, false, false, 6, null);
        if (z()) {
            y62.da daVar = ta.f431769x;
            p8 p8Var2 = this.f209953a;
            tb2.e eVar = p8Var2.f22517b;
            ta taVar = (ta) p8Var2.e(ta.class);
            daVar.a(eVar, 2, 7, taVar != null ? taVar.f431776s : null, 15);
        }
    }

    public final boolean z() {
        ta taVar = (ta) this.f209953a.e(ta.class);
        return taVar != null && taVar.R3(py1.FINDER_LIVE_QUEST_COMM_TARGET_TYPE_CREATE_NOTICE_COUNT);
    }
}
