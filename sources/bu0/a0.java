package bu0;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;

/* loaded from: classes6.dex */
public class a0 extends gl.g1 {

    /* renamed from: x */
    public static final ht4.e0 f17781x = gl.g1.initAutoDBInfo(a0.class);

    public a0() {
    }

    public static boolean y0(i8 i8Var) {
        a0 a0VarG0;
        if (i8Var != null && !x8.K0(i8Var.V0())) {
            if (i8Var.T1() == 2) {
                return true;
            }
            if (!x8.K0(i8Var.U1()) && z.l(i8Var.V0()) && (a0VarG0 = x2.Na().G0(i8Var.U1())) != null && a0VarG0.field_kfType == 2) {
                return true;
            }
        }
        return false;
    }

    @Override // gl.g1, ht4.f0
    public ht4.e0 getDBInfo() {
        return f17781x;
    }

    public a0(String str, String str2, String str3, String str4, int i16, long j16) {
        this.field_openId = str;
        this.field_brandUsername = str2;
        this.field_headImgUrl = str3;
        this.field_nickname = str4;
        this.field_kfType = i16;
        this.field_updateTime = j16;
    }
}
