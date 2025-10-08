package go3;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import com.tencent.qbar.QbarNative$QbarAiModelParam;
import com.tencent.stubs.logger.Log;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class a2 {

    /* renamed from: b */
    public static r4 f254819b;

    /* renamed from: i */
    public static boolean f254826i;

    /* renamed from: a */
    public static final a2 f254818a = new a2();

    /* renamed from: c */
    public static final oh5.g f254820c = oh5.h.a(s1.f255033d);

    /* renamed from: d */
    public static final oh5.g f254821d = oh5.h.a(u1.f255052d);

    /* renamed from: e */
    public static final oh5.g f254822e = oh5.h.a(v1.f255058d);

    /* renamed from: f */
    public static final oh5.g f254823f = oh5.h.a(t1.f255042d);

    /* renamed from: g */
    public static final oh5.g f254824g = oh5.h.a(w1.f255069d);

    /* renamed from: h */
    public static final ArrayList f254825h = new ArrayList();

    /* renamed from: j */
    public static final oh5.g f254827j = oh5.h.a(z1.f255086d);

    /* renamed from: k */
    public static final oh5.g f254828k = oh5.h.a(r1.f255026d);

    /* renamed from: l */
    public static final oh5.g f254829l = oh5.h.a(y1.f255080d);

    /* renamed from: m */
    public static final oh5.g f254830m = oh5.h.a(x1.f255075d);

    public static final void a(QbarNative$QbarAiModelParam qbarNative$QbarAiModelParam) throws Throwable {
        if (qbarNative$QbarAiModelParam != null) {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            b(context, qbarNative$QbarAiModelParam.detect_model_bin_path_, qbarNative$QbarAiModelParam.superresolution_model_bin_path_, qbarNative$QbarAiModelParam.qbar_segmentation_model_path_, qbarNative$QbarAiModelParam.qbar_reverse_cls_model_path_);
            return;
        }
        if (!f254826i) {
            g();
        }
        String str = wc5.a.f390541c;
        String str2 = wc5.a.f390543e;
        String str3 = wc5.a.f390546h;
        String str4 = wc5.a.f390549k;
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        b(context2, str, str2, str3, str4);
    }

    public static final void b(Context context, String str, String str2, String str3, String str4) throws Throwable {
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanDebugUtil", "checkAndCopyAIModelFileIfNeed detectModelPath: " + str + ", srModelPath: " + str2 + ", segmentationModelPath: " + str3 + ", reverseClsModel: " + str4, null);
            a2 a2Var = f254818a;
            a2Var.c(context, (jc5.a) ((oh5.n) f254820c).getValue(), str, false);
            a2Var.c(context, (jc5.d) ((oh5.n) f254821d).getValue(), str2, false);
            if (((Boolean) ((oh5.n) f254829l).getValue()).booleanValue()) {
                a2Var.c(context, (jc5.c) ((oh5.n) f254822e).getValue(), str3, false);
            }
            if (((Boolean) ((oh5.n) f254830m).getValue()).booleanValue()) {
                a2Var.c(context, (jc5.b) ((oh5.n) f254823f).getValue(), str4, false);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanDebugUtil", e16, "initQBarModelFile", new Object[0]);
        }
    }

    public static final int e() {
        return ((Boolean) ((oh5.n) f254827j).getValue()).booleanValue() ? 1 : 0;
    }

    public static final void f() throws Throwable {
        g();
        ArrayList arrayList = f254825h;
        arrayList.add(wc5.a.f390541c);
        arrayList.add(wc5.a.f390543e);
        arrayList.add(wc5.a.f390546h);
        arrayList.add(wc5.a.f390549k);
        a(null);
        ((rd5.t0) rd5.t0.f344539d).g(q1.f255023d);
    }

    public static final void g() {
        if (((Boolean) ((oh5.n) f254827j).getValue()).booleanValue()) {
            wc5.a.f390550l = 1;
            Log.i("ScanUtil", "setQbarBackend:1");
            wc5.a.f390552n = true;
            Log.i("ScanUtil", "setQBarOptDet :true");
            wc5.a.f390551m = true;
            Log.i("ScanUtil", "setQBarOptSr :true");
            wc5.a.f390553o = true;
            Log.i("ScanUtil", "setQbarOptLibdmtx :true");
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ((jc5.a) ((oh5.n) f254820c).getValue()).getClass();
            wc5.a.f390540b = "V1.8.0.26";
            wc5.a.f390541c = "";
            Log.i("ScanUtil", "setDetectModelVersion %s", "V1.8.0.26");
            String str = wc5.a.f390540b;
            if (str == null || str.isEmpty()) {
                Log.e("ScanUtil", "setDetectModelVersion invalid version: %s", "V1.8.0.26");
            } else {
                String strB = wc5.a.b(context);
                if (strB != null && !strB.isEmpty()) {
                    wc5.a.f390541c = strB + wc5.a.f390540b.toUpperCase() + "/qbar_detect.xnet";
                }
            }
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ((jc5.d) ((oh5.n) f254821d).getValue()).getClass();
            wc5.a.f390542d = "V1.1.0.26";
            wc5.a.f390543e = "";
            Log.i("ScanUtil", "setSRModelVersion %s", "V1.1.0.26");
            String str2 = wc5.a.f390542d;
            if (str2 == null || str2.isEmpty()) {
                Log.e("ScanUtil", "setSRModelVersion invalid version: %s", "V1.1.0.26");
            } else {
                String strB2 = wc5.a.b(context2);
                if (strB2 != null && !strB2.isEmpty()) {
                    wc5.a.f390543e = strB2 + wc5.a.f390542d.toUpperCase() + "/qbar_sr.xnet";
                }
            }
            boolean zBooleanValue = ((Boolean) ((oh5.n) f254829l).getValue()).booleanValue();
            wc5.a.f390544f = zBooleanValue;
            Log.i("ScanUtil", "setEnableSeg:" + zBooleanValue);
            Context context3 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ((jc5.c) ((oh5.n) f254822e).getValue()).getClass();
            wc5.a.f390545g = "V1.1.0.26";
            wc5.a.f390546h = "";
            Log.i("ScanUtil", "setSegmentationModelVersion %s", "V1.1.0.26");
            String str3 = wc5.a.f390545g;
            if (str3 == null || str3.isEmpty()) {
                Log.e("ScanUtil", "setSegmentationModelVersion invalid version: %s", wc5.a.f390545g);
            } else {
                String strB3 = wc5.a.b(context3);
                if (strB3 != null && !strB3.isEmpty()) {
                    wc5.a.f390546h = strB3 + wc5.a.f390545g.toUpperCase() + "/qbar_seg.xnet";
                }
            }
            boolean zBooleanValue2 = ((Boolean) ((oh5.n) f254824g).getValue()).booleanValue();
            wc5.a.f390554p = zBooleanValue2;
            Log.i("ScanUtil", "setDetectModelUseFp16:" + zBooleanValue2);
            boolean zBooleanValue3 = ((Boolean) ((oh5.n) f254830m).getValue()).booleanValue();
            wc5.a.f390547i = zBooleanValue3;
            Log.i("ScanUtil", "setEnableReverseCls:" + zBooleanValue3);
            Context context4 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ((jc5.b) ((oh5.n) f254823f).getValue()).getClass();
            wc5.a.f390548j = "V1.0";
            wc5.a.f390549k = "";
            Log.i("ScanUtil", "setReverseClsModelVersion %s", "V1.0");
            String str4 = wc5.a.f390548j;
            if (str4 == null || str4.isEmpty()) {
                Log.e("ScanUtil", "setReverseClsModelVersion invalid version: %s", wc5.a.f390548j);
            } else {
                String strB4 = wc5.a.b(context4);
                if (strB4 != null && !strB4.isEmpty()) {
                    wc5.a.f390549k = strB4 + wc5.a.f390548j.toUpperCase() + "/qbar_reverse_cls.xnet";
                }
            }
            f254826i = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0029 A[Catch: Exception -> 0x0023, TryCatch #0 {Exception -> 0x0023, blocks: (B:59:0x001a, B:67:0x0029, B:68:0x002d, B:70:0x0034, B:72:0x005c, B:73:0x005f, B:74:0x0072, B:76:0x007c, B:77:0x007f, B:79:0x0093, B:80:0x0096), top: B:104:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x002d A[Catch: Exception -> 0x0023, TryCatch #0 {Exception -> 0x0023, blocks: (B:59:0x001a, B:67:0x0029, B:68:0x002d, B:70:0x0034, B:72:0x005c, B:73:0x005f, B:74:0x0072, B:76:0x007c, B:77:0x007f, B:79:0x0093, B:80:0x0096), top: B:104:0x001a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(android.content.Context r18, kc5.b r19, java.lang.String r20, boolean r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: go3.a2.c(android.content.Context, kc5.b, java.lang.String, boolean):void");
    }

    public final void d(String str) {
        try {
            if (x8.K0(str)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ScanDebugUtil", "ensureParentDirExists  destFilePath is empty", null);
                return;
            }
            r6 r6VarR = new r6(z7.a(str)).r();
            if (r6VarR == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ScanDebugUtil", "ensureParentDirExists  parentFile == null, destFilePath: ".concat(str), null);
                return;
            }
            if (r6VarR.m() && r6VarR.w()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanDebugUtil", "ensureParentDirExists parentFile is exists: " + r6VarR, null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanDebugUtil", "ensureParentDirExists  do make dir , parentFile: %s, exists : %b, result: %b, isDirectory: %b", r6VarR.o(), Boolean.valueOf(r6VarR.m()), Boolean.valueOf(r6VarR.w()), Boolean.valueOf(r6VarR.H()));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanDebugUtil", e16, "ensureParentDirExists", new Object[0]);
        }
    }
}
