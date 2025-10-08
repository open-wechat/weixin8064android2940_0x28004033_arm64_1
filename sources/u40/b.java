package u40;

import com.tencent.mm.storage.i8;
import java.util.HashMap;
import ph5.c1;

/* loaded from: classes3.dex */
public final class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s f369751d;

    /* renamed from: e */
    public final /* synthetic */ i8 f369752e;

    /* renamed from: f */
    public final /* synthetic */ String f369753f;

    /* renamed from: g */
    public final /* synthetic */ int f369754g;

    public b(s sVar, i8 i8Var, String str, int i16) {
        this.f369751d = sVar;
        this.f369752e = i8Var;
        this.f369753f = str;
        this.f369754g = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s sVar = this.f369751d;
        i8 i8Var = this.f369752e;
        oh5.l lVarAa = s.aa(sVar, i8Var);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[4];
        lVarArr[0] = new oh5.l("image_quality_type", Integer.valueOf(((Boolean) lVarAa.f319908e).booleanValue() ? 1 : 2));
        lVarArr[1] = new oh5.l("view_type", Integer.valueOf(this.f369754g));
        lVarArr[2] = new oh5.l("origin_type", Integer.valueOf(s.da(sVar, i8Var)));
        lVarArr[3] = new oh5.l("is_origin_expired", Integer.valueOf(s.fa(sVar, i8Var) ? 1 : 0));
        HashMap mapH = c1.h(lVarArr);
        mapH.putAll(sVar.ma(i8Var));
        ((kq1.a) vVar).yc(this.f369753f, "view_exp", mapH, 32337);
    }
}
