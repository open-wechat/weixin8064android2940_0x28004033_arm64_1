package on3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.scanner.api.ScanImagePHashInfo;
import com.tencent.mm.plugin.scanner.model.a0;
import com.tencent.mm.sdk.platformtools.m2;
import qn3.x;
import rd5.t0;
import rg0.j1;

/* loaded from: classes10.dex */
public final class g implements ho3.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f321123a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f321124b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ xm3.o f321125c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xm3.q f321126d;

    public g(j jVar, long j16, xm3.o oVar, xm3.q qVar) {
        this.f321123a = jVar;
        this.f321124b = j16;
        this.f321125c = oVar;
        this.f321126d = qVar;
    }

    public final void a(boolean z16, byte[] bArr) {
        if (!z16 || bArr == null) {
            long j16 = this.f321124b;
            int i16 = this.f321125c.f425341b;
            xm3.q qVar = this.f321126d;
            m2.e("MicroMsg.BaseAiImageUploader", "onScanFailed session: %d, errCode: %d, errMsg: %s", Long.valueOf(j16), 101, "decode image failed");
            xm3.p pVar = new xm3.p();
            pVar.f425356a = i16;
            pVar.f425357b = j16;
            pVar.f425358c = false;
            pVar.f425359d = 3;
            pVar.f425360e = 101;
            pVar.f425361f = "decode image failed";
            ((t0) t0.f344539d).B(new t(qVar, j16, pVar));
            return;
        }
        j jVar = this.f321123a;
        xm3.o oVar = jVar.f321130a;
        kotlin.jvm.internal.o.d(oVar);
        Object[] objArr = new Object[6];
        objArr[0] = Integer.valueOf(bArr.length);
        objArr[1] = Long.valueOf(oVar.f425340a);
        objArr[2] = Integer.valueOf(oVar.f425347h);
        objArr[3] = Boolean.valueOf(oVar.f425351l);
        ScanImagePHashInfo scanImagePHashInfo = oVar.f425350k;
        n1 a0Var = null;
        objArr[4] = scanImagePHashInfo != null ? scanImagePHashInfo.pHash : null;
        objArr[5] = scanImagePHashInfo != null ? scanImagePHashInfo.pHashVersion : null;
        m2.j("MicroMsg.AiImageDefaultUploader", "uploadImageDefault imageData: %d, session: %s, mode: %d, needPHash: %s, pHash: %s, %s", objArr);
        int i17 = oVar.f425341b;
        if (i17 == 1) {
            a0Var = new a0(bArr, oVar.f425340a, oVar.f425346g, oVar.f425347h, 0, oVar.f425348i, oVar.f425349j, oVar.f425350k, null, null, null, "");
        } else if (i17 == 3) {
            a0Var = new x(bArr, oVar.f425340a, oVar.f425353n, 0, null, null, null, 112, null);
        }
        if (a0Var != null) {
            jVar.f321131b = a0Var.hashCode();
            j1.d().g(a0Var);
        }
    }
}
