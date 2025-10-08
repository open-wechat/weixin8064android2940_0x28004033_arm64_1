package vj4;

import android.graphics.Bitmap;
import bl4.z;
import bv4.n0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import ph5.c0;
import ph5.d0;
import ph5.v;
import ph5.x0;

/* loaded from: classes4.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f383522d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f383523e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f383524f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f383525g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f383526h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f383527i;

    public k(Bitmap bitmap, m mVar, String str, String str2, String str3, int i16) {
        this.f383522d = bitmap;
        this.f383523e = mVar;
        this.f383524f = str;
        this.f383525g = str2;
        this.f383526h = str3;
        this.f383527i = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strW;
        String str = this.f383526h;
        String str2 = this.f383525g;
        String str3 = this.f383524f;
        m mVar = this.f383523e;
        try {
            me0.j jVar = (me0.j) n0.c(me0.j.class);
            Bitmap bitmap = this.f383522d;
            kotlin.jvm.internal.o.f(bitmap, "$bitmap");
            float[] fArrDa = ((z) jVar).da(bitmap);
            m2.j(mVar.f383536a, "doReportWeCLIPV2Result url=" + str3 + " rawUrl=" + str2 + " a8KeyReqUrl=" + str, null);
            if (fArrDa.length == 0) {
                return;
            }
            int length = fArrDa.length / 4;
            ji5.k kVarL = ji5.p.l(0, 4);
            ArrayList arrayList = new ArrayList(d0.q(kVarL, 10));
            Iterator it = kVarL.iterator();
            while (true) {
                strW = "";
                if (!it.hasNext()) {
                    break;
                }
                int iB = ((x0) it).b();
                int i16 = iB * length;
                int length2 = iB == 3 ? fArrDa.length : (iB + 1) * length;
                if (i16 < fArrDa.length) {
                    ji5.k indices = ji5.p.l(i16, length2);
                    kotlin.jvm.internal.o.g(indices, "indices");
                    strW = ph5.z.W(indices.isEmpty() ? new float[0] : v.q(fArrDa, indices.h().intValue(), indices.g().intValue() + 1), ",", null, null, 0, null, j.f383521d, 30, null);
                }
                arrayList.add(strW);
            }
            m2.j(mVar.f383536a, "doReportWeCLIPV2Result featureSize=" + fArrDa.length, null);
            g0 g0Var = g0.INSTANCE;
            Object[] objArr = new Object[9];
            objArr[0] = str2;
            objArr[1] = str;
            objArr[2] = str3;
            ((z) ((me0.j) n0.c(me0.j.class))).getClass();
            objArr[3] = z.f16973e;
            objArr[4] = c0.h(arrayList) >= 0 ? arrayList.get(0) : "";
            objArr[5] = 1 <= c0.h(arrayList) ? arrayList.get(1) : "";
            objArr[6] = 2 <= c0.h(arrayList) ? arrayList.get(2) : "";
            objArr[7] = 3 <= c0.h(arrayList) ? arrayList.get(3) : "";
            objArr[8] = Integer.valueOf(this.f383527i);
            g0Var.c(25226, objArr);
        } catch (Exception e16) {
            m2.e(mVar.f383536a, "doReportWeCLIPV2Result execute error: " + e16.getMessage(), e16);
        }
    }
}
