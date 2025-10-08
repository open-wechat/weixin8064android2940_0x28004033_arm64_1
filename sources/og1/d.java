package og1;

import com.tencent.mm.jniinterface.AesEcb;
import com.tencent.mm.modelbase.v0;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import hg1.i;
import qg1.i0;
import qg1.j0;

/* loaded from: classes9.dex */
public class d extends i {
    public static int D;
    public final String A;
    public final int B;
    public final byte[] C;

    /* renamed from: u, reason: collision with root package name */
    public final i0 f319467u;

    /* renamed from: v, reason: collision with root package name */
    public final j0 f319468v;

    /* renamed from: w, reason: collision with root package name */
    public final v0 f319469w;

    /* renamed from: x, reason: collision with root package name */
    public final String f319470x;

    /* renamed from: y, reason: collision with root package name */
    public int f319471y;

    /* renamed from: z, reason: collision with root package name */
    public int f319472z;

    public d(String str, String str2, int i16, int i17, v0 v0Var, byte[] bArr) {
        i0 i0Var = new i0();
        this.f319467u = i0Var;
        this.f319468v = new j0();
        this.f319469w = null;
        this.f319471y = 0;
        this.f319472z = 0;
        if (i16 == 1) {
            this.A = str + "backupItem/" + kg1.a.c(str2);
        } else {
            this.A = str + "backupMeida/" + kg1.a.c(str2);
        }
        this.f319470x = str2;
        i0Var.f336780d = str2;
        i0Var.f336781e = i16;
        this.B = i17;
        m2.j("MicroMsg.BakSceneRestoreData", "BakSceneRestoreData init, %s, type:%d, totalLen:%d", str2, Integer.valueOf(i16), Integer.valueOf(i17));
        this.f319469w = v0Var;
        this.C = bArr;
    }

    @Override // hg1.i
    public boolean P() {
        m2.j("MicroMsg.BakSceneRestoreData", "doSecne", null);
        i0 i0Var = this.f319467u;
        int i16 = i0Var.f336781e;
        int i17 = this.B;
        if (i16 == 2) {
            i17 = (int) (((long) (i17 - this.f319472z)) <= 524288 ? i17 - r1 : 524288L);
        }
        int i18 = this.f319472z;
        this.f319471y = i18;
        int i19 = i17 + i18;
        this.f319472z = i19;
        i0Var.f336782f = i18;
        i0Var.f336783g = i19;
        i0Var.f336784h = D;
        return super.P();
    }

    @Override // hg1.i
    public f R() {
        return this.f319467u;
    }

    @Override // hg1.i
    public f S() {
        return this.f319468v;
    }

    @Override // hg1.i
    public void U(int i16) {
        j0 j0Var = this.f319468v;
        m2.j("MicroMsg.BakSceneRestoreData", "onSceneEnd id:%s, type:%d, s:%d, e:%d, status:%d", j0Var.f336787d, Integer.valueOf(j0Var.f336788e), Integer.valueOf(j0Var.f336789f), Integer.valueOf(j0Var.f336790g), Integer.valueOf(j0Var.f336791h));
        int i17 = j0Var.f336791h;
        if (i17 != 0 && i17 != 10) {
            N(4, i17, "error");
            return;
        }
        int i18 = j0Var.f336789f;
        int i19 = this.f319471y;
        if (i18 != i19 || j0Var.f336790g != this.f319472z) {
            m2.e("MicroMsg.BakSceneRestoreData", "err local:%d, %d;   server:%d,%d", Integer.valueOf(i19), Integer.valueOf(this.f319472z), Integer.valueOf(j0Var.f336789f), Integer.valueOf(j0Var.f336790g));
            N(3, -1, "error");
            return;
        }
        v0 v0Var = this.f319469w;
        i0 i0Var = this.f319467u;
        long j16 = i0Var.f336783g - i0Var.f336782f;
        int i26 = this.B;
        v0Var.S(j16, i26, this);
        byte[] bArrAesCryptEcb = j0Var.f336793m.f181696a;
        byte[] bArr = this.C;
        if (bArr != null) {
            bArrAesCryptEcb = AesEcb.aesCryptEcb(bArrAesCryptEcb, bArr, false, this.f319472z == i26);
        }
        StringBuilder sb6 = new StringBuilder();
        String str = this.A;
        sb6.append(str);
        String str2 = this.f319470x;
        sb6.append(str2);
        r6 r6Var = new r6(sb6.toString());
        long jZ = r6Var.m() ? r6Var.z() : 0L;
        w6.a(str + str2, bArrAesCryptEcb);
        r6 r6Var2 = new r6(str + str2);
        if (jZ == (r6Var2.m() ? r6Var2.z() : 0L)) {
            m2.e("MicroMsg.BakSceneRestoreData", "append failed and try again:%s", str + str2);
            w6.a(str + str2, bArrAesCryptEcb);
        }
        m2.j("MicroMsg.BakSceneRestoreData", "onSceneEnd appendbuf len:%d", Integer.valueOf(bArrAesCryptEcb.length));
        if (this.f319472z != i26) {
            P();
        } else {
            m2.j("MicroMsg.BakSceneRestoreData", "recover cmoplete:%s  %d", str2, Integer.valueOf(i26));
            N(0, 0, oa.b.SUCCESS);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 7;
    }
}
