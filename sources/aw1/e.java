package aw1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.exdevice.model.k2;
import com.tencent.mm.plugin.exdevice.model.l3;
import com.tencent.mm.plugin.exdevice.model.o3;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;
import yv1.n0;

/* loaded from: classes10.dex */
public class e extends o3 implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final mv1.c f10051d;

    /* renamed from: e, reason: collision with root package name */
    public a f10052e;

    /* renamed from: f, reason: collision with root package name */
    public n0 f10053f;

    /* renamed from: g, reason: collision with root package name */
    public d f10054g;

    /* renamed from: h, reason: collision with root package name */
    public final int f10055h;

    public e(int i16, long j16, int i17, int i18, byte[] bArr) {
        this.f10051d = null;
        this.f10051d = new mv1.c(j16, i17, i18, bArr);
        this.f10055h = i16;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00af, code lost:
    
        if (r19 != r8.f307296a) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0120, code lost:
    
        if (ew1.i.c(r3.f181696a, 0, rj.k.h((r10.field_deviceType + r10.field_deviceID).getBytes())) == false) goto L72;
     */
    @Override // com.tencent.mm.plugin.exdevice.model.o3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(yv1.n0 r25, aw1.d r26) {
        /*
            Method dump skipped, instructions count: 654
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: aw1.e.a(yv1.n0, aw1.d):boolean");
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        j1.n().f345592b.s(541, this);
        m2.j("MicroMsg.exdevice.MMAuthTaskExcuter", "onscen end, errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        k2 k2Var = (k2) n1Var;
        zv1.c cVarYa = l3.ya();
        StringBuilder sb6 = new StringBuilder();
        mv1.c cVar = this.f10051d;
        sb6.append(cVar.f307296a);
        sb6.append("");
        if (cVarYa.g1(sb6.toString()) == null) {
            m2.e("MicroMsg.exdevice.MMAuthTaskExcuter", "SubCoreExDevice.getHardDeviceInfoStorage().getByDeviceId Failed!!!", null);
            return;
        }
        if (System.currentTimeMillis() / 1000 >= r11.f248195v) {
            cVar.e(i17, str, k2Var.K());
            a aVar = new a(cVar, this.f10054g);
            this.f10052e = aVar;
            m2.j("MicroMsg.exdevice.MMAuthTaskExcuter", "auth start task : %b", Boolean.valueOf(aVar.b(this.f10053f)));
            return;
        }
        m2.e("MicroMsg.exdevice.MMAuthTaskExcuter", "device has been blocked", null);
        cVar.e(-5, "", new byte[0]);
        a aVar2 = new a(cVar, this.f10054g);
        this.f10052e = aVar2;
        m2.j("MicroMsg.exdevice.MMAuthTaskExcuter", "auth start task : %b", Boolean.valueOf(aVar2.b(this.f10053f)));
    }
}
