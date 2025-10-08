package gc5;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import com.tencent.mm.repairer.config.scan.RepairerConfigScanCrashFake;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.qbar.QbarNative$QBarPoint;
import com.tencent.qbar.QbarNative$QBarZoomInfo;
import com.tencent.qbar.WxQBarPoint;
import com.tencent.qbar.WxQBarResult;
import com.tencent.qbar.WxQbarNative$QBarReportMsg;
import com.tencent.wxmm.v2helper;
import go3.a2;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import v55.c1;
import w80.t2;

/* loaded from: classes13.dex */
public class w implements t2 {

    /* renamed from: a */
    public final Object f237455a = new Object();

    /* renamed from: b */
    public com.tencent.wechat.aff.iam_scan.b f237456b;

    /* renamed from: c */
    public boolean f237457c;

    /* renamed from: d */
    public boolean f237458d;

    @Override // w80.t2
    public int a(int[] iArr) {
        return 0;
    }

    @Override // w80.t2
    public void b(Context context, int i16, xm3.r rVar) {
        boolean z16;
        if (rVar != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (this.f237455a) {
                if (this.f237456b == null) {
                    lc5.a.a(null);
                    Boolean bool = lc5.a.f297474a;
                    m2.j("MicroMsg.AffWxQBarAIDecoder", "createAffQBar QBarSoLoaded: %s", bool);
                    if (bool == null || !bool.booleanValue()) {
                        m2.e("MicroMsg.AffWxQBarAIDecoder", "createAffQBar load so failed", null);
                        z16 = false;
                    } else {
                        this.f237456b = com.tencent.wechat.aff.iam_scan.d.f202786b.a();
                        z16 = true;
                    }
                    if (!z16) {
                        m2.e("MicroMsg.AffWxQBarAIDecoder", "initAffQBar create failed", null);
                        return;
                    }
                }
                int iC = this.f237456b.c(lc5.f.a(rVar));
                m2.j("MicroMsg.AffWxQBarAIDecoder", "initAffQBar ret: %d, cost: %d", Integer.valueOf(iC), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                if (iC == 0) {
                    this.f237457c = true;
                } else {
                    this.f237457c = false;
                }
            }
        }
    }

    @Override // w80.t2
    public void c(boolean z16) {
        m2.j("MicroMsg.AffWxQBarAIDecoder", "setEnableMultiCode enable: %s", Boolean.valueOf(z16));
        this.f237458d = z16;
    }

    @Override // w80.t2
    public boolean d() {
        return this.f237457c;
    }

    @Override // w80.t2
    public y e(int[] iArr, Point point, PointF pointF, ArrayList arrayList, ArrayList arrayList2) {
        if (this.f237456b == null) {
            m2.e("MicroMsg.AffWxQBarAIDecoder", "decodeFile qbar null", null);
            return null;
        }
        a2 a2Var = a2.f254818a;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if ((v9.f182561c || vs4.c.a()) && c1.f378898a.g(new RepairerConfigScanCrashFake()) == 1 && Math.floor(Math.random() * 3.0d) % 3.0d == 1.0d) {
            throw new RuntimeException("decodeFile test exception");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.AffWxQBarAIDecoder", "[scanDecode-file] decodeFile imageSize: %s", point);
        if (iArr == null || iArr.length <= 0) {
            m2.s("MicroMsg.AffWxQBarAIDecoder", "[scanDecode-file] prepareGrayData , data is null", null);
            return null;
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(point.x * point.y);
        int iF = this.f237456b.f(iArr, point.x, point.y, byteBufferAllocateDirect);
        if (iF != 0) {
            m2.e("MicroMsg.AffWxQBarAIDecoder", "[scanDecode-file] transBytes result: %d", Integer.valueOf(iF));
            return null;
        }
        byte[] bArrF = lc5.h.f(byteBufferAllocateDirect);
        if (bArrF == null) {
            m2.e("MicroMsg.AffWxQBarAIDecoder", "[scanDecode-file] data null", null);
            return null;
        }
        com.tencent.wechat.aff.iam_scan.i iVarE = this.f237456b.e(bArrF, point.x, point.y, pointF != null ? pointF.x : -1.0f, pointF != null ? pointF.y : -1.0f);
        y yVar = new y();
        String str2 = iVarE.f202850f;
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        yVar.f237462b = str2;
        if (!iVarE.f202848d) {
            m2.e("MicroMsg.AffWxQBarAIDecoder", "[scanDecode-file] scanImage result failed", null);
            return yVar;
        }
        ArrayList arrayList3 = new ArrayList();
        if (iVarE.f202849e == null) {
            m2.e("MicroMsg.AffWxQBarAIDecoder", "[scanDecode-result] decode_result null", null);
            return yVar;
        }
        i(iVarE, arrayList3, arrayList, arrayList2, this.f237458d);
        yVar.f237461a = arrayList3;
        m2.j("MicroMsg.AffWxQBarAIDecoder", "[scanDecode-file-result] decodeGrayData get %d results, cost %s ms", Integer.valueOf(arrayList3.size()), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return yVar;
    }

    public byte[] f(byte[] bArr, Point point, int i16, Rect rect, int[] iArr, int[] iArr2) throws Throwable {
        if (bArr == null || bArr.length <= 0) {
            m2.s("MicroMsg.AffWxQBarAIDecoder", "prepareGrayData , data is null", null);
            return null;
        }
        m2.j("MicroMsg.AffWxQBarAIDecoder", "cropGrayData, size %s, rect %s, rotation %d", point, rect, Integer.valueOf(i16));
        int iWidth = rect != null ? rect.width() : point.x;
        int iHeight = rect != null ? rect.height() : point.y;
        int i17 = rect != null ? rect.left : 0;
        int i18 = rect != null ? rect.top : 0;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(((iWidth * iHeight) * 3) / 2);
        synchronized (this.f237455a) {
            try {
                try {
                    com.tencent.wechat.aff.iam_scan.b bVar = this.f237456b;
                    if (bVar == null) {
                        m2.e("MicroMsg.AffWxQBarAIDecoder", "cropGrayData qbar null", null);
                        return null;
                    }
                    bVar.a(bArr, point.x, point.y, i17, i18, iWidth, iHeight, i16, 0, byteBufferAllocateDirect);
                    int[] iArr3 = iArr == null ? new int[2] : iArr;
                    iArr3[0] = iWidth;
                    iArr3[1] = iHeight;
                    if (i16 % v2helper.VOIP_ENC_HEIGHT_LV1 == 90 || i16 % v2helper.VOIP_ENC_HEIGHT_LV1 == 270) {
                        iArr3[0] = iHeight;
                        iArr3[1] = iWidth;
                    }
                    byte[] bArrF = lc5.h.f(byteBufferAllocateDirect);
                    Object[] objArr = new Object[3];
                    objArr[0] = Integer.valueOf(iArr3[0]);
                    objArr[1] = Integer.valueOf(iArr3[1]);
                    objArr[2] = Boolean.valueOf(bArrF == null);
                    m2.j("MicroMsg.AffWxQBarAIDecoder", "cropGrayData.result outSize: %s, %s, grayData == null: %s", objArr);
                    return bArrF;
                } catch (Throwable th6) {
                    th = th6;
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
                throw th;
            }
        }
    }

    public List g(int[] iArr, Point point) {
        y yVarE = e(iArr, point, null, null, null);
        List list = yVarE != null ? yVarE.f237461a : null;
        if (list != null) {
            return new ArrayList(list);
        }
        return null;
    }

    public List h(byte[] bArr, int i16, int i17, boolean z16, ArrayList arrayList, ArrayList arrayList2) {
        synchronized (this.f237455a) {
            if (this.f237456b == null) {
                m2.e("MicroMsg.AffWxQBarAIDecoder", "decodeGrayData qbar null", null);
                return null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.tencent.wechat.aff.iam_scan.i iVarE = this.f237456b.e(bArr, i16, i17, -1.0f, -1.0f);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (!iVarE.f202848d) {
                m2.e("MicroMsg.AffWxQBarAIDecoder", "[scanDecode-result] scanImage result failed", null);
                return null;
            }
            ArrayList arrayList3 = new ArrayList();
            if (iVarE.f202849e == null) {
                m2.e("MicroMsg.AffWxQBarAIDecoder", "[scanDecode-result] decode_result null", null);
                return null;
            }
            i(iVarE, arrayList3, arrayList, arrayList2, this.f237458d);
            m2.j("MicroMsg.AffWxQBarAIDecoder", "[scanDecode-result] decodeGrayData get %d results, cost %s ms, scanImage.cost: %d", Integer.valueOf(iVarE.f202849e.f202830e.size()), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis));
            return arrayList3;
        }
    }

    public final void i(com.tencent.wechat.aff.iam_scan.i iVar, List list, ArrayList arrayList, ArrayList arrayList2, boolean z16) {
        QbarNative$QBarPoint qbarNative$QBarPointA;
        Iterator it = iVar.f202849e.f202830e.iterator();
        while (it.hasNext()) {
            com.tencent.wechat.aff.iam_scan.x item = (com.tencent.wechat.aff.iam_scan.x) it.next();
            kotlin.jvm.internal.o.g(item, "item");
            byte[] bArrB = lc5.g.b(item);
            String strA = lc5.g.a(item);
            m2.j("MicroMsg.WXQBarResultUtils", "transformWXQBarResult charset: " + item.f202929g + ", content: " + strA, null);
            WxQBarResult wxQBarResult = new WxQBarResult(item.f202927e, item.f202928f, strA, bArrB, item.f202929g, item.f202930h);
            wxQBarResult.f201866m = item.f202932m;
            wxQBarResult.f201867n = item.f202934o;
            wxQBarResult.f201869p = true;
            a aVar = v.f237439p;
            QbarNative$QBarPoint qbarNative$QBarPointA2 = aVar.a(item);
            if (qbarNative$QBarPointA2 != null) {
                wxQBarResult.f201868o = new WxQBarPoint(qbarNative$QBarPointA2);
            }
            list.add(wxQBarResult);
            if (arrayList != null && (qbarNative$QBarPointA = aVar.a(item)) != null) {
                arrayList.add(qbarNative$QBarPointA);
            }
            if (!z16) {
                break;
            }
        }
        if (arrayList2 != null) {
            Iterator it5 = iVar.f202849e.f202832g.iterator();
            while (it5.hasNext()) {
                com.tencent.wechat.aff.iam_scan.i0 wxQBarReportMsg = (com.tencent.wechat.aff.iam_scan.i0) it5.next();
                kotlin.jvm.internal.o.g(wxQBarReportMsg, "wxQBarReportMsg");
                WxQbarNative$QBarReportMsg wxQbarNative$QBarReportMsg = new WxQbarNative$QBarReportMsg();
                wxQbarNative$QBarReportMsg.qrcodeVersion = wxQBarReportMsg.f202851d;
                wxQbarNative$QBarReportMsg.charsetMode = wxQBarReportMsg.f202852e;
                wxQbarNative$QBarReportMsg.detectTime = wxQBarReportMsg.f202853f;
                wxQbarNative$QBarReportMsg.reverseClsTime = wxQBarReportMsg.f202854g;
                wxQbarNative$QBarReportMsg.reverseClsCount = wxQBarReportMsg.f202855h;
                wxQbarNative$QBarReportMsg.srTime = wxQBarReportMsg.f202856i;
                wxQbarNative$QBarReportMsg.hasSr = wxQBarReportMsg.f202857m;
                wxQbarNative$QBarReportMsg.decodeTime = wxQBarReportMsg.f202858n;
                wxQbarNative$QBarReportMsg.inWhiteList = wxQBarReportMsg.f202859o;
                wxQbarNative$QBarReportMsg.inBlackList = wxQBarReportMsg.f202860p;
                wxQbarNative$QBarReportMsg.hasDecode = wxQBarReportMsg.f202861q;
                wxQbarNative$QBarReportMsg.initReverseClsSuccess = wxQBarReportMsg.f202862r;
                wxQbarNative$QBarReportMsg.closeReverseCls = wxQBarReportMsg.f202863s;
                wxQbarNative$QBarReportMsg.preDetect = wxQBarReportMsg.f202864t;
                wxQbarNative$QBarReportMsg.afterDetect = wxQBarReportMsg.f202865u;
                wxQbarNative$QBarReportMsg.segCost = wxQBarReportMsg.f202866v;
                wxQbarNative$QBarReportMsg.hasSeg = wxQBarReportMsg.f202867w;
                wxQbarNative$QBarReportMsg.afterSeg = wxQBarReportMsg.f202868x;
                wxQbarNative$QBarReportMsg.decodeAll = wxQBarReportMsg.f202869y;
                wxQbarNative$QBarReportMsg.decodeSuccessResultType = wxQBarReportMsg.f202870z;
                wxQbarNative$QBarReportMsg.detectInferPreTime = wxQBarReportMsg.A;
                wxQbarNative$QBarReportMsg.detectInferTime = wxQBarReportMsg.B;
                wxQbarNative$QBarReportMsg.detectInferAfterTime = wxQBarReportMsg.C;
                arrayList2.add(wxQbarNative$QBarReportMsg);
                if (!z16) {
                    return;
                }
            }
        }
    }

    public QbarNative$QBarZoomInfo j() {
        com.tencent.wechat.aff.iam_scan.g0 g0VarB;
        com.tencent.wechat.aff.iam_scan.b bVar;
        synchronized (this.f237455a) {
            g0VarB = (!this.f237457c || (bVar = this.f237456b) == null) ? null : bVar.b();
        }
        if (g0VarB == null) {
            return null;
        }
        QbarNative$QBarZoomInfo qbarNative$QBarZoomInfo = new QbarNative$QBarZoomInfo();
        qbarNative$QBarZoomInfo.isZoom = g0VarB.f202835e;
        qbarNative$QBarZoomInfo.zoomFactor = g0VarB.f202834d;
        return qbarNative$QBarZoomInfo;
    }

    @Override // w80.t2
    public void release() {
        synchronized (this.f237455a) {
            m2.j("MicroMsg.AffWxQBarAIDecoder", "releaseAffQBar, inited: %s, hashCode: %s", Boolean.valueOf(this.f237457c), Integer.valueOf(hashCode()));
            if (this.f237457c) {
                this.f237457c = false;
                com.tencent.wechat.aff.iam_scan.b bVar = this.f237456b;
                if (bVar != null) {
                    bVar.d();
                }
            }
        }
    }
}
