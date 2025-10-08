package w72;

import com.tencent.mm.R;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.i2;
import s72.v3;
import wq4.i42;
import wq4.v85;
import wq4.vn3;

/* loaded from: classes2.dex */
public final class q extends b {

    /* renamed from: b, reason: collision with root package name */
    public final String f389571b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f389571b = "LiveExpTwelveItem";
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // w72.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(android.view.View r47, kotlin.coroutines.Continuation r48) {
        /*
            Method dump skipped, instructions count: 1117
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w72.q.a(android.view.View, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // w72.b
    public int c() {
        return R.layout.dr7;
    }

    @Override // w72.b
    public int e() {
        i2 i2Var;
        i42 i42Var;
        v3 v3Var = (v3) this.f389527a.a(v3.class);
        return (v3Var == null || (i2Var = v3Var.f353422i) == null || (i42Var = (i42) ((g3) i2Var).getValue()) == null || ((v85) i42Var.getCustom(1)) == null) ? -1 : 3;
    }

    @Override // w72.b
    public String f() {
        i2 i2Var;
        i42 i42Var;
        v85 v85Var;
        String string;
        v3 v3Var = (v3) this.f389527a.a(v3.class);
        if (v3Var == null || (i2Var = v3Var.f353422i) == null || (i42Var = (i42) ((g3) i2Var).getValue()) == null) {
            return "";
        }
        if (((vn3) i42Var.getCustom(0)) != null) {
            vn3 vn3Var = (vn3) i42Var.getCustom(0);
            if (vn3Var == null || (string = vn3Var.getString(1)) == null) {
                return "";
            }
        } else if (((v85) i42Var.getCustom(1)) == null || (v85Var = (v85) i42Var.getCustom(1)) == null || (string = v85Var.getString(0)) == null) {
            return "";
        }
        return string;
    }

    @Override // w72.b
    public String g() {
        return this.f389571b;
    }
}
