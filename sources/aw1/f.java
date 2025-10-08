package aw1;

import com.tencent.mm.plugin.exdevice.model.d0;
import com.tencent.mm.plugin.exdevice.model.l3;
import com.tencent.mm.plugin.exdevice.model.o3;
import com.tencent.mm.sdk.platformtools.m2;
import yv1.h1;
import yv1.n0;
import yv1.w;

/* loaded from: classes10.dex */
public class f extends o3 {

    /* renamed from: d, reason: collision with root package name */
    public final mv1.f f10056d;

    /* renamed from: e, reason: collision with root package name */
    public final int f10057e;

    public f(int i16, long j16, int i17, int i18, byte[] bArr) {
        this.f10056d = new mv1.f(j16, i17, i18, bArr);
        this.f10057e = i16;
    }

    @Override // com.tencent.mm.plugin.exdevice.model.o3
    public boolean a(n0 n0Var, d dVar) {
        w wVarA = h1.a();
        mv1.f fVar = this.f10056d;
        if (!wVarA.g(fVar.f307296a)) {
            m2.e("MicroMsg.exdevice.MMInitTaskExcuter", "This device send other cmd before do auth, device id = %d", Long.valueOf(fVar.f307296a));
            this.f10056d.e(-2, "", new byte[0], new byte[0], 0, 0);
            boolean zB = new a(fVar, dVar).b(n0Var);
            m2.j("MicroMsg.exdevice.MMInitTaskExcuter", "init start task : %b", Boolean.valueOf(zB));
            return zB;
        }
        int i16 = this.f10057e;
        if (-5 == i16 || -3 == i16 || -4 == i16) {
            m2.e("MicroMsg.exdevice.MMInitTaskExcuter", "Error Code = %d, reply errorcode to device and close channel", Integer.valueOf(i16));
            this.f10056d.e(-1, "", new byte[0], new byte[0], 0, 0);
            boolean zB2 = new a(fVar, dVar).b(n0Var);
            m2.j("MicroMsg.exdevice.MMInitTaskExcuter", "init start task : %b", Boolean.valueOf(zB2));
            return zB2;
        }
        sv1.f fVar2 = (sv1.f) fVar.f307300e;
        if (fVar2 == null) {
            m2.e("MicroMsg.exdevice.MMInitTaskExcuter", "Init Request parse failed, Tell device before stop this task", null);
            this.f10056d.e(-4, "", new byte[0], new byte[0], 0, 0);
            boolean zB3 = new a(fVar, dVar).b(n0Var);
            m2.j("MicroMsg.exdevice.MMInitTaskExcuter", "init start task : %b", Boolean.valueOf(zB3));
            return zB3;
        }
        com.tencent.mm.protobuf.g gVar = fVar2.f359325f;
        byte[] bArrG = gVar != null ? gVar.g() : null;
        com.tencent.mm.protobuf.g gVar2 = fVar2.f359324e;
        byte[] bArrG2 = gVar2 != null ? gVar2.g() : null;
        l3.fa().getClass();
        int i17 = d0.f93319g;
        if (i17 != 1 && i17 != 2) {
            m2.e("MicroMsg.exdevice.MMInitTaskExcuter", "initScene = %d, Cannot start init response", Integer.valueOf(i17));
        }
        this.f10056d.e(0, null, bArrG2, bArrG, i17, (int) (ew1.i.e() / 1000));
        return new a(fVar, dVar).b(n0Var);
    }
}
