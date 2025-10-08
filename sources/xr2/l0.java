package xr2;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.media.AudioManager;
import android.os.Looper;
import as2.l1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.forcenotify.ui.ForceNotifyShowUI;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.o3;
import dz0.w6;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import nt0.kc;
import org.json.JSONObject;
import pp2.f5;
import r53.i3;
import rg0.j1;
import wq4.a4;
import wq4.r80;

@cv4.b
/* loaded from: classes7.dex */
public final class l0 extends bv4.w implements vr2.e {

    /* renamed from: d */
    public boolean f427254d;

    /* renamed from: f */
    public long f427256f;

    /* renamed from: e */
    public oh5.l f427255e = new oh5.l(0L, "");

    /* renamed from: g */
    public final oh5.g f427257g = oh5.h.a(h0.f427245d);

    /* renamed from: h */
    public final q3 f427258h = new q3(Looper.getMainLooper());

    /* renamed from: i */
    public final ConcurrentLinkedQueue f427259i = new ConcurrentLinkedQueue();

    public static boolean Ba(l0 l0Var, Context context, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
        }
        l0Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        Object systemService = context.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        m2.j("MicroMsg.ForceNotifyService", "isVibrateMode ringMode=" + audioManager.getRingerMode() + " RINGER_MODE_SILENT=0", null);
        return audioManager.getRingerMode() > 0;
    }

    public static boolean ya(l0 l0Var, Context context, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
        }
        l0Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        Object systemService = context.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        m2.j("MicroMsg.ForceNotifyService", "isSilentMode ringMode=" + audioManager.getRingerMode() + " RING_MODE_NORMAL=2", null);
        return audioManager.getRingerMode() != 2;
    }

    public final void Ca(yr2.j info, boolean z16) {
        boolean zE;
        kotlin.jvm.internal.o.g(info, "info");
        if (z16) {
            zr2.a aVar = zr2.a.f447209d;
            aVar.getClass();
            m2.j("MicroMsg.ForceNotifyStorage", "set(" + info.field_ForcePushId + ')', null);
            if (zr2.a.f447210e.d("ForceNotifyData", "UserName", info.convertTo()) >= 0) {
                ConcurrentHashMap concurrentHashMap = zr2.a.f447211f;
                String field_ForcePushId = info.field_ForcePushId;
                kotlin.jvm.internal.o.f(field_ForcePushId, "field_ForcePushId");
                concurrentHashMap.put(field_ForcePushId, info);
                aVar.doNotify();
                String field_ForcePushId2 = info.field_ForcePushId;
                kotlin.jvm.internal.o.f(field_ForcePushId2, "field_ForcePushId");
                mh0.g.f304931a.k(field_ForcePushId2, new mh0.b(field_ForcePushId2, info.field_CreateTime, info.field_ExpiredTime, info.field_Status, info.field_Type));
                zE = true;
            } else {
                zE = false;
            }
        } else {
            Long lValueOf = Long.valueOf(kc.c());
            String field_ForcePushId3 = info.field_ForcePushId;
            this.f427255e = new oh5.l(lValueOf, field_ForcePushId3);
            zr2.a aVar2 = zr2.a.f447209d;
            kotlin.jvm.internal.o.f(field_ForcePushId3, "field_ForcePushId");
            zE = aVar2.e(field_ForcePushId3);
        }
        m2.j("MicroMsg.ForceNotifyService", "[onNewXmlReceived] ret:%s isAdd:%s info:%s", Boolean.valueOf(zE), Boolean.valueOf(z16), info);
    }

    public final void Fa(yr2.o item) {
        kotlin.jvm.internal.o.g(item, "item");
        yr2.n.f438968c.a().a(item);
        ((w6) ((f5) bv4.n0.c(f5.class))).Yg(ah0.v.Y(item.f438973i), item.f438975n, 0, true, false, "", null);
        if (sa()) {
            Na(false);
        } else {
            Pa();
        }
    }

    public yr2.o Ia(String str) {
        String str2;
        String str3 = "";
        Map mapC = da.c(str, "general_string", null);
        if (mapC != null && (str2 = (String) mapC.get(".general_string")) != null) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                String strOptString = jSONObject.optString("feed_id");
                String strOptString2 = jSONObject.optString("nonce_id");
                String strOptString3 = jSONObject.optString("live_id");
                String strOptString4 = jSONObject.optString("force_push_info");
                kotlin.jvm.internal.o.d(strOptString4);
                boolean z16 = true;
                if (strOptString4.length() == 0) {
                    return null;
                }
                JSONObject jSONObject2 = new JSONObject(strOptString4);
                String strOptString5 = jSONObject2.optString("forcePushId");
                String strOptString6 = jSONObject2.optString("userIcon");
                String strOptString7 = jSONObject2.optString("extinfo");
                kotlin.jvm.internal.o.d(strOptString7);
                if (strOptString7.length() != 0) {
                    z16 = false;
                }
                if (z16) {
                    return null;
                }
                JSONObject jSONObject3 = new JSONObject(strOptString7);
                String strOptString8 = jSONObject3.optString("auth_icon_url", "");
                String strOptString9 = jSONObject3.optString("nickname", "");
                String strOptString10 = jSONObject3.optString("notify_wording", "");
                String strOptString11 = jSONObject2.optString("subject");
                String str4 = strOptString11 == null ? "" : strOptString11;
                String strOptString12 = jSONObject2.optString("noticeId");
                if (strOptString12 != null) {
                    str3 = strOptString12;
                }
                m2.j("MicroMsg.ForceNotifyService", "parseLiveForcePushItem forcePushId:" + strOptString5 + ", noticeId:" + str3, null);
                kotlin.jvm.internal.o.d(strOptString5);
                kotlin.jvm.internal.o.d(strOptString6);
                kotlin.jvm.internal.o.d(strOptString9);
                String string = a3.f181960a.getString(R.string.few);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                kotlin.jvm.internal.o.d(strOptString);
                kotlin.jvm.internal.o.d(strOptString3);
                kotlin.jvm.internal.o.d(strOptString2);
                return new yr2.o(strOptString5, strOptString6, strOptString9, string, strOptString, strOptString3, strOptString2, strOptString10, strOptString8, str4, null, str3, null, 0, null);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public void Ka(boolean z16) {
        this.f427254d = z16;
    }

    public void Ma(String str) {
        if (str == null) {
            return;
        }
        if (!w4.s(a3.f181960a)) {
            zr2.a.f447209d.doNotify();
            return;
        }
        a4 a4Var = new a4();
        a4Var.f394422d = str.concat("@wxcontact");
        a4Var.f394423e = 10800;
        ((lv0.f) ((u1) ((i3) j1.s(i3.class))).Fa()).b(new s53.h0(213, a4Var));
        zr2.a aVar = zr2.a.f447209d;
        String ForcePushId = a4Var.f394422d;
        kotlin.jvm.internal.o.f(ForcePushId, "ForcePushId");
        aVar.getClass();
        m2.j("MicroMsg.ForceNotifyStorage", "set(" + str + ", " + ForcePushId + ')', null);
        yr2.j jVar = new yr2.j();
        jVar.field_UserName = str;
        jVar.field_ForcePushId = ForcePushId;
        long jC = kc.c();
        jVar.field_CreateTime = jC;
        jVar.field_ExpiredTime = jC + 10800000;
        boolean z16 = true;
        jVar.field_Status = 1;
        if (zr2.a.f447210e.d("ForceNotifyData", "UserName", jVar.convertTo()) >= 0) {
            ConcurrentHashMap concurrentHashMap = zr2.a.f447211f;
            String field_ForcePushId = jVar.field_ForcePushId;
            kotlin.jvm.internal.o.f(field_ForcePushId, "field_ForcePushId");
            concurrentHashMap.put(field_ForcePushId, jVar);
            aVar.doNotify();
            String field_ForcePushId2 = jVar.field_ForcePushId;
            kotlin.jvm.internal.o.f(field_ForcePushId2, "field_ForcePushId");
            mh0.g.f304931a.k(field_ForcePushId2, new mh0.b(field_ForcePushId2, jVar.field_CreateTime, jVar.field_ExpiredTime, jVar.field_Status, jVar.field_Type));
        } else {
            z16 = false;
        }
        m2.j("MicroMsg.ForceNotifyService", "[setting] " + str + " ret:%s", Boolean.valueOf(z16));
    }

    public final void Na(boolean z16) {
        String strM0 = x8.m0(a3.f181960a);
        m2.j("MicroMsg.ForceNotifyService", "clazzName:ForceNotifyShowUI topActivityName:" + strM0, null);
        if (!z16 && kotlin.jvm.internal.o.b("ForceNotifyShowUI", strM0)) {
            m2.j("MicroMsg.ForceNotifyService", "showNotifyActivity add to pendingQueue", null);
            return;
        }
        m2.j("MicroMsg.ForceNotifyService", "showNotifyActivity first show", null);
        Intent intent = new Intent(a3.f181960a, (Class<?>) ForceNotifyShowUI.class);
        intent.addFlags(268435456);
        m2.j("MicroMsg.ForceNotifyService", "[notifyShow]", null);
        Context context = a3.f181960a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/forcenotify/core/ForceNotifyService", "showNotifyActivity", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/forcenotify/core/ForceNotifyService", "showNotifyActivity", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void Pa() {
        yr2.c cVar = (yr2.c) yr2.n.f438968c.a().f438970a.poll();
        if (cVar != null) {
            as2.n0 n0Var = l1.I;
            n0Var.a().f(cVar);
            n0Var.a().c();
        }
    }

    public void aa(String str, int i16) {
        if (str == null) {
            return;
        }
        if (!w4.s(a3.f181960a)) {
            zr2.a.f447209d.doNotify();
            return;
        }
        r80 r80Var = new r80();
        r80Var.f408850d = str;
        r80Var.f408851e = i16;
        ((lv0.f) ((u1) ((i3) j1.s(i3.class))).Fa()).b(new s53.h0(com.tencent.mm.plugin.appbrand.jsapi.bio.face.b.CTRL_INDEX, r80Var));
        m2.j("MicroMsg.ForceNotifyService", "[delete] ".concat(str), null);
    }

    public long da(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        zr2.a aVar = zr2.a.f447209d;
        String forcePushId = username.concat("@wxcontact");
        aVar.getClass();
        kotlin.jvm.internal.o.g(forcePushId, "forcePushId");
        m2.j("MicroMsg.ForceNotifyStorage", "getExpiredTime(" + forcePushId + ')', null);
        yr2.j jVar = new yr2.j();
        jVar.field_ForcePushId = forcePushId;
        if (aVar.get(jVar, new String[0])) {
            return jVar.field_ExpiredTime;
        }
        return 0L;
    }

    public final ArrayList fa() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        zr2.a.f447209d.getClass();
        m2.j("MicroMsg.ForceNotifyStorage", "getList()", null);
        ArrayList arrayList = new ArrayList();
        o3 o3VarFa = ((u1) ((i3) j1.s(i3.class))).fa();
        Cursor cursorK = zr2.a.f447210e.k("ForceNotifyData", new String[]{"*"}, "ExpiredTime>?", new String[]{String.valueOf(kc.c())}, null, null, "ExpiredTime Desc", 2);
        try {
            cursorK.moveToFirst();
            while (!cursorK.isAfterLast()) {
                yr2.j jVar = new yr2.j();
                jVar.convertFrom(cursorK);
                if (jVar.field_ForcePushId != null) {
                    o3VarFa.m(jVar.field_UserName);
                    arrayList.add(jVar);
                    m2.j("MicroMsg.ForceNotifyStorage", "add List:%s", jVar);
                    ConcurrentHashMap concurrentHashMap = zr2.a.f447211f;
                    String field_ForcePushId = jVar.field_ForcePushId;
                    kotlin.jvm.internal.o.f(field_ForcePushId, "field_ForcePushId");
                    concurrentHashMap.put(field_ForcePushId, jVar);
                }
                cursorK.moveToNext();
            }
            ai5.b.a(cursorK, null);
            return arrayList;
        } finally {
        }
    }

    public final String ga(String str) {
        return ".sysmsg" + str;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean ma(java.lang.String r17) throws java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r16 = this;
            r0 = r17
            java.lang.String r1 = "forcePushId"
            kotlin.jvm.internal.o.g(r0, r1)
            zr2.a r1 = zr2.a.f447209d
            r1.getClass()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "isNeedNotify("
            r1.<init>(r2)
            r1.append(r0)
            r2 = 41
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "MicroMsg.ForceNotifyStorage"
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r3)
            java.util.concurrent.ConcurrentHashMap r1 = zr2.a.f447211f
            boolean r4 = r1.isEmpty()
            r5 = 1
            r6 = 0
            if (r4 != 0) goto L52
            java.lang.Object r4 = r1.get(r0)
            yr2.j r4 = (yr2.j) r4
            if (r4 == 0) goto L52
            long r0 = nt0.kc.a()
            long r2 = r4.field_ExpiredTime
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L43
            r0 = r5
            goto L44
        L43:
            r0 = r6
        L44:
            if (r0 != 0) goto L50
            int r0 = r4.field_Status
            if (r0 != r5) goto L4c
            r0 = r5
            goto L4d
        L4c:
            r0 = r6
        L4d:
            if (r0 == 0) goto L50
            goto La1
        L50:
            r5 = r6
            goto La1
        L52:
            xu4.a0 r7 = zr2.a.f447210e
            java.lang.String r8 = "ForceNotifyData"
            java.lang.String r4 = "*"
            java.lang.String[] r9 = new java.lang.String[]{r4}
            java.lang.String r10 = "ForcePushId=?"
            java.lang.String[] r11 = new java.lang.String[]{r17}
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 2
            android.database.Cursor r4 = r7.k(r8, r9, r10, r11, r12, r13, r14, r15)
            boolean r7 = r4.moveToFirst()     // Catch: java.lang.Throwable -> La7
            if (r7 == 0) goto La3
            yr2.j r7 = new yr2.j     // Catch: java.lang.Throwable -> La7
            r7.<init>()     // Catch: java.lang.Throwable -> La7
            r7.convertFrom(r4)     // Catch: java.lang.Throwable -> La7
            r1.put(r0, r7)     // Catch: java.lang.Throwable -> La7
            java.lang.String r1 = "[isNeedNotify] forcePushId:%s %s"
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r7}     // Catch: java.lang.Throwable -> La7
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r0)     // Catch: java.lang.Throwable -> La7
            long r0 = nt0.kc.a()     // Catch: java.lang.Throwable -> La7
            long r8 = r7.field_ExpiredTime     // Catch: java.lang.Throwable -> La7
            int r0 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r0 < 0) goto L90
            r0 = r5
            goto L91
        L90:
            r0 = r6
        L91:
            if (r0 != 0) goto L9d
            int r0 = r7.field_Status     // Catch: java.lang.Throwable -> La7
            if (r0 != r5) goto L99
            r0 = r5
            goto L9a
        L99:
            r0 = r6
        L9a:
            if (r0 == 0) goto L9d
            goto L9e
        L9d:
            r5 = r6
        L9e:
            ai5.b.a(r4, r3)
        La1:
            r6 = r5
            goto La6
        La3:
            ai5.b.a(r4, r3)
        La6:
            return r6
        La7:
            r0 = move-exception
            r1 = r0
            throw r1     // Catch: java.lang.Throwable -> Laa
        Laa:
            r0 = move-exception
            r2 = r0
            ai5.b.a(r4, r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: xr2.l0.ma(java.lang.String):boolean");
    }

    public final boolean sa() {
        Object systemService = a3.f181960a.getSystemService("keyguard");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
        return ((KeyguardManager) systemService).inKeyguardRestrictedInputMode();
    }
}
