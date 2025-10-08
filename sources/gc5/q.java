package gc5;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.qbar.QbarNative$QBarPoint;
import com.tencent.qbar.ScanIdentifyReportInfo;
import com.tencent.qbar.WxQBarPoint;
import com.tencent.qbar.WxQBarResult;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes13.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f237407d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f237408e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f237409f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f237410g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.iam_scan.e f237411h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(v vVar, t tVar, long j16, long j17, com.tencent.wechat.aff.iam_scan.e eVar) {
        super(0);
        this.f237407d = vVar;
        this.f237408e = tVar;
        this.f237409f = j16;
        this.f237410g = j17;
        this.f237411h = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        if (!this.f237407d.f237447h) {
            this.f237407d.f237447h = true;
            long jCurrentTimeMillis = System.currentTimeMillis();
            lc5.e eVar = this.f237407d.f237449j;
            if (eVar != null) {
                eVar.a(com.tencent.wechat.aff.iam_scan.q.DecodeSuccessCalledInNative);
            }
            t tVar = this.f237408e;
            long j16 = this.f237409f;
            long j17 = this.f237410g;
            com.tencent.wechat.aff.iam_scan.e eVar2 = this.f237411h;
            v vVar = tVar.f237437a;
            ByteBuffer byteBuffer = (ByteBuffer) vVar.f237450k.remove(Long.valueOf(j17));
            com.tencent.wechat.aff.iam_scan.f0 f0Var = vVar.f237443d;
            long j18 = f0Var != null ? f0Var.f202823g : -1L;
            Object[] objArr = null;
            if (f0Var != null && f0Var.f202820d == j16) {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - j18;
                m2.j("MicroMsg.AffScanDecodeQueue", "onDecodeSuccessAsync sessionId: " + j16 + ", cameraDecodeResult: " + eVar2.f202807d.size() + ", totalCost: " + jCurrentTimeMillis2 + ", bufferKey: " + j17 + ", removeRet: " + byteBuffer, null);
                Bundle bundle = new Bundle();
                bundle.putLong("decode_success_cost_time", jCurrentTimeMillis2);
                ScanIdentifyReportInfo scanIdentifyReportInfo = vVar.f237444e;
                if (scanIdentifyReportInfo != null) {
                    bundle.putParcelable("ScanIdentifyReportInfo.DecodeKey", scanIdentifyReportInfo);
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                Iterator it = eVar2.f202807d.iterator();
                while (it.hasNext()) {
                    com.tencent.wechat.aff.iam_scan.x xVar = (com.tencent.wechat.aff.iam_scan.x) it.next();
                    kotlin.jvm.internal.o.d(xVar);
                    byte[] bArrB = lc5.g.b(xVar);
                    String strA = lc5.g.a(xVar);
                    m2.j("MicroMsg.AffScanDecodeQueue", "onDecodeSuccessInner result: " + strA + ", charset: " + xVar.f202929g, objArr);
                    WxQBarResult wxQBarResult = new WxQBarResult(xVar.f202927e, xVar.f202928f, strA, bArrB, xVar.f202929g, xVar.f202930h);
                    wxQBarResult.f201866m = xVar.f202932m;
                    wxQBarResult.f201867n = xVar.f202934o;
                    wxQBarResult.f201869p = true;
                    QbarNative$QBarPoint qbarNative$QBarPointA = v.f237439p.a(xVar);
                    if (qbarNative$QBarPointA != null) {
                        arrayList2.add(qbarNative$QBarPointA);
                        wxQBarResult.f201868o = new WxQBarPoint(qbarNative$QBarPointA);
                    }
                    arrayList.add(wxQBarResult);
                    if (!vVar.f237441b.f237284a) {
                        break;
                    }
                    objArr = null;
                }
                m2.j("MicroMsg.AffScanDecodeQueue", "onDecodeSuccessInner finalResultList.size: " + arrayList.size(), null);
                if (!arrayList.isEmpty()) {
                    zs4.b.g(new r(tVar.f237437a, j16, arrayList, arrayList2, bundle));
                }
            } else {
                StringBuilder sb6 = new StringBuilder("onDecodeSuccessInner sessionId: ");
                sb6.append(j16);
                sb6.append(" != ");
                com.tencent.wechat.aff.iam_scan.f0 f0Var2 = vVar.f237443d;
                sb6.append(f0Var2 != null ? Long.valueOf(f0Var2.f202820d) : null);
                sb6.append(", sessionInfo invalid and ignore");
                m2.s("MicroMsg.AffScanDecodeQueue", sb6.toString(), null);
            }
            m2.j("MicroMsg.AffScanDecodeQueue", "onDecodeSuccessInner cost: " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        }
        return oh5.f0.f319900a;
    }
}
