package gc5;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import com.tencent.matrix.lifecycle.owners.ProcessUIStartedStateOwner;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.qbar.QbarNative$QbarAiModelParam;
import go3.a2;
import go3.m3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import v80.l2;
import w80.q2;
import w80.r2;
import w80.s2;

/* loaded from: classes13.dex */
public class r0 {

    /* renamed from: h */
    public static final r0 f237424h = new r0();

    /* renamed from: i */
    public static ho3.j f237425i = null;

    /* renamed from: a */
    public final Map f237426a = new HashMap();

    /* renamed from: b */
    public final Map f237427b = new HashMap();

    /* renamed from: c */
    public final Map f237428c = new HashMap();

    /* renamed from: d */
    public final Object f237429d = new Object();

    /* renamed from: e */
    public final Object f237430e = new Object();

    /* renamed from: f */
    public String f237431f = "";

    /* renamed from: g */
    public final Executor f237432g = pn.o.f328977a.a("MicroMsg.WxFileDecodeQueue", null);

    public r0() {
        ProcessUIStartedStateOwner.INSTANCE.addLifecycleCallback(new o0(this));
    }

    public static Bitmap c(String str, r2 r2Var) {
        int i16;
        try {
            if (f237425i == null) {
                f237425i = new ho3.e();
            }
            ho3.c cVar = new ho3.c(str);
            cVar.f263779c = r2Var != null && r2Var.f389757a;
            ho3.i iVarA = ho3.f.a(cVar, f237425i);
            Point point = iVarA.f263785b;
            if (point != null && r2Var != null && ((i16 = r2Var.f389758b) == 2 || i16 == 4)) {
                g0 g0Var = g0.Q;
                int i17 = point.x;
                int i18 = point.y;
                g0Var.getClass();
                g0Var.f237360h = new Point(i17, i18);
            }
            return iVarA.f263784a;
        } catch (Exception e16) {
            m2.n("MicroMsg.WxFileDecodeQueue", e16, "[scanDecode-file] decode file to bitmap error!", new Object[0]);
            return null;
        }
    }

    public void a(Context context, long j16, String str, Bitmap bitmap, q2 q2Var, int[] iArr, r2 r2Var) {
        synchronized (this.f237429d) {
            int size = ((HashMap) this.f237426a).size();
            if (size < 9) {
                m2.j("MicroMsg.WxFileDecodeQueue", "[scanDecode-file] addDecodeTask submit decode task %d, fileMap: %d", Long.valueOf(j16), Integer.valueOf(size));
                ((HashMap) this.f237426a).put(Long.valueOf(j16), str);
                if (q2Var != null) {
                    ((HashMap) this.f237427b).put(Long.valueOf(j16), q2Var);
                }
                if (!((HashMap) this.f237428c).containsKey(str)) {
                    ((HashMap) this.f237428c).put(str, new ArrayList());
                    QbarNative$QbarAiModelParam qbarNative$QbarAiModelParamAa = ((l2) ((w80.m2) bv4.n0.c(w80.m2.class))).aa(1, false);
                    this.f237431f = qbarNative$QbarAiModelParamAa != null ? qbarNative$QbarAiModelParamAa.detectModelVersion : "";
                    this.f237432g.execute(new q0(this, str, bitmap, qbarNative$QbarAiModelParamAa, iArr, r2Var));
                }
                ((List) ((HashMap) this.f237428c).get(str)).add(Long.valueOf(j16));
            } else {
                m2.s("MicroMsg.WxFileDecodeQueue", "[scanDecode-file] too many files are waiting and ignore: %d", Long.valueOf(j16));
                q2Var.a(j16, null);
            }
        }
    }

    public void b(Context context, long j16, String str, q2 q2Var) {
        a(context, j16, str, null, q2Var, new int[]{0}, null);
    }

    public List d(Context context, List list) {
        ArrayList arrayList;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (list == null || list.isEmpty()) {
            m2.e("MicroMsg.WxFileDecodeQueue", "[scanDecode-file] directScanCodeForFile imagePathList is empty", null);
            return null;
        }
        synchronized (this.f237430e) {
            a2.a(null);
            n0 n0Var = n0.f237399a;
            ((bo3.p) ((xm3.j) bv4.n0.c(xm3.j.class))).getClass();
            if (m3.f254950a == null) {
                m3.g();
            }
            n0Var.c(m3.f254950a.booleanValue());
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                s2 s2Var = new s2();
                r2 r2Var = new r2();
                Bitmap bitmapC = c(str2, r2Var);
                if (bitmapC != null) {
                    int[] iArr = {0};
                    xm3.r rVar = new xm3.r(1);
                    QbarNative$QbarAiModelParam qbarNative$QbarAiModelParamAa = ((l2) ((w80.m2) bv4.n0.c(w80.m2.class))).aa(1, false);
                    rVar.f425371b = qbarNative$QbarAiModelParamAa;
                    rVar.f425374e = iArr;
                    this.f237431f = qbarNative$QbarAiModelParamAa != null ? qbarNative$QbarAiModelParamAa.detectModelVersion : "";
                    n0 n0Var2 = n0.f237399a;
                    if (!n0Var2.d()) {
                        n0Var2.b(a3.f181960a, 1, rVar);
                    }
                    if (n0Var2.d()) {
                        n0Var2.a(iArr);
                    }
                    int[] iArr2 = new int[bitmapC.getWidth() * bitmapC.getHeight()];
                    bitmapC.getPixels(iArr2, 0, bitmapC.getWidth(), 0, 0, bitmapC.getWidth(), bitmapC.getHeight());
                    s2Var.f389769b = new ArrayList();
                    s2Var.f389770c = new ArrayList();
                    Point point = new Point(bitmapC.getWidth(), bitmapC.getHeight());
                    s2Var.f389771d = point;
                    y yVarE = n0Var2.e(iArr2, point, null, s2Var.f389769b, s2Var.f389770c);
                    List list2 = yVarE != null ? yVarE.f237461a : null;
                    s2Var.f389768a = list2;
                    s2Var.f389772e = r2Var.f389758b;
                    Object[] objArr = new Object[1];
                    objArr[0] = Integer.valueOf(list2 == null ? 0 : list2.size());
                    m2.j("MicroMsg.WxFileDecodeQueue", "[scanDecode-file] directScanCodeForFile get %d decode results", objArr);
                } else {
                    m2.e("MicroMsg.WxFileDecodeQueue", "[scanDecode-file] directScanCodeForFile bitmap == null, imagePath:%s", str2);
                }
                arrayList.add(s2Var);
            }
            n0 n0Var3 = n0.f237399a;
            if (n0Var3.d()) {
                m2.j("MicroMsg.WxFileDecodeQueue", "[scanDecode-file] directScanCodeForFile release QBar", null);
                n0Var3.release();
            }
        }
        return arrayList;
    }

    public void e() {
        m2.j("MicroMsg.WxFileDecodeQueue", "releaseWxFileQRCodeDecoder", null);
        this.f237432g.execute(new p0(this));
    }
}
