package k03;

import android.content.Context;
import android.os.SystemClock;
import android.view.ViewGroup;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.plugin.lite.logic.p2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import io.flutter.view.TextureRegistry;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import p41.t0;

/* loaded from: classes13.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f285353a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f285354b;

    /* renamed from: c, reason: collision with root package name */
    public final ViewGroup f285355c;

    /* renamed from: d, reason: collision with root package name */
    public Map f285356d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.plugin.lite.api.g f285357e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f285358f;

    /* renamed from: g, reason: collision with root package name */
    public final TextureRegistry f285359g;

    public a(String str, long j16, long j17, Context context, ViewGroup viewGroup, TextureRegistry textureRegistry, Map map, com.tencent.mm.plugin.lite.api.g gVar) {
        this.f285358f = true;
        m2.j("MicroMsg.LiteAppCameraHelper", "LiteAppCameraHelper create appId:%s, appUuid:%d, pageId:%d", str, Long.valueOf(j16), Long.valueOf(j17));
        this.f285353a = str;
        this.f285354b = context;
        this.f285355c = viewGroup;
        this.f285356d = map;
        this.f285357e = gVar;
        this.f285359g = textureRegistry;
        b.e().d(context, str, viewGroup, textureRegistry, this.f285356d, gVar);
        this.f285358f = false;
    }

    public void a(boolean z16) {
        m2.j("MicroMsg.LiteAppCameraHelper", "LiteAppCameraHelper destroyCamera, isDestroyed:%b", Boolean.valueOf(this.f285358f));
        b.e().b(z16);
        this.f285358f = true;
    }

    public void b() {
        m2.j("MicroMsg.LiteAppCameraHelper", "LiteAppCameraHelper initCamera, isDestroyed:%b", Boolean.valueOf(this.f285358f));
        if (this.f285358f && b.e().D) {
            b.e().d(this.f285354b, this.f285353a, this.f285355c, this.f285359g, this.f285356d, this.f285357e);
            this.f285358f = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(java.util.Map r7, com.tencent.mm.plugin.lite.api.g r8) {
        /*
            r6 = this;
            r0 = 0
            java.lang.String r1 = "MicroMsg.LiteAppCameraHelper"
            java.lang.String r2 = "LiteAppCameraHelper setZoom"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            k03.b r0 = k03.b.e()
            r0.getClass()
            java.lang.String r1 = "zoom"
            boolean r2 = r7.containsKey(r1)
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r2 == 0) goto L4a
            java.lang.Object r7 = r7.get(r1)
            boolean r2 = r7 instanceof java.lang.Integer
            if (r2 == 0) goto L29
            java.lang.Integer r7 = (java.lang.Integer) r7
            float r7 = r7.floatValue()
            goto L4b
        L29:
            boolean r2 = r7 instanceof java.lang.Double
            if (r2 == 0) goto L34
            java.lang.Double r7 = (java.lang.Double) r7
            float r7 = r7.floatValue()
            goto L4b
        L34:
            boolean r2 = r7 instanceof java.lang.Float
            if (r2 == 0) goto L3f
            java.lang.Float r7 = (java.lang.Float) r7
            float r7 = r7.floatValue()
            goto L4b
        L3f:
            boolean r2 = r7 instanceof java.lang.String
            if (r2 == 0) goto L4a
            java.lang.String r7 = (java.lang.String) r7
            float r7 = java.lang.Float.parseFloat(r7)
            goto L4b
        L4a:
            r7 = r3
        L4b:
            java.lang.Float r2 = java.lang.Float.valueOf(r7)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r4 = "MicroMsg.LiteAppCameraManager"
            java.lang.String r5 = "LiteAppCamera setZoom: %f"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r5, r2)
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            com.tencent.mm.plugin.mmsight.api.MMSightRecordView r4 = r0.f285370j
            if (r4 == 0) goto L9f
            int r3 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r3 >= 0) goto L72
            java.lang.Float r7 = java.lang.Float.valueOf(r7)
            r2.put(r1, r7)
            r8.c(r2)
            goto Laa
        L72:
            r3 = 1092616192(0x41200000, float:10.0)
            float r7 = r7 * r3
            int r7 = java.lang.Math.round(r7)
            float r7 = (float) r7
            float r7 = r7 / r3
            float r3 = r0.f285376p
            int r4 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r4 <= 0) goto L82
            r7 = r3
        L82:
            com.tencent.mm.plugin.mmsight.api.MMSightRecordView r3 = r0.f285370j
            boolean r3 = r3.e(r7)
            if (r3 != 0) goto L94
            r3 = 0
            int r3 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r3 <= 0) goto L94
            r3 = 1036831949(0x3dcccccd, float:0.1)
            float r7 = r7 - r3
            goto L82
        L94:
            java.lang.Float r7 = java.lang.Float.valueOf(r7)
            r2.put(r1, r7)
            r8.c(r2)
            goto Laa
        L9f:
            java.lang.String r7 = "error"
            java.lang.String r0 = "view is null"
            r2.put(r7, r0)
            r8.c(r2)
        Laa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k03.a.c(java.util.Map, com.tencent.mm.plugin.lite.api.g):void");
    }

    public void d(Map map, com.tencent.mm.plugin.lite.api.g gVar) {
        m2.j("MicroMsg.LiteAppCameraHelper", "LiteAppCameraHelper takePhoto", null);
        b bVarE = b.e();
        bVarE.getClass();
        m2.j("MicroMsg.LiteAppCameraManager", "LiteAppCamera takePhoto", null);
        HashMap map2 = new HashMap();
        if (bVarE.f285370j == null) {
            m2.j("MicroMsg.LiteAppCameraManager", "recordView is null", null);
            map2.put("error", "recordView is null");
            gVar.d(map2);
            return;
        }
        if (bVarE.f285378r == 2) {
            m2.j("MicroMsg.LiteAppCameraManager", "camera is recording, can not takePhoto", null);
            map2.put("error", "camera is recording");
            gVar.d(map2);
            return;
        }
        if (!bVarE.f285379s) {
            long j16 = bVarE.f285381u;
            boolean z16 = x8.f182599a;
            if (SystemClock.elapsedRealtime() - j16 >= 100) {
                if (!bVarE.f285375o) {
                    m2.j("MicroMsg.LiteAppCameraManager", "take photo err, isn't init done", null);
                    map2.put("error", "camera has not initDone");
                    gVar.d(map2);
                    return;
                }
                bVarE.f285381u = SystemClock.elapsedRealtime();
                bVarE.f285379s = true;
                bVarE.f285378r = 3;
                if (map.containsKey("quality")) {
                    Object obj = map.get("quality");
                    if (obj instanceof String) {
                        bVarE.f285367g = (String) obj;
                    } else if (obj instanceof Integer) {
                        bVarE.f285367g = Integer.toString(((Integer) obj).intValue());
                    } else if (obj instanceof Float) {
                        bVarE.f285367g = Float.toString(((Float) obj).floatValue());
                    } else if (obj instanceof Double) {
                        bVarE.f285367g = Double.toString(((Double) obj).doubleValue());
                    }
                }
                if (map.containsKey("selfieMirror")) {
                    bVarE.f285383w = ((Boolean) map.get("selfieMirror")).booleanValue();
                }
                String str = bVarE.f285371k;
                if (str == null || str.isEmpty()) {
                    String str2 = p2.e(bVarE.f285363c, null, null) + "LiteAppCamera";
                    bVarE.f285371k = str2;
                    z7 z7VarA = z7.a(str2);
                    String str3 = z7VarA.f199965f;
                    if (str3 != null) {
                        String strK = e8.k(str3, false, false);
                        if (!str3.equals(strK)) {
                            z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                        }
                    }
                    b3 b3Var = a3.f199467a;
                    z2 z2VarO = b3Var.o(z7VarA, null);
                    if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
                        z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
                        if (z2VarO2.a()) {
                            z2VarO2.f199952a.t(z2VarO2.f199953b);
                        }
                    }
                }
                String str4 = bVarE.f285371k + "/" + String.format("%s%d.%s", "capture", Long.valueOf(System.currentTimeMillis()), "jpg");
                bVarE.f285372l = str4;
                ((HashSet) bVarE.C).add(str4);
                bVarE.f285370j.j(new j(bVarE, map2, gVar), "on".equals(bVarE.f285365e));
                return;
            }
        }
        m2.j("MicroMsg.LiteAppCameraManager", "not the right time to take photo", null);
        map2.put("error", "is taking photo now");
        gVar.d(map2);
    }

    public void e(Map map) {
        m2.j("MicroMsg.LiteAppCameraHelper", "LiteAppCameraHelper updateCamera, isDestroyed:%b", Boolean.valueOf(this.f285358f));
        if (b.e().D) {
            if (map.get("width").toString().equals(this.f285356d.get("width").toString()) && map.get("height").toString().equals(this.f285356d.get("height").toString())) {
                b bVarE = b.e();
                if (bVarE.f285370j != null) {
                    m2.j("MicroMsg.LiteAppCameraManager", t0.NAME, null);
                    if (!bVarE.f285364d.equals(map.get(V2TXJSAdapterConstants.PUSHER_KEY_DEVICE_POSITION).toString())) {
                        bVarE.f285370j.i();
                    }
                    bVarE.f(map);
                    bVarE.l();
                    bVarE.h();
                    if (bVarE.G) {
                        bVarE.f285362b.setOnTouchListener(new i(bVarE));
                    } else {
                        bVarE.f285362b.setOnTouchListener(new h(bVarE));
                    }
                }
            } else {
                b.e().b(false);
                b.e().d(this.f285354b, this.f285353a, this.f285355c, this.f285359g, map, this.f285357e);
                this.f285358f = false;
            }
            this.f285356d = map;
        }
    }
}
