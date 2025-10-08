package p20;

import com.tencent.mm.modelsimple.j0;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.nh5;
import wq4.oh5;
import wq4.rz2;

@cv4.b
/* loaded from: classes6.dex */
public class u extends bv4.w implements q20.i, q20.j {
    public q20.k aa(String str, String str2, int i16, int i17, int i18, int i19, String str3, int i26, byte[] bArr) {
        j0 j0Var = new j0(str, i17);
        rz2 rz2Var = (rz2) j0Var.f67210e.f66620a.f66594a;
        rz2Var.f409403d = 2;
        oh5 oh5Var = new oh5();
        oh5Var.f406577d = str;
        oh5Var.f406578e = true;
        rz2Var.f409408i = oh5Var;
        rz2Var.f409411o = i16;
        rz2Var.f409412p = str2;
        rz2Var.f409415s = i17;
        rz2Var.f409419w = i18;
        rz2Var.f409420x = i19;
        rz2Var.f409421y = i26;
        oh5 oh5Var2 = new oh5();
        oh5Var2.f406577d = str3;
        oh5Var2.f406578e = true;
        rz2Var.f409405f = oh5Var2;
        nh5 nh5Var = new nh5();
        nh5Var.d(bArr);
        rz2Var.B = nh5Var;
        x8.l(bArr);
        return j0Var;
    }

    public q20.k da(String str, String str2, int i16, int i17, int i18, byte[] bArr) {
        return new j0(str, str2, i16, i17, i18, bArr);
    }
}
