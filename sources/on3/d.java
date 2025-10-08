package on3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.scanner.api.ScanImagePHashInfo;
import com.tencent.mm.plugin.scanner.model.a0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import nn3.z;
import qn3.x;
import rd5.t0;
import rg0.j1;
import wq4.kh;
import wq4.nh;
import wq4.wh;

/* loaded from: classes10.dex */
public final class d implements z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f321115a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ xm3.o f321116b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ xm3.q f321117c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f321118d;

    public d(long j16, xm3.o oVar, xm3.q qVar, j jVar) {
        this.f321115a = j16;
        this.f321116b = oVar;
        this.f321117c = qVar;
        this.f321118d = jVar;
    }

    public void a(int i16, int i17, String errMsg) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        m2.e("MicroMsg.AiImageCDNUploader", "uploadImage-cdn onError %s %s, %s", Integer.valueOf(i16), Integer.valueOf(i17), errMsg);
        f fVar = f.f321121a;
        long j16 = this.f321115a;
        int i18 = this.f321116b.f425341b;
        xm3.q qVar = this.f321117c;
        m2.e("MicroMsg.BaseAiImageUploader", "onScanFailed session: %d, errCode: %d, errMsg: %s", Long.valueOf(j16), Integer.valueOf(i17), errMsg);
        xm3.p pVar = new xm3.p();
        pVar.f425356a = i18;
        pVar.f425357b = j16;
        pVar.f425358c = false;
        pVar.f425359d = i16;
        pVar.f425360e = i17;
        pVar.f425361f = errMsg;
        ((t0) t0.f344539d).B(new t(qVar, j16, pVar));
        ((t0) t0.f344539d).B(new b(this.f321115a));
    }

    public void b(ArrayList cdnList) {
        n1 a0Var;
        kotlin.jvm.internal.o.g(cdnList, "cdnList");
        m2.j("MicroMsg.AiImageCDNUploader", "uploadImage-cdn onGetCDNInfoResult list size: %s", Integer.valueOf(cdnList.size()));
        Iterator it = cdnList.iterator();
        while (it.hasNext()) {
            kh khVar = (kh) it.next();
            kotlin.jvm.internal.o.g(khVar, "<this>");
            kotlin.jvm.internal.o.f(String.format("BizAiScanCdnImg fileId: %s, size: [%s, %s], cdn_src: %s, cdn_status: %s", Arrays.copyOf(new Object[]{khVar.f403116g, Integer.valueOf(khVar.f403114e), Integer.valueOf(khVar.f403115f), Integer.valueOf(khVar.f403113d), Integer.valueOf(khVar.f403118i)}, 5)), "format(...)");
        }
        xm3.o oVar = this.f321116b;
        int i16 = oVar.f425341b;
        if (i16 != 1) {
            a0Var = i16 != 3 ? null : new x(null, oVar.f425340a, oVar.f425353n, 0, null, null, cdnList, 48, null);
        } else {
            long j16 = this.f321115a;
            int i17 = oVar.f425346g;
            int i18 = oVar.f425347h;
            wh whVar = oVar.f425348i;
            nh nhVar = oVar.f425349j;
            ScanImagePHashInfo scanImagePHashInfo = oVar.f425350k;
            String chat_uuid = oVar.f425345f;
            kotlin.jvm.internal.o.f(chat_uuid, "chat_uuid");
            a0Var = new a0(null, j16, i17, i18, 0, whVar, nhVar, scanImagePHashInfo, null, null, cdnList, chat_uuid);
        }
        if (a0Var != null) {
            this.f321118d.f321131b = a0Var.hashCode();
            j1.d().g(a0Var);
        }
        ((t0) t0.f344539d).B(new c(this.f321115a));
    }
}
