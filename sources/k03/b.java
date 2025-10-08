package k03;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.Size;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.R;
import com.tencent.mm.plugin.lite.logic.p2;
import com.tencent.mm.plugin.mmsight.api.MMSightRecordView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import io.flutter.view.TextureRegistry;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import pp4.b0;
import pp4.u;
import rd5.t0;
import rd5.u0;
import tw4.e1;
import zc1.z;

/* loaded from: classes13.dex */
public class b {

    /* renamed from: J, reason: collision with root package name */
    public static b f285360J;
    public static final Object K = new Object();
    public Map A;
    public com.tencent.mm.plugin.lite.api.g B;
    public View E;
    public TextureView F;
    public Size H;

    /* renamed from: a, reason: collision with root package name */
    public Context f285361a;

    /* renamed from: b, reason: collision with root package name */
    public ViewGroup f285362b;

    /* renamed from: c, reason: collision with root package name */
    public String f285363c;

    /* renamed from: j, reason: collision with root package name */
    public MMSightRecordView f285370j;

    /* renamed from: k, reason: collision with root package name */
    public String f285371k;

    /* renamed from: l, reason: collision with root package name */
    public String f285372l;

    /* renamed from: m, reason: collision with root package name */
    public String f285373m;

    /* renamed from: n, reason: collision with root package name */
    public String f285374n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f285375o;

    /* renamed from: p, reason: collision with root package name */
    public float f285376p;

    /* renamed from: d, reason: collision with root package name */
    public String f285364d = "back";

    /* renamed from: e, reason: collision with root package name */
    public String f285365e = "auto";

    /* renamed from: f, reason: collision with root package name */
    public String f285366f = oa.b.MEDIUM;

    /* renamed from: g, reason: collision with root package name */
    public String f285367g = "normal";

    /* renamed from: h, reason: collision with root package name */
    public int f285368h = 1080;

    /* renamed from: i, reason: collision with root package name */
    public int f285369i = 1920;

    /* renamed from: q, reason: collision with root package name */
    public boolean f285377q = false;

    /* renamed from: r, reason: collision with root package name */
    public int f285378r = -1;

    /* renamed from: s, reason: collision with root package name */
    public boolean f285379s = false;

    /* renamed from: t, reason: collision with root package name */
    public boolean f285380t = false;

    /* renamed from: u, reason: collision with root package name */
    public long f285381u = -1;

    /* renamed from: v, reason: collision with root package name */
    public long f285382v = -1;

    /* renamed from: w, reason: collision with root package name */
    public boolean f285383w = true;

    /* renamed from: x, reason: collision with root package name */
    public long f285384x = 30;

    /* renamed from: y, reason: collision with root package name */
    public de5.c f285385y = null;

    /* renamed from: z, reason: collision with root package name */
    public boolean f285386z = false;
    public final Set C = new HashSet();
    public boolean D = true;
    public boolean G = false;
    public boolean I = false;

    public static void a(b bVar, String str, com.tencent.mm.plugin.lite.api.g gVar) {
        bVar.getClass();
        HashMap map = new HashMap();
        if (x8.K0(str)) {
            map.put("error", "stopRecord file not exist");
            gVar.a(map);
            return;
        }
        ((e50.i) ((f50.l) n0.c(f50.l.class))).getClass();
        bVar.c(s63.d.p(str), bVar.f285374n);
        bVar.f285373m = str;
        map.put("tempThumbPath", bVar.f285374n);
        map.put("tempVideoPath", bVar.f285373m);
        map.put("timeout", Boolean.valueOf(bVar.I));
        if (bVar.I) {
            gVar.e(map);
        } else {
            gVar.a(map);
        }
        m2.j("MicroMsg.LiteAppCameraManager", "tempThumbPath:%s", bVar.f285374n);
        m2.j("MicroMsg.LiteAppCameraManager", "tempVideoPath:%s", bVar.f285373m);
        m2.j("MicroMsg.LiteAppCameraManager", "timeout:%s", Boolean.valueOf(bVar.I));
        HashSet hashSet = (HashSet) bVar.C;
        hashSet.add(bVar.f285373m);
        hashSet.add(bVar.f285374n);
    }

    public static b e() {
        b bVar;
        synchronized (K) {
            if (f285360J == null) {
                f285360J = new b();
                ((n90.e) ((com.tencent.mm.feature.sight.api.n) n0.c(com.tencent.mm.feature.sight.api.n.class))).aa();
            }
            bVar = f285360J;
        }
        return bVar;
    }

