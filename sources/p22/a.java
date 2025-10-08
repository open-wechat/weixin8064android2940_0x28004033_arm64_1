package p22;

import bv4.n0;
import com.tencent.mm.plugin.finder.storage.c40;
import com.tencent.mm.plugin.finder.storage.d40;
import dz0.w6;
import oh5.f0;
import oh5.n;
import wq4.kr4;
import wq4.kw5;
import wq4.ng2;

/* loaded from: classes2.dex */
public final class a implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f323748a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.a f323749b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f323750c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kw5 f323751d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f323752e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f323753f;

    public a(di5.l lVar, di5.a aVar, String str, kw5 kw5Var, int i16, int i17) {
        this.f323748a = lVar;
        this.f323749b = aVar;
        this.f323750c = str;
        this.f323751d = kw5Var;
        this.f323752e = i16;
        this.f323753f = i17;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            ng2 ng2Var = (ng2) fVar.f66523d;
            c40 c40Var = new c40();
            String str = this.f323750c;
            c40Var.field_poiId = str;
            kw5 kw5Var = this.f323751d;
            c40Var.field_categoryTips = kw5Var.getString(17);
            c40Var.field_businessHour = kw5Var.getString(18);
            c40Var.field_phoneNumber = kw5Var.getString(19);
            c40Var.field_priceTips = String.valueOf(kw5Var.getFloat(20));
            c40Var.field_fromType = String.valueOf(kw5Var.getInteger(10));
            c40Var.field_latitude = kw5Var.getFloat(1);
            c40Var.field_longitude = kw5Var.getFloat(0);
            String string = ng2Var.getString(3);
            if (string == null || string.length() == 0) {
                string = kw5Var.getString(4);
            }
            c40Var.field_address = string;
            c40Var.field_basicInfoResponse = ng2Var;
            ((d40) ((n) ((w6) n0.c(w6.class)).f217492z).getValue()).x0(c40Var);
            kr4 kr4Var = new kr4();
            kr4Var.set(0, str);
            String string2 = ng2Var.getString(1);
            if (string2 == null || string2.length() == 0) {
                string2 = kw5Var.getString(3);
            }
            kr4Var.set(4, string2);
            String string3 = ng2Var.getString(3);
            if (string3 == null || string3.length() == 0) {
                string3 = kw5Var.getString(4);
            }
            kr4Var.set(6, string3);
            kr4Var.set(5, ng2Var.getList(2));
            kr4Var.set(2, Long.valueOf(this.f323752e));
            kr4Var.set(3, Long.valueOf(this.f323753f));
            kr4Var.set(11, Float.valueOf(kw5Var.getFloat(1)));
            kr4Var.set(12, Float.valueOf(kw5Var.getFloat(0)));
            this.f323748a.invoke(kr4Var);
        } else {
            this.f323749b.invoke();
        }
        return f0.f319900a;
    }
}
