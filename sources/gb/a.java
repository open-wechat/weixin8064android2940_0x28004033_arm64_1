package gb;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONObject;
import q51.x1;

/* loaded from: classes11.dex */
public class a {

    /* renamed from: c, reason: collision with root package name */
    public static final Uri f236990c = Uri.parse("content://com.oplus.fantasywindow.fantasywindowprovider/").buildUpon().appendPath("t_server").build();

    /* renamed from: a, reason: collision with root package name */
    public final Context f236991a;

    /* renamed from: b, reason: collision with root package name */
    public b f236992b;

    /* JADX WARN: Removed duplicated region for block: B:18:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public a(android.content.Context r9) throws java.lang.Throwable {
        /*
            r8 = this;
            r8.<init>()
            r0 = 0
            r8.f236991a = r0
            r8.f236992b = r0
            r8.f236991a = r9
            android.content.Context r9 = r8.f236991a
            java.lang.String r3 = "provide_function = \"parallelwindow\""
            r6 = 1
            r7 = 0
            android.content.ContentResolver r0 = r9.getContentResolver()     // Catch: java.lang.Exception -> L47
            android.net.Uri r1 = gb.a.f236990c     // Catch: java.lang.Exception -> L47
            r2 = 0
            r4 = 0
            r5 = 0
            android.database.Cursor r0 = r0.query(r1, r2, r3, r4, r5)     // Catch: java.lang.Exception -> L47
            if (r0 == 0) goto L3e
            boolean r1 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L33
            if (r1 == 0) goto L3e
            java.lang.String r1 = "service_name"
            int r1 = r0.getColumnIndex(r1)     // Catch: java.lang.Throwable -> L30
            r0.getString(r1)     // Catch: java.lang.Throwable -> L30
            r2 = r6
            goto L3f
        L30:
            r1 = move-exception
            r2 = r6
            goto L35
        L33:
            r1 = move-exception
            r2 = r7
        L35:
            r0.close()     // Catch: java.lang.Throwable -> L39
            goto L3d
        L39:
            r0 = move-exception
            r1.addSuppressed(r0)     // Catch: java.lang.Exception -> L45
        L3d:
            throw r1     // Catch: java.lang.Exception -> L45
        L3e:
            r2 = r7
        L3f:
            if (r0 == 0) goto L4c
            r0.close()     // Catch: java.lang.Exception -> L45
            goto L4c
        L45:
            r0 = move-exception
            goto L49
        L47:
            r0 = move-exception
            r2 = r7
        L49:
            r0.getMessage()
        L4c:
            if (r2 == 0) goto Lb4
            gb.b r0 = r8.f236992b
            if (r0 != 0) goto Lb4
            gb.b r0 = new gb.b
            r0.<init>(r9)
            r8.f236992b = r0
            java.lang.Object r9 = r0.f236994b
            java.lang.String r1 = "com.oplus.compactwindow.OplusCompactWindowManager"
            if (r9 != 0) goto L7b
            java.lang.Class r9 = java.lang.Class.forName(r1)     // Catch: java.lang.Exception -> L77
            java.lang.String r2 = "getInstance"
            java.lang.Class[] r3 = new java.lang.Class[r7]     // Catch: java.lang.Exception -> L77
            java.lang.reflect.Method r2 = r9.getDeclaredMethod(r2, r3)     // Catch: java.lang.Exception -> L77
            r2.setAccessible(r6)     // Catch: java.lang.Exception -> L77
            java.lang.Object[] r3 = new java.lang.Object[r7]     // Catch: java.lang.Exception -> L77
            java.lang.Object r9 = r2.invoke(r9, r3)     // Catch: java.lang.Exception -> L77
            r0.f236994b = r9     // Catch: java.lang.Exception -> L77
            goto L7b
        L77:
            r9 = move-exception
            r9.toString()
        L7b:
            java.lang.Class<java.lang.String> r9 = java.lang.String.class
            java.lang.reflect.Method r2 = r0.f236995c
            if (r2 != 0) goto La4
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Exception -> La0
            java.lang.String r2 = "invokeSync"
            r3 = 4
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch: java.lang.Exception -> La0
            r3[r7] = r9     // Catch: java.lang.Exception -> La0
            r3[r6] = r9     // Catch: java.lang.Exception -> La0
            r4 = 2
            r3[r4] = r9     // Catch: java.lang.Exception -> La0
            java.lang.Class<android.os.Bundle> r9 = android.os.Bundle.class
            r4 = 3
            r3[r4] = r9     // Catch: java.lang.Exception -> La0
            java.lang.reflect.Method r9 = r1.getDeclaredMethod(r2, r3)     // Catch: java.lang.Exception -> La0
            r0.f236995c = r9     // Catch: java.lang.Exception -> La0
            r9.setAccessible(r6)     // Catch: java.lang.Exception -> La0
            goto La4
        La0:
            r9 = move-exception
            r9.toString()
        La4:
            java.lang.Object r9 = r0.f236994b
            if (r9 == 0) goto Lad
            java.lang.reflect.Method r9 = r0.f236995c
            if (r9 == 0) goto Lad
            goto Lae
        Lad:
            r6 = r7
        Lae:
            r0.f236996d = r6
            gb.b r9 = r8.f236992b
            boolean r9 = r9.f236996d
        Lb4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gb.a.<init>(android.content.Context):void");
    }

    public hb.a a(String str, String str2, JSONObject jSONObject, Bundle bundle) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Exception e16;
        if (str == null || str2 == null) {
            return new hb.a(522, new Bundle());
        }
        b bVar = this.f236992b;
        String packageName = this.f236991a.getPackageName();
        bVar.getClass();
        String str3 = jSONObject == null ? new String() : jSONObject.toString();
        boolean z16 = bVar.f236996d;
        int i16 = x1.CTRL_INDEX;
        if (!z16) {
            hb.a aVar = new hb.a();
            aVar.f260382a = x1.CTRL_INDEX;
            aVar.f260383b = new Bundle();
            return aVar;
        }
        Bundle bundle2 = new Bundle();
        try {
            Object objInvoke = bVar.f236995c.invoke(bVar.f236994b, packageName, str2, str3, bundle);
            int i17 = 0;
            if (objInvoke != null && (objInvoke instanceof Bundle)) {
                Bundle bundle3 = (Bundle) objInvoke;
                try {
                    i17 = bundle3.getInt("result", 0);
                    bundle2 = bundle3;
                } catch (Exception e17) {
                    e16 = e17;
                    bundle2 = bundle3;
                    e16.toString();
                    hb.a aVar2 = new hb.a();
                    aVar2.f260382a = i16;
                    aVar2.f260383b = new Bundle(bundle2);
                    return aVar2;
                }
            }
            i16 = i17;
        } catch (Exception e18) {
            e16 = e18;
        }
        hb.a aVar22 = new hb.a();
        aVar22.f260382a = i16;
        aVar22.f260383b = new Bundle(bundle2);
        return aVar22;
    }
}