    public void b(boolean z16) {
        String str;
        m2.j("MicroMsg.LiteAppCameraManager", "LiteAppCameraManager destroy", null);
        MMSightRecordView mMSightRecordView = this.f285370j;
        if (mMSightRecordView != null) {
            mMSightRecordView.setInitErrorCallback(null);
            this.f285370j.setInitDoneCallback(null);
            wh3.n nVar = (wh3.n) this.f285370j.f140029d;
            wh3.l lVar = nVar.f392116d;
            if (lVar != null) {
                lVar.release();
            }
            nVar.f392125p = null;
            this.f285370j = null;
            if (this.F != null) {
                this.f285362b.removeView(this.E);
                this.F = null;
                this.E = null;
            }
            this.f285378r = -1;
            this.f285376p = 0.0f;
            this.f285377q = false;
            this.f285379s = false;
            this.f285380t = false;
            this.f285383w = true;
            this.f285384x = 30L;
            this.f285385y = null;
            this.f285386z = false;
            this.A = null;
            this.B = null;
            this.D = true;
        }
        this.f285362b = null;
        this.f285361a = null;
        if (!z16 || (str = this.f285371k) == null || str.isEmpty()) {
            return;
        }
        m2.j("MicroMsg.LiteAppCameraManager", "delete temp saved files in :%s", this.f285371k);
        HashSet hashSet = (HashSet) this.C;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (str2 != null && !str2.isEmpty()) {
                r6 r6Var = new r6(z7.a(str2));
                if (r6Var.m()) {
                    r6Var.l();
                }
            }
        }
        hashSet.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c(android.graphics.Bitmap r8, java.lang.String r9) {
        /*
            r7 = this;
            java.lang.String r0 = "MicroMsg.LiteAppCameraManager"
            r1 = 0
            if (r8 == 0) goto L8e
            boolean r2 = r8.isRecycled()
            if (r2 != 0) goto L8e
            r8.getWidth()     // Catch: java.lang.Exception -> L80
            r8.getHeight()     // Catch: java.lang.Exception -> L80
            java.lang.String r2 = "normal"
            java.lang.String r3 = r7.f285367g     // Catch: java.lang.Exception -> L80
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Exception -> L80
            r3 = 1
            if (r2 == 0) goto L1f
            r2 = 44
            goto L57
        L1f:
            java.lang.String r2 = "low"
            java.lang.String r4 = r7.f285367g     // Catch: java.lang.Exception -> L80
            boolean r2 = r2.equals(r4)     // Catch: java.lang.Exception -> L80
            if (r2 == 0) goto L2c
            r2 = 25
            goto L57
        L2c:
            java.lang.String r2 = "original"
            java.lang.String r4 = r7.f285367g     // Catch: java.lang.Exception -> L80
            boolean r2 = r2.equals(r4)     // Catch: java.lang.Exception -> L80
            r4 = 100
            if (r2 == 0) goto L3a
        L38:
            r2 = r4
            goto L57
        L3a:
            java.lang.String r2 = r7.f285367g     // Catch: java.lang.Exception -> L4a
            float r2 = java.lang.Float.parseFloat(r2)     // Catch: java.lang.Exception -> L4a
            r5 = 1120403456(0x42c80000, float:100.0)
            float r2 = r2 * r5
            int r2 = (int) r2
            if (r2 >= 0) goto L47
            r2 = r1
        L47:
            if (r2 <= r4) goto L57
            goto L38
        L4a:
            java.lang.String r2 = "mQuality %s is illegal"
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch: java.lang.Exception -> L80
            java.lang.String r5 = r7.f285367g     // Catch: java.lang.Exception -> L80
            r4[r1] = r5     // Catch: java.lang.Exception -> L80
            com.tencent.mm.sdk.platformtools.m2.e(r0, r2, r4)     // Catch: java.lang.Exception -> L80
            r2 = 90
        L57:
            android.graphics.Bitmap$CompressFormat r4 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: java.lang.Exception -> L80
            com.tencent.mm.sdk.platformtools.x.z0(r8, r2, r4, r9, r3)     // Catch: java.lang.Exception -> L80
            java.lang.String r8 = "bitmap filelenth %s"
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch: java.lang.Exception -> L80
            long r5 = com.tencent.mm.vfs.w6.l(r9)     // Catch: java.lang.Exception -> L80
            java.lang.Long r9 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Exception -> L80
            r4[r1] = r9     // Catch: java.lang.Exception -> L80
            com.tencent.mm.sdk.platformtools.m2.j(r0, r8, r4)     // Catch: java.lang.Exception -> L80
            java.lang.String r8 = "mQuality:%s, quality:%d"
            r9 = 2
            java.lang.Object[] r9 = new java.lang.Object[r9]     // Catch: java.lang.Exception -> L80
            java.lang.String r4 = r7.f285367g     // Catch: java.lang.Exception -> L80
            r9[r1] = r4     // Catch: java.lang.Exception -> L80
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L80
            r9[r3] = r2     // Catch: java.lang.Exception -> L80
            com.tencent.mm.sdk.platformtools.m2.j(r0, r8, r9)     // Catch: java.lang.Exception -> L80
            return r3
        L80:
            r8 = move-exception
            java.lang.String r8 = r8.getMessage()
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            java.lang.String r9 = "error for saveBitmapToImage %s"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r9, r8)
        L8e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: k03.b.c(android.graphics.Bitmap, java.lang.String):boolean");
    }

    public void d(final Context context, String str, ViewGroup viewGroup, TextureRegistry textureRegistry, Map map, final com.tencent.mm.plugin.lite.api.g gVar) {
        int width;
        int height;
        ((n90.e) ((com.tencent.mm.feature.sight.api.n) n0.c(com.tencent.mm.feature.sight.api.n.class))).aa();
        this.f285362b = viewGroup;
        this.f285361a = context;
        this.f285363c = str;
        f(map);
        Context context2 = this.f285361a;
        if (context2 instanceof Activity) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((Activity) this.f285361a).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            width = displayMetrics.widthPixels;
            height = displayMetrics.heightPixels;
        } else {
            Display defaultDisplay = ((WindowManager) context2.getSystemService("window")).getDefaultDisplay();
            width = defaultDisplay.getWidth();
            height = defaultDisplay.getHeight();
        }
        this.H = new Size(width, height);
        if (!((g70.f) ((h70.j) n0.c(h70.j.class))).fa(context, "android.permission.CAMERA", 16, "", "", new b0() { // from class: k03.b$$b
            @Override // pp4.b0
            public final void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
                b bVar = this.f285391a;
                bVar.getClass();
                int i17 = iArr[0];
                if (i17 == 0) {
                    if (i17 == 0) {
                        m2.j("MicroMsg.LiteAppCameraManager", "get camera permission granted", null);
                    }
                } else {
                    final Context context3 = context;
                    e1.B(context3, context3.getString(R.string.mbo), context3.getString(R.string.mbm), context3.getString(R.string.mbp), context3.getString(R.string.mbl), false, new DialogInterface.OnClickListener() { // from class: k03.b$$c
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i18) {
                            dialogInterface.dismiss();
                            ((g70.f) ((h70.j) n0.c(h70.j.class))).getClass();
                            u.g(context3);
                        }
                    }, new b$$d());
                    HashMap map2 = new HashMap();
                    map2.put("error", "camera permission denied");
                    gVar.f(map2);
                    bVar.D = false;
                }
            }
        })) {
            m2.j("MicroMsg.LiteAppCameraManager", "do not have camera permission", null);
            return;
        }
        m2.j("MicroMsg.LiteAppCameraManager", "initalizeCamera", null);
        i();
        if (this.f285370j == null) {
            SurfaceTexture surfaceTexture = textureRegistry.createSurfaceTexture().surfaceTexture();
            this.f285370j = new MMSightRecordView(a3.f181960a, new Surface(surfaceTexture), this.f285368h, this.f285369i);
            View viewInflate = LayoutInflater.from(this.f285361a).inflate(R.layout.f45259dv0, (ViewGroup) null);
            this.E = viewInflate;
            TextureView textureView = (TextureView) viewInflate.findViewById(R.id.o5m);
            this.F = textureView;
            textureView.setSurfaceTexture(surfaceTexture);
            this.f285362b.addView(this.E);
        }
        if (!this.G) {
            this.f285362b.setOnTouchListener(new e(this));
        }
        this.f285375o = false;
        l();
        ((wh3.n) this.f285370j.f140029d).getClass();
        m2.j("MicroMsg.AppRecordViewImpl", "set34PreviewVideoSize", null);
        this.f285370j.setDisplayRatio((this.f285368h * 1.0f) / this.f285369i);
        this.f285370j.setPreviewMode(1);
        this.f285370j.d(600000, 4800000, 30, 64000, 44100);
        this.f285370j.setVideoFilePath(this.f285373m);
        this.f285370j.setClipPictureSize(true);
        this.f285370j.setClipVideoSize(true);
        this.f285370j.setDisplayScreenSize(this.H);
        this.f285370j.setUseBackCamera("back".equals(this.f285364d));
        this.f285370j.setInitErrorCallback(new f(this, gVar));
        this.f285370j.setInitDoneCallback(new g(this, gVar));
        this.f285370j.f();
        this.f285370j.f140029d.getClass();
        this.f285378r = 1;
    }

    public void f(Map map) {
        if (map.containsKey("width")) {
            this.f285368h = z.c((int) Math.round(Double.parseDouble(map.get("width").toString())));
        }
        if (map.containsKey("height")) {
            this.f285369i = z.c((int) Math.round(Double.parseDouble(map.get("height").toString())));
        }
        if (map.containsKey(TPReportKeys.Common.COMMON_DEVICE_RESOLUTION)) {
            this.f285366f = map.get(TPReportKeys.Common.COMMON_DEVICE_RESOLUTION).toString();
        }
        if (map.containsKey(V2TXJSAdapterConstants.PUSHER_KEY_DEVICE_POSITION)) {
            this.f285364d = map.get(V2TXJSAdapterConstants.PUSHER_KEY_DEVICE_POSITION).toString();
        }
        if (map.containsKey("flash")) {
            this.f285365e = map.get("flash").toString();
        }
        if (map.containsKey("forbidGesture")) {
            Object obj = map.get("forbidGesture");
            if (obj instanceof Boolean) {
                this.G = ((Boolean) obj).booleanValue();
            }
        }
    }

    public void g(Map map, com.tencent.mm.plugin.lite.api.g gVar) {
        m2.j("MicroMsg.LiteAppCameraManager", "LiteAppCamera stopRecord", null);
        HashMap map2 = new HashMap();
        if (this.f285370j == null) {
            m2.j("MicroMsg.LiteAppCameraManager", "recordView is null", null);
            map2.put("error", "recordView is null");
            gVar.a(map2);
            return;
        }
        if (this.f285378r == 2) {
            if (this.f285380t) {
                m2.j("MicroMsg.LiteAppCameraManager", "recordView is IsStopping", null);
                map2.put("error", "is IsStopping");
                gVar.a(map2);
                return;
            } else {
                if (map.containsKey("compressed")) {
                    this.f285377q = ((Boolean) map.get("compressed")).booleanValue();
                }
                this.f285380t = true;
                this.f285370j.h(new m(this, map2, gVar));
                return;
            }
        }
        if (!this.I) {
            m2.s("MicroMsg.LiteAppCameraManager", "stopRecord is not recording", null);
            map2.put("error", "is not recording, can not stop");
            gVar.a(map2);
        } else {
            m2.s("MicroMsg.LiteAppCameraManager", "has timeout just return path", null);
            map2.put("tempThumbPath", this.f285374n);
            map2.put("tempVideoPath", this.f285373m);
            map2.put("timeout", Boolean.TRUE);
            gVar.a(map2);
            this.I = false;
        }
    }

    public final void h() {
        String str;
        if (this.f285370j == null || (str = this.f285365e) == null) {
            return;
        }
        if (str.equals("auto")) {
            this.f285370j.setFlashMode(3);
            return;
        }
        if (this.f285365e.equals("torch")) {
            this.f285370j.setFlashMode(1);
            return;
        }
        if (!this.f285365e.equals("on")) {
            this.f285370j.setFlashMode(2);
        } else if (this.f285378r == 2 || !this.f285365e.equals("on")) {
            this.f285370j.setFlashMode(1);
        } else {
            this.f285370j.setFlashMode(2);
        }
    }

    public final void i() {
        String str = this.f285371k;
        if (str == null || str.isEmpty()) {
            String str2 = p2.e(this.f285363c, null, null) + "LiteAppCamera";
            this.f285371k = str2;
            z7 z7VarA = z7.a(str2);
            String str3 = z7VarA.f199965f;
            if (str3 != null) {
                String strK = e8.k(str3, false, false);
                if (!str3.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
            if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
                z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, z2VarO);
                if (z2VarO2.a()) {
                    z2VarO2.f199952a.t(z2VarO2.f199953b);
                }
            }
        }
        String str4 = "MicroMsg_" + System.currentTimeMillis();
        this.f285373m = this.f285371k + "/" + str4 + ".mp4";
        this.f285374n = this.f285371k + "/" + str4 + ResourcesUtils.JPG;
        if (w6.k(this.f285373m)) {
            return;
        }
        w6.e(this.f285373m);
    }

    public void j(final Map map, final com.tencent.mm.plugin.lite.api.g gVar) {
        final Context context = this.f285361a;
        if (((g70.f) ((h70.j) n0.c(h70.j.class))).fa(context, "android.permission.RECORD_AUDIO", 80, "", "", new b0() { // from class: k03.b$$a
            @Override // pp4.b0
            public final void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
                b bVar = this.f285387a;
                bVar.getClass();
                int i17 = iArr[0];
                com.tencent.mm.plugin.lite.api.g gVar2 = gVar;
                if (i17 == 0) {
                    m2.j("MicroMsg.LiteAppCameraManager", "get microphone permission granted", null);
                    bVar.f285386z = true;
                    bVar.A = map;
                    bVar.B = gVar2;
                    return;
                }
                final Context context2 = context;
                e1.B(context2, context2.getString(R.string.mbq), context2.getString(R.string.mbn), context2.getString(R.string.mbp), context2.getString(R.string.mbl), false, new DialogInterface.OnClickListener() { // from class: k03.b$$e
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i18) {
                        dialogInterface.dismiss();
                        ((g70.f) ((h70.j) n0.c(h70.j.class))).getClass();
                        u.g(context2);
                    }
                }, new b$$f());
                HashMap map2 = new HashMap();
                map2.put("error", "microPhone permission denied");
                gVar2.e(map2);
                bVar.D = false;
            }
        })) {
            m2.j("MicroMsg.LiteAppCameraManager", "LiteAppCamera startRecord", null);
            HashMap map2 = new HashMap();
            if (this.f285370j == null) {
                m2.j("MicroMsg.LiteAppCameraManager", "recordView is null", null);
                map2.put("error", "recordView is null");
                gVar.e(map2);
                return;
            }
            if (this.f285378r == 2) {
                m2.j("MicroMsg.LiteAppCameraManager", "camera is already recording, can not takePhoto twice", null);
                map2.put("error", "camera is already recording");
                gVar.e(map2);
                return;
            }
            if (!this.f285375o) {
                m2.j("MicroMsg.LiteAppCameraManager", "take photo err, isn't init done", null);
                map2.put("error", "camera has not initDone");
                gVar.e(map2);
                return;
            }
            if (map.containsKey("selfieMirror")) {
                this.f285383w = ((Boolean) map.get("selfieMirror")).booleanValue();
            }
            if (map.containsKey("timeout")) {
                this.f285384x = Long.parseLong(map.get("timeout").toString());
            }
            this.f285370j.g(this.f285383w, false);
            boolean z16 = x8.f182599a;
            this.f285382v = SystemClock.elapsedRealtime();
            this.f285378r = 2;
            u0 u0Var = t0.f344539d;
            k kVar = new k(this, map, gVar);
            long j16 = this.f285384x * 1000;
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            this.f285385y = t0Var.z(kVar, j16, false);
            map2.put("tempThumbPath", this.f285374n);
            map2.put("tempVideoPath", this.f285373m);
            gVar.e(map2);
            this.I = false;
        }
    }

    public void k(Map map, com.tencent.mm.plugin.lite.api.g gVar) {
        de5.c cVar = this.f285385y;
        if (cVar != null) {
            cVar.cancel(false);
        }
        long j16 = this.f285382v;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
        if (jElapsedRealtime >= 1500) {
            g(map, gVar);
            return;
        }
        long j17 = 1500 - jElapsedRealtime;
        m2.j("MicroMsg.LiteAppCameraManager", "stopRecord in %d ms later", Long.valueOf(j17));
        x3.i(new l(this, map, gVar), j17);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l() {
        /*
            r5 = this;
            java.lang.String r0 = r5.f285366f
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            r1 = 720(0x2d0, float:1.009E-42)
            if (r0 != 0) goto L4b
            java.lang.String r0 = r5.f285366f
            int r2 = r0.hashCode()
            r3 = -1078030475(0xffffffffbfbe8f75, float:-1.488753)
            r4 = 1
            if (r2 == r3) goto L35
            r3 = 107348(0x1a354, float:1.50427E-40)
            if (r2 == r3) goto L2b
            r3 = 3202466(0x30dda2, float:4.48761E-39)
            if (r2 == r3) goto L21
            goto L3f
        L21:
            java.lang.String r2 = "high"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L3f
            r0 = 0
            goto L40
        L2b:
            java.lang.String r2 = "low"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L3f
            r0 = r4
            goto L40
        L35:
            java.lang.String r2 = "medium"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L3f
            r0 = 2
            goto L40
        L3f:
            r0 = -1
        L40:
            if (r0 == 0) goto L48
            if (r0 == r4) goto L45
            goto L4b
        L45:
            r0 = 480(0x1e0, float:6.73E-43)
            goto L4a
        L48:
            r0 = 1080(0x438, float:1.513E-42)
        L4a:
            r1 = r0
        L4b:
            com.tencent.mm.plugin.mmsight.api.MMSightRecordView r0 = r5.f285370j
            r0.setPreviewSizeLimit(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k03.b.l():void");
    }
}
