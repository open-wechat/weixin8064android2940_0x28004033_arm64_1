package r03;

import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.websocket.WcWss;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingQueue;
import oh5.u;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import tq4.lf;

/* loaded from: classes8.dex */
public final class n implements com.tencent.mm.plugin.lite.e {

    /* renamed from: b */
    public static oh5.l f341304b;

    /* renamed from: d */
    public static boolean f341306d;

    /* renamed from: e */
    public static boolean f341307e;

    /* renamed from: f */
    public static fa5.f f341308f;

    /* renamed from: g */
    public static long f341309g;

    /* renamed from: a */
    public static final n f341303a = new n();

    /* renamed from: c */
    public static final LinkedBlockingQueue f341305c = new LinkedBlockingQueue();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(r03.n r10, byte[] r11) throws org.json.JSONException {
        /*
            r10.getClass()
            java.lang.String r0 = new java.lang.String
            java.nio.charset.Charset r1 = wk5.c.f393260a
            r0.<init>(r11, r1)
            java.lang.String r11 = "recv "
            java.lang.String r11 = r11.concat(r0)
            java.lang.String r1 = "LiteAppTestService"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r11, r2)
            org.json.JSONArray r11 = new org.json.JSONArray
            r11.<init>(r0)
            int r0 = r11.length()
            r3 = 0
            r4 = r3
        L21:
            if (r4 >= r0) goto Lb7
            org.json.JSONObject r5 = r11.getJSONObject(r4)
            java.lang.String r6 = "cmd"
            boolean r7 = r5.has(r6)
            if (r7 != 0) goto L31
            goto Lb3
        L31:
            java.lang.String r6 = r5.getString(r6)
            java.lang.String r7 = "noop"
            boolean r7 = kotlin.jvm.internal.o.b(r7, r6)
            r8 = 1
            java.lang.String r9 = ""
            if (r7 == 0) goto L45
            r10.c(r5, r8, r9)
            goto Lb3
        L45:
            kotlin.jvm.internal.o.d(r6)
            java.lang.String r7 = "debug."
            boolean r7 = wk5.i0.w(r6, r7, r3)
            if (r7 == 0) goto L5b
            java.lang.String r6 = r5.toString()
            com.tencent.mm.plugin.lite.LiteAppCenter.onRecvDebugMsg(r6)
            r10.c(r5, r8, r9)
            goto Lb3
        L5b:
            int r7 = r6.hashCode()
            java.util.concurrent.LinkedBlockingQueue r8 = r03.n.f341305c
            switch(r7) {
                case -1335458389: goto L9b;
                case 94756344: goto L89;
                case 109757538: goto L77;
                case 1427818632: goto L65;
                default: goto L64;
            }
        L64:
            goto Lad
        L65:
            java.lang.String r7 = "download"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L6e
            goto Lad
        L6e:
            r03.h r7 = new r03.h
            r7.<init>(r6, r5)
            r8.add(r7)
            goto Lb3
        L77:
            java.lang.String r7 = "start"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L80
            goto Lad
        L80:
            r03.r r7 = new r03.r
            r7.<init>(r6, r5)
            r8.add(r7)
            goto Lb3
        L89:
            java.lang.String r7 = "close"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L92
            goto Lad
        L92:
            r03.b r7 = new r03.b
            r7.<init>(r6, r5)
            r8.add(r7)
            goto Lb3
        L9b:
            java.lang.String r7 = "delete"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto La4
            goto Lad
        La4:
            r03.d r7 = new r03.d
            r7.<init>(r6, r5)
            r8.add(r7)
            goto Lb3
        Lad:
            java.lang.String r5 = "unknown cmd %cmd"
            com.tencent.mm.sdk.platformtools.m2.s(r1, r5, r2)
        Lb3:
            int r4 = r4 + 1
            goto L21
        Lb7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r03.n.a(r03.n, byte[]):void");
    }

    public static final void b(n nVar) throws JSONException {
        nVar.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cmd", APMidasPluginInfo.LAUNCH_INTERFACE_INIT);
        String hexString = Integer.toHexString(lf.f366626g);
        kotlin.jvm.internal.o.f(hexString, "toHexString(...)");
        Locale ROOT = Locale.ROOT;
        kotlin.jvm.internal.o.f(ROOT, "ROOT");
        String upperCase = hexString.toUpperCase(ROOT);
        kotlin.jvm.internal.o.f(upperCase, "toUpperCase(...)");
        jSONObject.put("clientVersion", "0x".concat(upperCase));
        if (j1.a()) {
            jSONObject.put("uin", new u(j1.b().h()));
        } else {
            m2.s("LiteAppTestService", "acc not ready", null);
            jSONObject.put("uin", 0);
        }
        j jVar = j.f341300a;
        String str = z.f182616a;
        String BUILD_TAG = vj0.a.f383346f;
        kotlin.jvm.internal.o.f(BUILD_TAG, "BUILD_TAG");
        jSONObject.put("tag", jVar.a(str, BUILD_TAG));
        String str2 = z.f182618c;
        String TIME = vj0.a.f383345e;
        kotlin.jvm.internal.o.f(TIME, "TIME");
        jSONObject.put("time", jVar.a(str2, TIME));
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        m2.j("LiteAppTestService", "send data: ".concat(string), null);
        nVar.d(string);
    }

    public final void c(JSONObject cmd, boolean z16, String errMsg) throws JSONException {
        kotlin.jvm.internal.o.g(cmd, "cmd");
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cmd", "result");
        jSONObject.put("opcmd", cmd);
        jSONObject.put("result", z16);
        jSONObject.put("errMsg", errMsg);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        m2.j("LiteAppTestService", "send data: ".concat(string), null);
        d(string);
    }

    public final void d(String message) {
        if (f341307e) {
            m2.j("LiteAppTestService", "websocket sendStr: " + message + ": connectId : " + f341309g, null);
            fa5.f fVar = f341308f;
            if (fVar != null) {
                long j16 = f341309g;
                kotlin.jvm.internal.o.g(message, "message");
                fVar.f227652b.sendTextMessage(j16, message);
                return;
            }
            return;
        }
        oh5.l lVar = f341304b;
        if (lVar == null) {
            m2.s("LiteAppTestService", "no socket", null);
            return;
        }
        kotlin.jvm.internal.o.d(lVar);
        String str = (String) lVar.f319907d;
        oh5.l lVar2 = f341304b;
        kotlin.jvm.internal.o.d(lVar2);
        int iIntValue = ((Number) lVar2.f319908e).intValue();
        byte[] bytes = message.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        WcWss.sendBuffer(str, iIntValue, bytes, true);
    }
}
