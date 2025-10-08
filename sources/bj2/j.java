package bj2;

import java.util.HashMap;
import oh5.f0;
import wq4.a94;
import wq4.al2;
import wq4.d94;
import wq4.v84;

/* loaded from: classes2.dex */
public final class j implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f16505a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f16506b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f16507c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f16508d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f16509e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ al2 f16510f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f16511g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f16512h;

    public j(k kVar, long j16, String str, int i16, boolean z16, al2 al2Var, h hVar, int i17) {
        this.f16505a = kVar;
        this.f16506b = j16;
        this.f16507c = str;
        this.f16508d = i16;
        this.f16509e = z16;
        this.f16510f = al2Var;
        this.f16511g = hVar;
        this.f16512h = i17;
    }

    @Override // a65.a
    public Object call(Object obj) {
        String string;
        d94 d94Var;
        d94 d94Var2;
        d94 d94Var3;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        f0 f0Var = f0.f319900a;
        if (i16 == 0 && fVar.f66521b == 0) {
            v84 v84Var = (v84) ((a94) fVar.f66523d).getCustom(1);
            long j16 = 0;
            if (((v84Var == null || (d94Var3 = (d94) v84Var.getCustom(18)) == null) ? 0L : d94Var3.getLong(0)) != 0) {
                v84 v84Var2 = (v84) ((a94) fVar.f66523d).getCustom(1);
                if (v84Var2 != null && (d94Var2 = (d94) v84Var2.getCustom(18)) != null) {
                    j16 = d94Var2.getLong(0);
                }
                long j17 = j16;
                v84 v84Var3 = (v84) ((a94) fVar.f66523d).getCustom(1);
                if (v84Var3 == null || (d94Var = (d94) v84Var3.getCustom(18)) == null || (string = d94Var.getString(1)) == null) {
                    string = "";
                }
                this.f16505a.E3(j17, string, this.f16506b, this.f16507c, this.f16508d, this.f16509e, this.f16510f, this.f16511g, this.f16512h);
                return f0Var;
            }
        }
        int i17 = this.f16508d;
        int i18 = this.f16512h;
        k kVar = this.f16505a;
        String strB3 = kVar.B3(this.f16506b, i17, i18);
        HashMap map = kVar.f16513e;
        if (map.containsKey(strB3)) {
            map.remove(strB3);
        }
        if (this.f16511g != null) {
            return f0Var;
        }
        return null;
    }
}
