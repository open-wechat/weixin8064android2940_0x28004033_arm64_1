package rs4;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import tq4.lf;
import wq4.gg3;
import wq4.jd;

/* loaded from: classes11.dex */
public class z extends com.tencent.mm.sandbox.monitor.l {

    /* renamed from: g, reason: collision with root package name */
    public int f349372g;

    /* renamed from: h, reason: collision with root package name */
    public int f349373h;

    /* renamed from: i, reason: collision with root package name */
    public final String[] f349374i;

    /* renamed from: j, reason: collision with root package name */
    public final byte[] f349375j;

    /* renamed from: k, reason: collision with root package name */
    public final int f349376k;

    /* renamed from: l, reason: collision with root package name */
    public final byte[] f349377l;

    /* renamed from: m, reason: collision with root package name */
    public ps4.b f349378m;

    /* renamed from: n, reason: collision with root package name */
    public y f349379n;

    /* renamed from: o, reason: collision with root package name */
    public final ps4.b f349380o;

    public z(int i16, String str, int i17, int i18, byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr, boolean z16) {
        super(i16, str, i17, z16);
        this.f349372g = 0;
        this.f349373h = 0;
        this.f349379n = null;
        this.f349380o = new x(this);
        this.f349374i = strArr;
        if (strArr == null || strArr.length == 0) {
            this.f349374i = new String[]{w9.a(R.string.fyk)};
        }
        this.f349376k = i18;
        this.f349375j = bArr;
        this.f349377l = bArr2;
    }

    @Override // ps4.c
    public void a(ps4.b bVar) {
        this.f349378m = bVar;
        int i16 = this.f349372g + 1;
        this.f349372g = i16;
        if (i16 > 1000) {
            bVar.d(-1, -1, null);
            return;
        }
        if (!eo.i.c(this.f181816b)) {
            m2.e("MicroMsg.NetSceneGetUpdatePack", "SDCard full, packSize=[%s]", Integer.valueOf(this.f181816b));
            bVar.d(-1, -1, null);
            return;
        }
        gg3 gg3Var = new gg3();
        jd jdVar = new jd();
        jdVar.f402286g = lf.f366626g;
        jdVar.f402288i = 0;
        jdVar.f402284e = this.f349376k;
        com.tencent.mm.protobuf.g gVarB = com.tencent.mm.protobuf.g.b(vn.w0.k().getBytes());
        jdVar.f402285f = gVarB;
        if (gVarB.f181696a.length >= 16) {
            gVarB.f(16);
            jdVar.f402285f = gVarB;
        }
        com.tencent.mm.protobuf.g gVarB2 = com.tencent.mm.protobuf.g.b(vn.q.f384892a.getBytes());
        jdVar.f402287h = gVarB2;
        if (gVarB2.f181696a.length >= 132) {
            gVarB2.f(132);
            jdVar.f402287h = gVarB2;
        }
        try {
            jdVar.f402283d = com.tencent.mm.protobuf.g.a(new String("\u0000"), rv.f32703b);
        } catch (Exception e16) {
            m2.e("MicroMsg.NetSceneGetUpdatePack", e16.getLocalizedMessage(), null);
        }
        gg3Var.setBaseRequest(jdVar);
        gg3Var.f399891d = this.f181815a;
        gg3Var.f399893f = this.f181817c;
        gg3Var.f399892e = this.f181816b;
        y yVar = new y(this, this.f349374i[this.f349373h / 5], this.f349380o);
        this.f349379n = yVar;
        yVar.execute(gg3Var);
    }

    @Override // ps4.c
    public void cancel() {
        m2.j("MicroMsg.NetSceneGetUpdatePack", "do cancel, updateType = " + this.f181815a, null);
        y yVar = this.f349379n;
        if (yVar == null || yVar.isCancelled()) {
            return;
        }
        this.f349379n.cancel(true);
    }
}
